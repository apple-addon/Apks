.class public final Lׅ/ns1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public j:Lcom/auris/audioplayer/preference/ProgressPreference;


# virtual methods
.method public final F(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, p3, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 3
    .line 4
    .line 5
    move-result-object p3

    .line 6
    new-instance v1, Landroid/preference/Preference;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    invoke-direct {v1, v2}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v3, 0x16

    .line 16
    .line 17
    if-lt v2, v3, :cond_0

    .line 18
    .line 19
    iget-object v3, p3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 20
    .line 21
    invoke-virtual {v3, p2}, Landroid/content/pm/ApplicationInfo;->loadUnbadgedIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v3, p3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 27
    .line 28
    invoke-virtual {v3, p2}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    :goto_0
    if-eqz v3, :cond_1

    .line 33
    .line 34
    new-instance v4, Lׅ/p50;

    .line 35
    .line 36
    invoke-direct {v4, v3}, Lׅ/p50;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    move-object v3, v4

    .line 40
    :cond_1
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    iget-object v3, p3, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 44
    .line 45
    invoke-virtual {v3, p2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    const/16 v3, 0x1a

    .line 53
    .line 54
    if-lt v2, v3, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object v0, p3, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lׅ/ms1;

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    invoke-direct {v0, p0, p2, p3, v2}, Lׅ/ms1;-><init>(Lׅ/ns1;Landroid/content/pm/PackageManager;Landroid/content/pm/PackageInfo;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v1}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final G(IZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/ns1;->j:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Lcom/auris/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/ns1;->j:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    xor-int/2addr p2, v1

    .line 12
    invoke-virtual {v0, p2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 13
    .line 14
    .line 15
    const p2, 0x7f0803e6

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v2, Lׅ/b40;->x1:Lׅ/yn0;

    .line 25
    .line 26
    iget-wide v3, v2, Lׅ/zn0;->B:J

    .line 27
    .line 28
    const-wide/16 v5, 0x0

    .line 29
    .line 30
    cmp-long v2, v3, v5

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v5

    .line 38
    const-wide/32 v7, 0xea60

    .line 39
    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    invoke-static/range {v3 .. v9}, Landroid/text/format/DateUtils;->getRelativeTimeSpanString(JJJI)Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    :cond_0
    new-array v1, v1, [Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    aput-object p2, v1, v2

    .line 50
    .line 51
    const p2, 0x7f0802de

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p2, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-static {v0}, Lcom/auris/app/base/BaseApplication;->р(Landroid/content/Context;)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-ge p1, v1, :cond_1

    .line 65
    .line 66
    new-instance p1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p2, "\n"

    .line 75
    .line 76
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const p2, 0x7f080406

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    invoke-virtual {p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    :goto_0
    iget-object p2, p0, Lׅ/ns1;->j:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d03e4

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ne p3, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0, p4, v0}, Lׅ/ns1;->G(IZ)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    const v0, 0x7f0d0530

    .line 16
    .line 17
    .line 18
    if-ne p2, v0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/js1;->у()Z

    .line 21
    .line 22
    .line 23
    :cond_2
    :goto_1
    invoke-super/range {p0 .. p5}, Lׅ/js1;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final t()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "about_version"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "build-1031-uni"

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/16 v2, 0xa

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    :try_start_0
    const-class v4, Lcom/auris/audioplayer/Sync;

    .line 20
    .line 21
    monitor-enter v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    :try_start_1
    const-string v5, "vd"

    .line 23
    .line 24
    invoke-static {v5}, Lcom/auris/audioplayer/Sync;->B(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v3, v5}, Lcom/auris/audioplayer/Sync;->В(ILjava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const/4 v5, -0x1

    .line 35
    invoke-static {v5}, Lcom/auris/audioplayer/Sync;->native_lock(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-static {v3}, Lcom/auris/audioplayer/Sync;->native_close(I)V

    .line 43
    .line 44
    .line 45
    monitor-exit v4

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v5

    .line 48
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    :try_start_2
    throw v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 50
    :catch_0
    :goto_0
    :try_start_3
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lׅ/s41;->B()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    const-string v2, "64"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_1
    move-exception v2

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    const-string v2, "32"

    .line 65
    .line 66
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const/16 v2, 0x20

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget-object v2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 75
    .line 76
    const v4, 0x7f0800b7

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :goto_2
    const-string v4, "SettingsHelperGeneral"

    .line 88
    .line 89
    const-string v5, ""

    .line 90
    .line 91
    invoke-static {v4, v5, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 92
    .line 93
    .line 94
    :goto_3
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, Lׅ/bk1;

    .line 102
    .line 103
    const/16 v2, 0xa

    .line 104
    .line 105
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 112
    .line 113
    const-string v1, "other"

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Landroid/preference/PreferenceCategory;

    .line 120
    .line 121
    const-string v1, "visit_site_about"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 124
    .line 125
    .line 126
    const-string v1, "privacy"

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    if-eqz v0, :cond_3

    .line 133
    .line 134
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 135
    .line 136
    invoke-static {v1}, Lׅ/qq;->х(Landroid/content/Context;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_1

    .line 141
    .line 142
    const v1, 0x7f010baf

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_1
    const v1, 0x7f010bae

    .line 147
    .line 148
    .line 149
    :goto_4
    sget-object v2, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 150
    .line 151
    iget-object v4, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 152
    .line 153
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-virtual {v4, v1, v2, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_3

    .line 162
    .line 163
    new-instance v1, Landroid/content/Intent;

    .line 164
    .line 165
    const-string v4, "android.intent.action.VIEW"

    .line 166
    .line 167
    invoke-direct {v1, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    iget-object v2, v2, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 171
    .line 172
    if-eqz v2, :cond_2

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_2
    const-string v2, ""

    .line 176
    .line 177
    :goto_5
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setIntent(Landroid/content/Intent;)V

    .line 190
    .line 191
    .line 192
    :cond_3
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 193
    .line 194
    const-string v1, "check_update"

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 201
    .line 202
    iput-object v0, p0, Lׅ/ns1;->j:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 203
    .line 204
    const/4 v1, 0x0

    .line 205
    if-eqz v0, :cond_4

    .line 206
    .line 207
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 208
    .line 209
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    const-string v2, "UpdateCheckHelper"

    .line 214
    .line 215
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Lׅ/h52;

    .line 220
    .line 221
    iget-object v2, p0, Lׅ/ns1;->j:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 222
    .line 223
    new-instance v4, Lׅ/bk1;

    .line 224
    .line 225
    const/16 v5, 0xb

    .line 226
    .line 227
    invoke-direct {v4, v5, v0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 231
    .line 232
    .line 233
    iget-boolean v0, v0, Lׅ/h52;->В:Z

    .line 234
    .line 235
    invoke-virtual {p0, v1, v0}, Lׅ/ns1;->G(IZ)V

    .line 236
    .line 237
    .line 238
    :cond_4
    const-string v0, ""

    .line 239
    .line 240
    const-string v2, "SettingsHelperGeneral"

    .line 241
    .line 242
    iget-object v4, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 243
    .line 244
    const-string v5, "addons"

    .line 245
    .line 246
    invoke-virtual {v4, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    check-cast v4, Landroid/preference/PreferenceCategory;

    .line 251
    .line 252
    iget-object v5, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 253
    .line 254
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    :try_start_4
    const-string v7, "com.auris.audioplayer.unlock"

    .line 259
    .line 260
    invoke-virtual {v6, v7, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    if-eqz v7, :cond_8

    .line 265
    .line 266
    new-instance v8, Landroid/preference/Preference;

    .line 267
    .line 268
    invoke-direct {v8, v5}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 269
    .line 270
    .line 271
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 272
    .line 273
    const/16 v10, 0x16

    .line 274
    .line 275
    if-lt v9, v10, :cond_5

    .line 276
    .line 277
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 278
    .line 279
    invoke-virtual {v10, v6}, Landroid/content/pm/ApplicationInfo;->loadUnbadgedIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    goto :goto_6

    .line 284
    :cond_5
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 285
    .line 286
    invoke-virtual {v10, v6}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 287
    .line 288
    .line 289
    move-result-object v10

    .line 290
    :goto_6
    if-eqz v10, :cond_6

    .line 291
    .line 292
    new-instance v11, Lׅ/p50;

    .line 293
    .line 294
    invoke-direct {v11, v10}, Lׅ/p50;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 295
    .line 296
    .line 297
    move-object v10, v11

    .line 298
    :cond_6
    invoke-virtual {v8, v10}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 299
    .line 300
    .line 301
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 302
    .line 303
    invoke-virtual {v10, v6}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    invoke-virtual {v8, v10}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 308
    .line 309
    .line 310
    const/16 v10, 0x1a

    .line 311
    .line 312
    if-lt v9, v10, :cond_7

    .line 313
    .line 314
    invoke-virtual {v8, v1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 315
    .line 316
    .line 317
    :cond_7
    iget-object v9, v7, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 318
    .line 319
    invoke-virtual {v8, v9}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 320
    .line 321
    .line 322
    new-instance v9, Lׅ/ms1;

    .line 323
    .line 324
    const/4 v10, 0x0

    .line 325
    invoke-direct {v9, p0, v6, v7, v10}, Lׅ/ms1;-><init>(Lׅ/ns1;Landroid/content/pm/PackageManager;Landroid/content/pm/PackageInfo;I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v8, v9}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v4, v8}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 332
    .line 333
    .line 334
    goto :goto_7

    .line 335
    :catch_1
    :cond_8
    const/4 v3, 0x0

    .line 336
    :goto_7
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    const/16 v7, 0x80

    .line 341
    .line 342
    :try_start_5
    new-instance v8, Landroid/content/Intent;

    .line 343
    .line 344
    const-string v9, "android.content.action.DOCUMENTS_PROVIDER"

    .line 345
    .line 346
    invoke-direct {v8, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v6, v8, v7}, Landroid/content/pm/PackageManager;->queryIntentContentProviders(Landroid/content/Intent;I)Ljava/util/List;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    if-eqz v8, :cond_a

    .line 354
    .line 355
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 356
    .line 357
    .line 358
    move-result-object v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 359
    const/4 v9, 0x0

    .line 360
    :cond_9
    :goto_8
    :try_start_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 361
    .line 362
    .line 363
    move-result v10

    .line 364
    if-eqz v10, :cond_b

    .line 365
    .line 366
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v10

    .line 370
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 371
    .line 372
    if-eqz v10, :cond_9

    .line 373
    .line 374
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->providerInfo:Landroid/content/pm/ProviderInfo;

    .line 375
    .line 376
    if-eqz v10, :cond_9

    .line 377
    .line 378
    iget-object v11, v10, Landroid/content/pm/ProviderInfo;->metaData:Landroid/os/Bundle;

    .line 379
    .line 380
    if-eqz v11, :cond_9

    .line 381
    .line 382
    const-string v12, "com.auris.auraudioTrackProvider"

    .line 383
    .line 384
    invoke-virtual {v11, v12}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v11

    .line 388
    if-eqz v11, :cond_9

    .line 389
    .line 390
    iget-object v10, v10, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 391
    .line 392
    invoke-virtual {p0, v4, v6, v10}, Lׅ/ns1;->F(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 393
    .line 394
    .line 395
    add-int/lit8 v9, v9, 0x1

    .line 396
    .line 397
    goto :goto_8

    .line 398
    :catchall_2
    move-exception v6

    .line 399
    goto :goto_9

    .line 400
    :catchall_3
    move-exception v6

    .line 401
    const/4 v9, 0x0

    .line 402
    goto :goto_9

    .line 403
    :cond_a
    const/4 v9, 0x0

    .line 404
    goto :goto_a

    .line 405
    :goto_9
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 406
    .line 407
    .line 408
    :cond_b
    :goto_a
    add-int/2addr v3, v9

    .line 409
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 410
    .line 411
    .line 412
    move-result-object v6

    .line 413
    :try_start_7
    new-instance v8, Ljava/util/HashMap;

    .line 414
    .line 415
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 416
    .line 417
    .line 418
    new-instance v9, Landroid/content/Intent;

    .line 419
    .line 420
    const-string v10, "com.auris.audioplayer.TRACK_CHANGED_EXPLICIT"

    .line 421
    .line 422
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v6, v9, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v9

    .line 429
    if-eqz v9, :cond_d

    .line 430
    .line 431
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 432
    .line 433
    .line 434
    move-result-object v9

    .line 435
    :cond_c
    :goto_b
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 436
    .line 437
    .line 438
    move-result v10

    .line 439
    if-eqz v10, :cond_d

    .line 440
    .line 441
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v10

    .line 445
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 446
    .line 447
    if-eqz v10, :cond_c

    .line 448
    .line 449
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 450
    .line 451
    iget-object v10, v10, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 452
    .line 453
    invoke-virtual {v8, v10, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    goto :goto_b

    .line 457
    :catchall_4
    move-exception v6

    .line 458
    const/4 v11, 0x0

    .line 459
    goto :goto_e

    .line 460
    :cond_d
    new-instance v9, Landroid/content/Intent;

    .line 461
    .line 462
    const-string v10, "com.auris.audioplayer.TRACK_CHANGED"

    .line 463
    .line 464
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v6, v9, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 468
    .line 469
    .line 470
    move-result-object v9

    .line 471
    if-eqz v9, :cond_f

    .line 472
    .line 473
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 474
    .line 475
    .line 476
    move-result-object v9

    .line 477
    :cond_e
    :goto_c
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 478
    .line 479
    .line 480
    move-result v10

    .line 481
    if-eqz v10, :cond_f

    .line 482
    .line 483
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v10

    .line 487
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 488
    .line 489
    if-eqz v10, :cond_e

    .line 490
    .line 491
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 492
    .line 493
    iget-object v10, v10, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 494
    .line 495
    invoke-virtual {v8, v10, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    goto :goto_c

    .line 499
    :cond_f
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 500
    .line 501
    .line 502
    move-result-object v8

    .line 503
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 504
    .line 505
    .line 506
    move-result v9

    .line 507
    new-array v9, v9, [Ljava/lang/String;

    .line 508
    .line 509
    invoke-interface {v8, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v8

    .line 513
    check-cast v8, [Ljava/lang/String;

    .line 514
    .line 515
    invoke-static {v8}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 516
    .line 517
    .line 518
    array-length v9, v8
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 519
    const/4 v10, 0x0

    .line 520
    const/4 v11, 0x0

    .line 521
    :goto_d
    if-ge v10, v9, :cond_10

    .line 522
    .line 523
    :try_start_8
    aget-object v12, v8, v10

    .line 524
    .line 525
    invoke-virtual {p0, v4, v6, v12}, Lׅ/ns1;->F(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 526
    .line 527
    .line 528
    add-int/lit8 v11, v11, 0x1

    .line 529
    .line 530
    add-int/lit8 v10, v10, 0x1

    .line 531
    .line 532
    goto :goto_d

    .line 533
    :catchall_5
    move-exception v6

    .line 534
    :goto_e
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 535
    .line 536
    .line 537
    :cond_10
    add-int/2addr v3, v11

    .line 538
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 539
    .line 540
    .line 541
    move-result-object v6

    .line 542
    :try_start_9
    invoke-virtual {v6, v7}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    .line 543
    .line 544
    .line 545
    move-result-object v7

    .line 546
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 547
    .line 548
    .line 549
    move-result-object v7

    .line 550
    :cond_11
    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 551
    .line 552
    .line 553
    move-result v8

    .line 554
    if-eqz v8, :cond_12

    .line 555
    .line 556
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v8

    .line 560
    check-cast v8, Landroid/content/pm/ApplicationInfo;

    .line 561
    .line 562
    iget-object v9, v8, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 563
    .line 564
    if-eqz v9, :cond_11

    .line 565
    .line 566
    const-string v10, "com.auris.auraudioVisPresets"

    .line 567
    .line 568
    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 569
    .line 570
    .line 571
    move-result v9

    .line 572
    if-eqz v9, :cond_11

    .line 573
    .line 574
    iget-object v8, v8, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 575
    .line 576
    invoke-virtual {p0, v4, v6, v8}, Lׅ/ns1;->F(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 577
    .line 578
    .line 579
    add-int/lit8 v1, v1, 0x1

    .line 580
    .line 581
    goto :goto_f

    .line 582
    :catchall_6
    move-exception v6

    .line 583
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 584
    .line 585
    .line 586
    :cond_12
    add-int/2addr v3, v1

    .line 587
    if-nez v3, :cond_13

    .line 588
    .line 589
    new-instance v0, Landroid/preference/Preference;

    .line 590
    .line 591
    invoke-direct {v0, v5}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 592
    .line 593
    .line 594
    const v1, 0x7f080407

    .line 595
    .line 596
    .line 597
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setTitle(I)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v4, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 601
    .line 602
    .line 603
    :cond_13
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    const v0, 0x7f0804c8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lׅ/js1;->r(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const-class v1, Lcom/auris/app/base/BaseApplication;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/auris/app/base/BaseApplication;->P(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
