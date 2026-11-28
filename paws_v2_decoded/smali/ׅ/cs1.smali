.class public final Lׅ/cs1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public l:Ljava/lang/ref/WeakReference;

.field public m:Lׅ/jn0;

.field public final n:Lׅ/zr1;

.field public final q:Lׅ/t0;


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
    new-instance p1, Lׅ/zr1;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-direct {p1, p0, p2}, Lׅ/zr1;-><init>(Lׅ/cs1;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/cs1;->n:Lׅ/zr1;

    .line 14
    .line 15
    new-instance p1, Lׅ/t0;

    .line 16
    .line 17
    const/16 p2, 0x13

    .line 18
    .line 19
    invoke-direct {p1, p2, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/cs1;->q:Lׅ/t0;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic J(Lׅ/cs1;Landroid/content/DialogInterface;)V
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
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    check-cast p1, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 18
    .line 19
    filled-new-array {v1}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p1, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->requestPermissions([Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p0}, Lׅ/cs1;->M()V

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final C()V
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
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/cs1;->q:Lׅ/t0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/cs1;->m:Lׅ/jn0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, v0, Lׅ/jn0;->Х:Z

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    iput-object v1, v0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/jn0;->В()V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-super {p0}, Lׅ/yq1;->C()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final L()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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

.method public final M()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/cs1;->l:Ljava/lang/ref/WeakReference;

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
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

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
    iget-object v1, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    const v1, 0x7f080a97

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljava/lang/Thread;

    .line 40
    .line 41
    new-instance v2, Lׅ/tq1;

    .line 42
    .line 43
    const/16 v3, 0x8

    .line 44
    .line 45
    invoke-direct {v2, p0, v3, v0}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final N()V
    .locals 6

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
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    const-string v1, "_long_volume_shizuku_grant"

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 25
    .line 26
    iget-object v2, p0, Lׅ/cs1;->m:Lׅ/jn0;

    .line 27
    .line 28
    iget-object v3, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    const-string v4, "android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x1

    .line 37
    const/4 v5, 0x0

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    const v3, 0x7f080501

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 50
    .line 51
    .line 52
    const v3, 0x7f020344

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const v3, 0x7f080487

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 63
    .line 64
    .line 65
    move-object v3, v0

    .line 66
    check-cast v3, Landroid/preference/SwitchPreference;

    .line 67
    .line 68
    invoke-virtual {v3, v5}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 72
    .line 73
    .line 74
    if-eqz v2, :cond_2

    .line 75
    .line 76
    iget-boolean v3, v2, Lׅ/jn0;->К:Z

    .line 77
    .line 78
    if-eqz v3, :cond_2

    .line 79
    .line 80
    const v3, 0x7f0805de

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const v3, 0x7f080772

    .line 85
    .line 86
    .line 87
    :goto_0
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 92
    .line 93
    .line 94
    :goto_1
    if-eqz v2, :cond_3

    .line 95
    .line 96
    iget-boolean v3, v2, Lׅ/jn0;->K:Z

    .line 97
    .line 98
    if-nez v3, :cond_4

    .line 99
    .line 100
    iget-boolean v2, v2, Lׅ/jn0;->К:Z

    .line 101
    .line 102
    if-eqz v2, :cond_3

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    const/4 v4, 0x0

    .line 106
    :cond_4
    :goto_2
    invoke-virtual {v1, v4}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 107
    .line 108
    .line 109
    new-instance v1, Lׅ/wr1;

    .line 110
    .line 111
    invoke-direct {v1, p0, v5}, Lׅ/wr1;-><init>(Lׅ/cs1;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public final a()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/yq1;->a()V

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
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/cs1;->q:Lׅ/t0;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v2, 0x3e8

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final c()V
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
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/cs1;->q:Lׅ/t0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0}, Lׅ/yq1;->c()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final w()V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v1, p0, Lׅ/cs1;->n:Lׅ/zr1;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    new-instance v0, Lׅ/zr1;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-direct {v0, p0, v1}, Lׅ/zr1;-><init>(Lׅ/cs1;I)V

    .line 40
    .line 41
    .line 42
    const-string v2, "stream_timeout_ms"

    .line 43
    .line 44
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 45
    .line 46
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, Lׅ/as1;

    .line 51
    .line 52
    invoke-direct {v3, p0, v0}, Lׅ/as1;-><init>(Lׅ/cs1;Lׅ/zr1;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 56
    .line 57
    .line 58
    const-string v2, "stream_buffer_bytes"

    .line 59
    .line 60
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 61
    .line 62
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 67
    .line 68
    .line 69
    const-string v2, "user_agent"

    .line 70
    .line 71
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 81
    .line 82
    const-string v2, "send_mediasession_q"

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v2, Lׅ/zr1;

    .line 89
    .line 90
    const/4 v3, 0x2

    .line 91
    invoke-direct {v2, p0, v3}, Lׅ/zr1;-><init>(Lׅ/cs1;I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 95
    .line 96
    .line 97
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 98
    .line 99
    const/16 v2, 0x1a

    .line 100
    .line 101
    const/4 v4, 0x0

    .line 102
    iget-object v5, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 103
    .line 104
    if-ge v0, v2, :cond_0

    .line 105
    .line 106
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 107
    .line 108
    const-string v6, "volume_keys_long_press_cat"

    .line 109
    .line 110
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    if-eqz v2, :cond_5

    .line 115
    .line 116
    iget-object v6, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 117
    .line 118
    invoke-virtual {v6, v2}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 119
    .line 120
    .line 121
    goto/16 :goto_0

    .line 122
    .line 123
    :cond_0
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 124
    .line 125
    const-string v6, "volume_keys_long_press_hint"

    .line 126
    .line 127
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    new-instance v6, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const v7, 0x7f080836

    .line 137
    .line 138
    .line 139
    invoke-virtual {v5, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v7, "<br><br><tt><small>adb shell pm grant "

    .line 147
    .line 148
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v7, " android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER</small></tt>"

    .line 159
    .line 160
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    const/4 v7, 0x0

    .line 168
    invoke-static {v5, v6, v7, v4, v4}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    invoke-virtual {v2, v6}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 173
    .line 174
    .line 175
    new-instance v6, Lׅ/yr1;

    .line 176
    .line 177
    invoke-direct {v6, p0, v7}, Lׅ/yr1;-><init>(Lׅ/cs1;I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2, v6}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 181
    .line 182
    .line 183
    iget-object v2, p0, Lׅ/cs1;->m:Lׅ/jn0;

    .line 184
    .line 185
    if-nez v2, :cond_1

    .line 186
    .line 187
    new-instance v6, Lׅ/jn0;

    .line 188
    .line 189
    new-instance v9, Lׅ/bs1;

    .line 190
    .line 191
    invoke-direct {v9, p0}, Lׅ/bs1;-><init>(Lׅ/cs1;)V

    .line 192
    .line 193
    .line 194
    new-instance v2, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Lׅ/yq1;->Р()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v7, "#_long_volume_shizuku_grant"

    .line 207
    .line 208
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    new-instance v11, Lׅ/b0;

    .line 216
    .line 217
    const/16 v2, 0x10

    .line 218
    .line 219
    invoke-direct {v11, v2, p0}, Lׅ/b0;-><init>(ILjava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iget-object v7, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 223
    .line 224
    iget-object v8, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 225
    .line 226
    invoke-direct/range {v6 .. v11}, Lׅ/jn0;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Landroid/os/Handler;Lׅ/bs1;Ljava/lang/String;Lׅ/b0;)V

    .line 227
    .line 228
    .line 229
    iput-object v6, p0, Lׅ/cs1;->m:Lׅ/jn0;

    .line 230
    .line 231
    move-object v2, v6

    .line 232
    :cond_1
    const-string v6, "_long_volume_shizuku_grant"

    .line 233
    .line 234
    iget-object v7, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 235
    .line 236
    invoke-virtual {v7, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    new-instance v7, Lׅ/si1;

    .line 241
    .line 242
    const/16 v8, 0x11

    .line 243
    .line 244
    invoke-direct {v7, v8, v2}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v6, v7}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0}, Lׅ/cs1;->N()V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Lׅ/yq1;->H()Landroid/os/Bundle;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    iget-object v7, v2, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 258
    .line 259
    invoke-virtual {v7}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    const-string v9, "shizuku_continue"

    .line 264
    .line 265
    if-eqz v8, :cond_2

    .line 266
    .line 267
    invoke-virtual {v8, v9}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :cond_2
    invoke-virtual {v6, v9}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 271
    .line 272
    .line 273
    move-result v8

    .line 274
    if-nez v8, :cond_3

    .line 275
    .line 276
    goto :goto_0

    .line 277
    :cond_3
    invoke-virtual {v6, v9}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v7}, Lׅ/jn0;->А(Landroid/content/Context;)Z

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    if-eqz v6, :cond_4

    .line 285
    .line 286
    goto :goto_0

    .line 287
    :cond_4
    iget-object v6, v2, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 288
    .line 289
    new-instance v7, Lׅ/du1;

    .line 290
    .line 291
    invoke-direct {v7, v2, v3}, Lׅ/du1;-><init>(Lׅ/jn0;I)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 295
    .line 296
    .line 297
    :cond_5
    :goto_0
    new-instance v2, Lׅ/wr1;

    .line 298
    .line 299
    invoke-direct {v2, p0, v1}, Lׅ/wr1;-><init>(Lׅ/cs1;I)V

    .line 300
    .line 301
    .line 302
    iget-object v6, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 303
    .line 304
    const-string v7, "send_metachanged"

    .line 305
    .line 306
    invoke-virtual {v6, v7}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    invoke-virtual {v6, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 311
    .line 312
    .line 313
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 314
    .line 315
    const-string v6, "shutdown_intent"

    .line 316
    .line 317
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    new-instance v6, Lׅ/nq1;

    .line 322
    .line 323
    invoke-direct {v6, p0, v1}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v6}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 327
    .line 328
    .line 329
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 330
    .line 331
    const-string v6, "tweaks"

    .line 332
    .line 333
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Landroid/preference/PreferenceCategory;

    .line 338
    .line 339
    const-string v6, "op_framerate"

    .line 340
    .line 341
    iget-object v7, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 342
    .line 343
    invoke-virtual {v7, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    const/16 v7, 0x1d

    .line 348
    .line 349
    if-ge v0, v7, :cond_6

    .line 350
    .line 351
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 352
    .line 353
    .line 354
    goto :goto_1

    .line 355
    :cond_6
    iget-object v8, p0, Lׅ/yq1;->i:Lׅ/nq1;

    .line 356
    .line 357
    invoke-virtual {v6, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 358
    .line 359
    .line 360
    :goto_1
    const-string v6, "migrate_data_29"

    .line 361
    .line 362
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 363
    .line 364
    invoke-virtual {v8, v6}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    if-eq v0, v7, :cond_7

    .line 369
    .line 370
    invoke-virtual {v2, v6}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 371
    .line 372
    .line 373
    goto :goto_2

    .line 374
    :cond_7
    new-instance v0, Lׅ/yr1;

    .line 375
    .line 376
    invoke-direct {v0, p0, v1}, Lׅ/yr1;-><init>(Lׅ/cs1;I)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 380
    .line 381
    .line 382
    :goto_2
    const-string v0, "load_user_so"

    .line 383
    .line 384
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    new-instance v1, Ljava/io/File;

    .line 389
    .line 390
    invoke-virtual {v5, v4}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    const-string v6, "libffmpeg_neon.so"

    .line 395
    .line 396
    invoke-direct {v1, v4, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    check-cast v0, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 400
    .line 401
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->setSummary2(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    new-instance v1, Ljava/io/File;

    .line 409
    .line 410
    invoke-virtual {v5}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    const-string v5, ".load_ffmpeg_so_pref"

    .line 415
    .line 416
    invoke-direct {v1, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    invoke-virtual {v0, v4}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 424
    .line 425
    .line 426
    new-instance v4, Lׅ/qp1;

    .line 427
    .line 428
    const/4 v5, 0x4

    .line 429
    invoke-direct {v4, p0, v5, v1}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v0, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 433
    .line 434
    .line 435
    const-string v0, "use_wakelock"

    .line 436
    .line 437
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    new-instance v1, Lׅ/wr1;

    .line 442
    .line 443
    invoke-direct {v1, p0, v3}, Lׅ/wr1;-><init>(Lׅ/cs1;I)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 447
    .line 448
    .line 449
    const-string v0, "override_region"

    .line 450
    .line 451
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    if-eqz v0, :cond_8

    .line 456
    .line 457
    new-instance v1, Lׅ/wr1;

    .line 458
    .line 459
    const/4 v2, 0x3

    .line 460
    invoke-direct {v1, p0, v2}, Lׅ/wr1;-><init>(Lׅ/cs1;I)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 464
    .line 465
    .line 466
    :cond_8
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 467
    .line 468
    const-string v1, "restore_defaults"

    .line 469
    .line 470
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    new-instance v1, Lׅ/yr1;

    .line 475
    .line 476
    invoke-direct {v1, p0, v3}, Lׅ/yr1;-><init>(Lׅ/cs1;I)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 480
    .line 481
    .line 482
    return-void
.end method
