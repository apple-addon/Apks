.class public final Lׅ/qt1;
.super Lׅ/bq1;
.source "_"


# instance fields
.field public final u:Lcom/auris/widget/StateBus;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/bq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 6
    .line 7
    const p2, 0x7f0d015b

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lׅ/qt1;->u:Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final M()V
    .locals 10

    .line 1
    const-string v0, "perm_warn"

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
    if-eqz v0, :cond_6

    .line 10
    .line 11
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v2, 0x1f

    .line 14
    .line 15
    if-lt v1, v2, :cond_5

    .line 16
    .line 17
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 18
    .line 19
    const-string v4, "android.permission.BLUETOOTH_CONNECT"

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_5

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitleRes()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    const v6, 0x7f080204

    .line 32
    .line 33
    .line 34
    if-eq v5, v6, :cond_6

    .line 35
    .line 36
    invoke-virtual {v0, v6}, Landroid/preference/Preference;->setTitle(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const/4 v6, 0x0

    .line 44
    if-lt v1, v2, :cond_0

    .line 45
    .line 46
    const-string v1, "android.permission-group.NEARBY_DEVICES"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v1, v6

    .line 50
    :goto_0
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const-string v7, ""

    .line 55
    .line 56
    const-string v8, "AUtils"

    .line 57
    .line 58
    const/4 v9, 0x0

    .line 59
    if-nez v2, :cond_1

    .line 60
    .line 61
    :try_start_0
    invoke-virtual {v5, v1, v9}, Landroid/content/pm/PackageManager;->getPermissionGroupInfo(Ljava/lang/String;I)Landroid/content/pm/PermissionGroupInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    invoke-virtual {v1, v5}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    invoke-interface {v6}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    goto :goto_3

    .line 82
    :catchall_0
    move-exception v1

    .line 83
    invoke-static {v8, v7, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 84
    .line 85
    .line 86
    :cond_1
    :try_start_1
    invoke-virtual {v5, v4, v9}, Landroid/content/pm/PackageManager;->getPermissionInfo(Ljava/lang/String;I)Landroid/content/pm/PermissionInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    invoke-virtual {v1, v5}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    goto :goto_1

    .line 97
    :catchall_1
    move-exception v1

    .line 98
    invoke-static {v8, v7, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 99
    .line 100
    .line 101
    :cond_2
    :goto_1
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_3

    .line 106
    .line 107
    invoke-static {v4}, Lׅ/uh;->s(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    :cond_3
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_4

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move-object v4, v6

    .line 119
    :goto_2
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    :goto_3
    const v2, 0x7f0807da

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-static {v1, v2}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const v4, 0x7f080610

    .line 135
    .line 136
    .line 137
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    new-instance v4, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, "\n\n"

    .line 150
    .line 151
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 162
    .line 163
    .line 164
    new-instance v2, Lׅ/je;

    .line 165
    .line 166
    const/4 v3, 0x4

    .line 167
    invoke-direct {v2, p0, v3, v1}, Lׅ/je;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_5
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 175
    .line 176
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 177
    .line 178
    .line 179
    :cond_6
    :goto_4
    const-string v0, "settings_export"

    .line 180
    .line 181
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 182
    .line 183
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    new-instance v1, Lׅ/pt1;

    .line 188
    .line 189
    const/4 v2, 0x0

    .line 190
    invoke-direct {v1, p0, v2}, Lׅ/pt1;-><init>(Lׅ/qt1;I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 194
    .line 195
    .line 196
    const-string v0, "settings_import"

    .line 197
    .line 198
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    new-instance v1, Lׅ/pt1;

    .line 205
    .line 206
    const/4 v2, 0x1

    .line 207
    invoke-direct {v1, p0, v2}, Lׅ/pt1;-><init>(Lׅ/qt1;I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 211
    .line 212
    .line 213
    return-void
.end method

.method public final R()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/js1;->c()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x7

    .line 5
    invoke-static {p0, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d0530

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/bq1;->у()Z

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-super/range {p0 .. p5}, Lׅ/js1;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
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

.method public final х()V
    .locals 0

    .line 1
    return-void
.end method
