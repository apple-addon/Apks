.class public final Lׅ/cr1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;


# virtual methods
.method public final D()V
    .locals 1

    .line 1
    const v0, 0x7f080552

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lׅ/yq1;->u(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final J(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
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
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    new-instance v4, Lׅ/e40;

    .line 35
    .line 36
    invoke-direct {v4, v3}, Lׅ/e40;-><init>(Landroid/graphics/drawable/Drawable;)V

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
    new-instance v0, Lׅ/br1;

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    invoke-direct {v0, p0, p2, p3, v2}, Lׅ/br1;-><init>(Lׅ/cr1;Landroid/content/pm/PackageManager;Landroid/content/pm/PackageInfo;I)V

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

.method public final L(IZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/cr1;->l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/cr1;->l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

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
    const p2, 0x7f08046f

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v2, Lׅ/p20;->y1:Lׅ/fn0;

    .line 25
    .line 26
    iget-wide v3, v2, Lׅ/gn0;->B:J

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
    const p2, 0x7f08036d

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
    invoke-static {v0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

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
    const p2, 0x7f08048f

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
    iget-object p2, p0, Lׅ/cr1;->l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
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
    invoke-virtual {p0, p4, v0}, Lׅ/cr1;->L(IZ)V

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
    invoke-virtual {p0}, Lׅ/yq1;->у()Z

    .line 21
    .line 22
    .line 23
    :cond_2
    :goto_1
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final w()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    const-string v2, "build-1037-uni"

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
    sget-object v4, Lׅ/ty1;->В:Ljava/lang/Class;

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
    invoke-static {v5}, Lׅ/ty1;->B(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v3, v5}, Lׅ/ty1;->В(ILjava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const/4 v5, -0x1

    .line 35
    invoke-static {v5}, Lׅ/fxC6;->Z(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-static {v3}, Lׅ/fxC6;->E(I)V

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
    invoke-static {}, Lׅ/p31;->B()Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_0

    .line 58
    .line 59
    const-string v4, "64"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_1
    move-exception v4

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    const-string v4, "32"

    .line 65
    .line 66
    :goto_1
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const/16 v4, 0x20

    .line 70
    .line 71
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget-object v4, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 75
    .line 76
    const v5, 0x7f080126

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :goto_2
    const-string v5, "SettingsHelperGeneral"

    .line 88
    .line 89
    const-string v6, ""

    .line 90
    .line 91
    invoke-static {v5, v6, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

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
    new-instance v1, Lׅ/si1;

    .line 102
    .line 103
    invoke-direct {v1, v2, p0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 110
    .line 111
    const-string v1, "other"

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroid/preference/PreferenceCategory;

    .line 118
    .line 119
    const-string v1, "visit_site_about"

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 122
    .line 123
    .line 124
    const-string v1, "privacy"

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_3

    .line 131
    .line 132
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 133
    .line 134
    invoke-static {v1}, Lׅ/jp;->A(Landroid/content/Context;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_1

    .line 139
    .line 140
    const v1, 0x7f010bbd

    .line 141
    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_1
    const v1, 0x7f010bbc

    .line 145
    .line 146
    .line 147
    :goto_4
    sget-object v2, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 148
    .line 149
    iget-object v4, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 150
    .line 151
    invoke-virtual {v4}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-virtual {v4, v1, v2, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_3

    .line 160
    .line 161
    new-instance v1, Landroid/content/Intent;

    .line 162
    .line 163
    const-string v4, "android.intent.action.VIEW"

    .line 164
    .line 165
    invoke-direct {v1, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget-object v2, v2, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 169
    .line 170
    if-eqz v2, :cond_2

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :cond_2
    const-string v2, ""

    .line 174
    .line 175
    :goto_5
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setIntent(Landroid/content/Intent;)V

    .line 188
    .line 189
    .line 190
    :cond_3
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 191
    .line 192
    const-string v1, "check_update"

    .line 193
    .line 194
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 199
    .line 200
    iput-object v0, p0, Lׅ/cr1;->l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 201
    .line 202
    const/4 v1, 0x0

    .line 203
    if-eqz v0, :cond_4

    .line 204
    .line 205
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 206
    .line 207
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const-string v2, "UpdateCheckHelper"

    .line 212
    .line 213
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Lׅ/z42;

    .line 218
    .line 219
    iget-object v2, p0, Lׅ/cr1;->l:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 220
    .line 221
    new-instance v4, Lׅ/si1;

    .line 222
    .line 223
    const/16 v5, 0xb

    .line 224
    .line 225
    invoke-direct {v4, v5, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 229
    .line 230
    .line 231
    iget-boolean v0, v0, Lׅ/z42;->В:Z

    .line 232
    .line 233
    invoke-virtual {p0, v1, v0}, Lׅ/cr1;->L(IZ)V

    .line 234
    .line 235
    .line 236
    :cond_4
    const-string v0, ""

    .line 237
    .line 238
    const-string v2, "SettingsHelperGeneral"

    .line 239
    .line 240
    iget-object v4, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 241
    .line 242
    const-string v5, "addons"

    .line 243
    .line 244
    invoke-virtual {v4, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    check-cast v4, Landroid/preference/PreferenceCategory;

    .line 249
    .line 250
    iget-object v5, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 251
    .line 252
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    :try_start_4
    const-string v7, "com.maxmpz.audioplayer.unlock"

    .line 257
    .line 258
    invoke-virtual {v6, v7, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 259
    .line 260
    .line 261
    move-result-object v7

    .line 262
    if-eqz v7, :cond_8

    .line 263
    .line 264
    new-instance v8, Landroid/preference/Preference;

    .line 265
    .line 266
    invoke-direct {v8, v5}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 267
    .line 268
    .line 269
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 270
    .line 271
    const/16 v10, 0x16

    .line 272
    .line 273
    if-lt v9, v10, :cond_5

    .line 274
    .line 275
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 276
    .line 277
    invoke-virtual {v10, v6}, Landroid/content/pm/ApplicationInfo;->loadUnbadgedIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 278
    .line 279
    .line 280
    move-result-object v10

    .line 281
    goto :goto_6

    .line 282
    :cond_5
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 283
    .line 284
    invoke-virtual {v10, v6}, Landroid/content/pm/PackageItemInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 285
    .line 286
    .line 287
    move-result-object v10

    .line 288
    :goto_6
    if-eqz v10, :cond_6

    .line 289
    .line 290
    new-instance v11, Lׅ/e40;

    .line 291
    .line 292
    invoke-direct {v11, v10}, Lׅ/e40;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 293
    .line 294
    .line 295
    move-object v10, v11

    .line 296
    :cond_6
    invoke-virtual {v8, v10}, Landroid/preference/Preference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 297
    .line 298
    .line 299
    iget-object v10, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 300
    .line 301
    invoke-virtual {v10, v6}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 302
    .line 303
    .line 304
    move-result-object v10

    .line 305
    invoke-virtual {v8, v10}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 306
    .line 307
    .line 308
    const/16 v10, 0x1a

    .line 309
    .line 310
    if-lt v9, v10, :cond_7

    .line 311
    .line 312
    invoke-virtual {v8, v1}, Landroid/preference/Preference;->setSingleLineTitle(Z)V

    .line 313
    .line 314
    .line 315
    :cond_7
    iget-object v9, v7, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v8, v9}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 318
    .line 319
    .line 320
    new-instance v9, Lׅ/br1;

    .line 321
    .line 322
    invoke-direct {v9, p0, v6, v7, v1}, Lׅ/br1;-><init>(Lׅ/cr1;Landroid/content/pm/PackageManager;Landroid/content/pm/PackageInfo;I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v8, v9}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v4, v8}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 329
    .line 330
    .line 331
    goto :goto_7

    .line 332
    :catch_1
    :cond_8
    const/4 v3, 0x0

    .line 333
    :goto_7
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    const/16 v7, 0x80

    .line 338
    .line 339
    :try_start_5
    new-instance v8, Landroid/content/Intent;

    .line 340
    .line 341
    const-string v9, "android.content.action.DOCUMENTS_PROVIDER"

    .line 342
    .line 343
    invoke-direct {v8, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v6, v8, v7}, Landroid/content/pm/PackageManager;->queryIntentContentProviders(Landroid/content/Intent;I)Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object v8

    .line 350
    if-eqz v8, :cond_a

    .line 351
    .line 352
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 353
    .line 354
    .line 355
    move-result-object v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 356
    const/4 v9, 0x0

    .line 357
    :cond_9
    :goto_8
    :try_start_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 358
    .line 359
    .line 360
    move-result v10

    .line 361
    if-eqz v10, :cond_b

    .line 362
    .line 363
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 368
    .line 369
    if-eqz v10, :cond_9

    .line 370
    .line 371
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->providerInfo:Landroid/content/pm/ProviderInfo;

    .line 372
    .line 373
    if-eqz v10, :cond_9

    .line 374
    .line 375
    iget-object v11, v10, Landroid/content/pm/ProviderInfo;->metaData:Landroid/os/Bundle;

    .line 376
    .line 377
    if-eqz v11, :cond_9

    .line 378
    .line 379
    const-string v12, "com.maxmpz.PowerampTrackProvider"

    .line 380
    .line 381
    invoke-virtual {v11, v12}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 382
    .line 383
    .line 384
    move-result v11

    .line 385
    if-eqz v11, :cond_9

    .line 386
    .line 387
    iget-object v10, v10, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {p0, v4, v6, v10}, Lׅ/cr1;->J(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 390
    .line 391
    .line 392
    add-int/lit8 v9, v9, 0x1

    .line 393
    .line 394
    goto :goto_8

    .line 395
    :catchall_2
    move-exception v6

    .line 396
    goto :goto_9

    .line 397
    :catchall_3
    move-exception v6

    .line 398
    const/4 v9, 0x0

    .line 399
    goto :goto_9

    .line 400
    :cond_a
    const/4 v9, 0x0

    .line 401
    goto :goto_a

    .line 402
    :goto_9
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 403
    .line 404
    .line 405
    :cond_b
    :goto_a
    add-int/2addr v3, v9

    .line 406
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 407
    .line 408
    .line 409
    move-result-object v6

    .line 410
    :try_start_7
    new-instance v8, Ljava/util/HashMap;

    .line 411
    .line 412
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 413
    .line 414
    .line 415
    new-instance v9, Landroid/content/Intent;

    .line 416
    .line 417
    const-string v10, "com.maxmpz.audioplayer.TRACK_CHANGED_EXPLICIT"

    .line 418
    .line 419
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v6, v9, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 423
    .line 424
    .line 425
    move-result-object v9

    .line 426
    if-eqz v9, :cond_d

    .line 427
    .line 428
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 429
    .line 430
    .line 431
    move-result-object v9

    .line 432
    :cond_c
    :goto_b
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 433
    .line 434
    .line 435
    move-result v10

    .line 436
    if-eqz v10, :cond_d

    .line 437
    .line 438
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v10

    .line 442
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 443
    .line 444
    if-eqz v10, :cond_c

    .line 445
    .line 446
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 447
    .line 448
    iget-object v10, v10, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 449
    .line 450
    invoke-virtual {v8, v10, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    goto :goto_b

    .line 454
    :catchall_4
    move-exception v6

    .line 455
    const/4 v11, 0x0

    .line 456
    goto :goto_e

    .line 457
    :cond_d
    new-instance v9, Landroid/content/Intent;

    .line 458
    .line 459
    const-string v10, "com.maxmpz.audioplayer.TRACK_CHANGED"

    .line 460
    .line 461
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v6, v9, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 465
    .line 466
    .line 467
    move-result-object v9

    .line 468
    if-eqz v9, :cond_f

    .line 469
    .line 470
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 471
    .line 472
    .line 473
    move-result-object v9

    .line 474
    :cond_e
    :goto_c
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 475
    .line 476
    .line 477
    move-result v10

    .line 478
    if-eqz v10, :cond_f

    .line 479
    .line 480
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v10

    .line 484
    check-cast v10, Landroid/content/pm/ResolveInfo;

    .line 485
    .line 486
    if-eqz v10, :cond_e

    .line 487
    .line 488
    iget-object v10, v10, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 489
    .line 490
    iget-object v10, v10, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 491
    .line 492
    invoke-virtual {v8, v10, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    goto :goto_c

    .line 496
    :cond_f
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 497
    .line 498
    .line 499
    move-result-object v8

    .line 500
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 501
    .line 502
    .line 503
    move-result v9

    .line 504
    new-array v9, v9, [Ljava/lang/String;

    .line 505
    .line 506
    invoke-interface {v8, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v8

    .line 510
    check-cast v8, [Ljava/lang/String;

    .line 511
    .line 512
    invoke-static {v8}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    array-length v9, v8
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 516
    const/4 v10, 0x0

    .line 517
    const/4 v11, 0x0

    .line 518
    :goto_d
    if-ge v10, v9, :cond_10

    .line 519
    .line 520
    :try_start_8
    aget-object v12, v8, v10

    .line 521
    .line 522
    invoke-virtual {p0, v4, v6, v12}, Lׅ/cr1;->J(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 523
    .line 524
    .line 525
    add-int/lit8 v11, v11, 0x1

    .line 526
    .line 527
    add-int/lit8 v10, v10, 0x1

    .line 528
    .line 529
    goto :goto_d

    .line 530
    :catchall_5
    move-exception v6

    .line 531
    :goto_e
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 532
    .line 533
    .line 534
    :cond_10
    add-int/2addr v3, v11

    .line 535
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 536
    .line 537
    .line 538
    move-result-object v6

    .line 539
    :try_start_9
    invoke-virtual {v6, v7}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    .line 540
    .line 541
    .line 542
    move-result-object v7

    .line 543
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 544
    .line 545
    .line 546
    move-result-object v7

    .line 547
    :cond_11
    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 548
    .line 549
    .line 550
    move-result v8

    .line 551
    if-eqz v8, :cond_12

    .line 552
    .line 553
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v8

    .line 557
    check-cast v8, Landroid/content/pm/ApplicationInfo;

    .line 558
    .line 559
    iget-object v9, v8, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 560
    .line 561
    if-eqz v9, :cond_11

    .line 562
    .line 563
    const-string v10, "com.maxmpz.PowerampVisPresets"

    .line 564
    .line 565
    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 566
    .line 567
    .line 568
    move-result v9

    .line 569
    if-eqz v9, :cond_11

    .line 570
    .line 571
    iget-object v8, v8, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 572
    .line 573
    invoke-virtual {p0, v4, v6, v8}, Lׅ/cr1;->J(Landroid/preference/PreferenceCategory;Landroid/content/pm/PackageManager;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 574
    .line 575
    .line 576
    add-int/lit8 v1, v1, 0x1

    .line 577
    .line 578
    goto :goto_f

    .line 579
    :catchall_6
    move-exception v6

    .line 580
    invoke-static {v2, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 581
    .line 582
    .line 583
    :cond_12
    add-int/2addr v3, v1

    .line 584
    if-nez v3, :cond_13

    .line 585
    .line 586
    new-instance v0, Landroid/preference/Preference;

    .line 587
    .line 588
    invoke-direct {v0, v5}, Landroid/preference/Preference;-><init>(Landroid/content/Context;)V

    .line 589
    .line 590
    .line 591
    const v1, 0x7f080490

    .line 592
    .line 593
    .line 594
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setTitle(I)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v4, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 598
    .line 599
    .line 600
    :cond_13
    return-void
.end method

.method public final Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
