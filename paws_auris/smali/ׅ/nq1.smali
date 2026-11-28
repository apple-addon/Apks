.class public final Lׅ/nq1;
.super Lׅ/rq1;
.source "_"

# interfaces
.implements Lׅ/r20;


# instance fields
.field public D:I

.field public final E:[Z

.field public F:Z

.field public final G:Lׅ/s0;

.field public final synthetic v:Lׅ/eq1;

.field public final w:Lcom/auris/audioplayer/plugin/NativePluginManager;

.field public z:Lcom/auris/audioplayer/preference/RawTextPreference;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160003

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/rq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lׅ/mq1;->B:Lׅ/eq1;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/nq1;->v:Lׅ/eq1;

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "__NativePluginManager"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 24
    .line 25
    iput-object p1, p0, Lׅ/nq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 26
    .line 27
    const/4 p1, -0x1

    .line 28
    iput p1, p0, Lׅ/nq1;->D:I

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    new-array p1, p1, [Z

    .line 32
    .line 33
    iput-object p1, p0, Lׅ/nq1;->E:[Z

    .line 34
    .line 35
    new-instance p1, Lׅ/s0;

    .line 36
    .line 37
    iget-object p2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    invoke-direct {p1, p2, p0}, Lׅ/s0;-><init>(Landroid/content/Context;Lׅ/nq1;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lׅ/nq1;->G:Lׅ/s0;

    .line 43
    .line 44
    return-void
.end method

.method public static Y()Z
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1a

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    const/16 v1, 0x1d

    .line 12
    .line 13
    if-lt v0, v1, :cond_2

    .line 14
    .line 15
    :cond_0
    sget-boolean v0, Lׅ/s41;->К:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-boolean v0, Lׅ/s41;->у:Z

    .line 20
    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v1, 0x23

    .line 26
    .line 27
    if-lt v0, v1, :cond_3

    .line 28
    .line 29
    :cond_2
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_3
    const/4 v0, 0x0

    .line 32
    return v0
.end method


# virtual methods
.method public final B(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sput p1, Lׅ/mq1;->A:I

    .line 7
    .line 8
    return-void
.end method

.method public final M()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 4
    .line 5
    if-nez v1, :cond_4

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 8
    .line 9
    const-string v2, "dvc_enabled"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lׅ/hq1;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, v0, v3}, Lׅ/hq1;-><init>(Lׅ/nq1;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "no_dvc_gain_mb"

    .line 25
    .line 26
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 33
    .line 34
    new-instance v2, Lׅ/X;

    .line 35
    .line 36
    const/16 v3, 0xa

    .line 37
    .line 38
    invoke-direct {v2, v3, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lׅ/o0;->В()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    const-string v1, "no_dvc_bt_absvol_hint"

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const-string v1, "no_dvc_bt_absvol_hint_15"

    .line 54
    .line 55
    :goto_0
    invoke-virtual {v0, v1}, Lׅ/js1;->f(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "compensate_dvc_vol"

    .line 59
    .line 60
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 71
    .line 72
    const/16 v3, 0x23

    .line 73
    .line 74
    if-ge v2, v3, :cond_1

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    new-instance v2, Lׅ/hq1;

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    invoke-direct {v2, v0, v3}, Lׅ/hq1;-><init>(Lׅ/nq1;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    :goto_1
    iget-object v1, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 96
    .line 97
    const-string v2, "no_dvc_bt_absvol"

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    iget-object v2, v0, Lׅ/js1;->d:Lׅ/as1;

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 108
    .line 109
    .line 110
    :cond_3
    const-string v1, "bluetooth_headset"

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Lׅ/js1;->f(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v1, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 116
    .line 117
    const-string v2, "restore_defaults"

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    new-instance v2, Lׅ/kq1;

    .line 124
    .line 125
    const/4 v3, 0x1

    .line 126
    invoke-direct {v2, v0, v3}, Lׅ/kq1;-><init>(Lׅ/nq1;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    iget-boolean v1, v0, Lׅ/bq1;->k:Z

    .line 133
    .line 134
    if-nez v1, :cond_5

    .line 135
    .line 136
    const-string v1, "dvc_devices"

    .line 137
    .line 138
    iget-object v2, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 139
    .line 140
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 145
    .line 146
    iput-object v1, v0, Lׅ/nq1;->z:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 147
    .line 148
    :cond_5
    iget-object v1, v0, Lׅ/nq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 149
    .line 150
    if-nez v1, :cond_6

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    iget-object v9, v0, Lׅ/nq1;->z:Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 154
    .line 155
    if-nez v9, :cond_7

    .line 156
    .line 157
    :goto_2
    return-void

    .line 158
    :cond_7
    new-instance v1, Lׅ/lw1;

    .line 159
    .line 160
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0}, Lׅ/nq1;->В()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    sget-object v10, Lׅ/mq1;->X:Lׅ/mq1;

    .line 168
    .line 169
    invoke-static {v10, v2}, Lׅ/fw1;->B(Lׅ/q20;I)Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_8

    .line 174
    .line 175
    sget-object v2, Lׅ/qq0;->O:[Ljava/lang/Integer;

    .line 176
    .line 177
    :goto_3
    move-object v11, v2

    .line 178
    goto :goto_4

    .line 179
    :cond_8
    sget-object v2, Lׅ/yu0;->р:[Ljava/lang/Integer;

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :goto_4
    array-length v12, v11

    .line 183
    const/4 v13, 0x0

    .line 184
    const/4 v2, 0x1

    .line 185
    const/4 v14, 0x0

    .line 186
    :goto_5
    if-ge v14, v12, :cond_a

    .line 187
    .line 188
    aget-object v3, v11, v14

    .line 189
    .line 190
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-static {v3}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    if-eqz v2, :cond_9

    .line 199
    .line 200
    const/4 v15, 0x0

    .line 201
    goto :goto_6

    .line 202
    :cond_9
    const-string v5, "\n"

    .line 203
    .line 204
    invoke-virtual {v1, v5}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    move v15, v2

    .line 208
    :goto_6
    iget-object v2, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 209
    .line 210
    invoke-static {v2, v3}, Lׅ/i21;->К(Landroid/content/Context;I)I

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    invoke-static {v1, v2, v5}, Lׅ/e0;->В(Lׅ/lw1;Landroid/content/Context;I)V

    .line 215
    .line 216
    .line 217
    const-string v2, "   "

    .line 218
    .line 219
    invoke-virtual {v1, v2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    new-instance v8, Lׅ/kn;

    .line 223
    .line 224
    const/4 v2, 0x7

    .line 225
    invoke-direct {v8, v2}, Lׅ/kn;-><init>(I)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v0, Lׅ/nq1;->w:Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 229
    .line 230
    const/4 v5, 0x0

    .line 231
    const v6, 0x7f0805d7

    .line 232
    .line 233
    .line 234
    const-string v7, "no_dvc"

    .line 235
    .line 236
    invoke-virtual/range {v0 .. v8}, Lׅ/rq1;->U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 237
    .line 238
    .line 239
    add-int/lit8 v14, v14, 0x1

    .line 240
    .line 241
    move v2, v15

    .line 242
    goto :goto_5

    .line 243
    :cond_a
    invoke-virtual {v0, v1, v10}, Lׅ/rq1;->T(Lׅ/lw1;Lׅ/q20;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v9, v1}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v9}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 250
    .line 251
    .line 252
    return-void
.end method

.method public final O()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/nq1;->G:Lׅ/s0;

    .line 3
    .line 4
    iput-boolean v0, v1, Lׅ/s0;->К:Z

    .line 5
    .line 6
    iget-object v0, v1, Lׅ/s0;->x:Landroid/os/Handler;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/s0;->K:Lׅ/q0;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lׅ/Н;

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    invoke-direct {v2, v3, v1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, v1, Lׅ/s0;->X:Landroid/os/HandlerThread;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 27
    .line 28
    .line 29
    invoke-super {p0}, Lׅ/bq1;->O()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final W(I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    iget v0, v1, Lׅ/nq1;->D:I

    .line 6
    .line 7
    if-ne v2, v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    const-string v0, "bt_absvol_status"

    .line 12
    .line 13
    iget-object v3, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 14
    .line 15
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v3, v0, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    check-cast v0, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 24
    .line 25
    move-object v3, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v3, 0x0

    .line 28
    :goto_0
    if-nez v3, :cond_2

    .line 29
    .line 30
    goto/16 :goto_4

    .line 31
    .line 32
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f08091f

    .line 38
    .line 39
    .line 40
    const/4 v6, 0x2

    .line 41
    const v7, 0x7f08009f

    .line 42
    .line 43
    .line 44
    const v8, 0x7f08040d

    .line 45
    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v10, 0x1

    .line 49
    iget-object v11, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 50
    .line 51
    if-eqz v2, :cond_a

    .line 52
    .line 53
    if-eq v2, v10, :cond_9

    .line 54
    .line 55
    if-eq v2, v6, :cond_8

    .line 56
    .line 57
    const/4 v12, 0x3

    .line 58
    if-eq v2, v12, :cond_7

    .line 59
    .line 60
    const/4 v12, 0x4

    .line 61
    if-eq v2, v12, :cond_5

    .line 62
    .line 63
    iget-boolean v12, v1, Lׅ/nq1;->F:Z

    .line 64
    .line 65
    if-eqz v12, :cond_3

    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_3
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v12, Lׅ/b40;->H:Lׅ/xu1;

    .line 74
    .line 75
    iget-boolean v12, v12, Lׅ/ih;->А:Z

    .line 76
    .line 77
    if-eqz v12, :cond_4

    .line 78
    .line 79
    invoke-virtual {v11, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {v11, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    :goto_1
    move-object v8, v7

    .line 89
    const/4 v12, 0x0

    .line 90
    :goto_2
    move-object v7, v0

    .line 91
    goto/16 :goto_5

    .line 92
    .line 93
    :cond_5
    const v0, 0x7f080097

    .line 94
    .line 95
    .line 96
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sget-object v12, Lׅ/b40;->H:Lׅ/xu1;

    .line 101
    .line 102
    iget-boolean v12, v12, Lׅ/ih;->А:Z

    .line 103
    .line 104
    if-eqz v12, :cond_6

    .line 105
    .line 106
    invoke-virtual {v11, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    invoke-virtual {v11, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    :goto_3
    iput-boolean v10, v1, Lׅ/nq1;->F:Z

    .line 116
    .line 117
    const v8, 0x7f020560

    .line 118
    .line 119
    .line 120
    move-object v8, v7

    .line 121
    const v12, 0x7f020560

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_7
    const v0, 0x7f0804ee

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-boolean v9, v1, Lׅ/nq1;->F:Z

    .line 133
    .line 134
    const-string v7, "-"

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_8
    const v0, 0x7f0801b3

    .line 138
    .line 139
    .line 140
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v11, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    iput-boolean v10, v1, Lׅ/nq1;->F:Z

    .line 149
    .line 150
    const v8, 0x7f020344

    .line 151
    .line 152
    .line 153
    move-object v8, v7

    .line 154
    const v12, 0x7f020344

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_9
    const v0, 0x7f0801dc

    .line 159
    .line 160
    .line 161
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v11, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    iput-boolean v10, v1, Lׅ/nq1;->F:Z

    .line 170
    .line 171
    const v8, 0x7f020345

    .line 172
    .line 173
    .line 174
    move-object v8, v7

    .line 175
    const v12, 0x7f020345

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_a
    iget-boolean v12, v1, Lׅ/nq1;->F:Z

    .line 180
    .line 181
    if-eqz v12, :cond_b

    .line 182
    .line 183
    :goto_4
    return-void

    .line 184
    :cond_b
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    sget-object v12, Lׅ/b40;->H:Lׅ/xu1;

    .line 189
    .line 190
    iget-boolean v12, v12, Lׅ/ih;->А:Z

    .line 191
    .line 192
    if-eqz v12, :cond_c

    .line 193
    .line 194
    invoke-virtual {v11, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    goto :goto_1

    .line 199
    :cond_c
    invoke-virtual {v11, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    goto :goto_1

    .line 204
    :goto_5
    const-string v0, "dvc_bt_msg"

    .line 205
    .line 206
    iget-object v13, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 207
    .line 208
    invoke-virtual {v13, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    move-object v13, v0

    .line 213
    check-cast v13, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 214
    .line 215
    if-eqz v13, :cond_21

    .line 216
    .line 217
    if-ne v2, v6, :cond_d

    .line 218
    .line 219
    const/4 v6, 0x1

    .line 220
    goto :goto_6

    .line 221
    :cond_d
    const/4 v6, 0x0

    .line 222
    :goto_6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 223
    .line 224
    const/16 v14, 0x18

    .line 225
    .line 226
    if-lt v0, v14, :cond_20

    .line 227
    .line 228
    sget-boolean v14, Lׅ/s41;->K:Z

    .line 229
    .line 230
    iget-object v15, v1, Lׅ/nq1;->E:[Z

    .line 231
    .line 232
    const/16 v10, 0x21

    .line 233
    .line 234
    const v9, 0x7f080610

    .line 235
    .line 236
    .line 237
    const-string v4, "\n\n"

    .line 238
    .line 239
    if-eqz v14, :cond_f

    .line 240
    .line 241
    if-lt v0, v10, :cond_f

    .line 242
    .line 243
    if-eqz v6, :cond_e

    .line 244
    .line 245
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    goto :goto_7

    .line 250
    :cond_e
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    const v6, 0x7f08076f

    .line 255
    .line 256
    .line 257
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    invoke-static {v0, v4, v6}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    :goto_7
    invoke-virtual {v13, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 266
    .line 267
    .line 268
    new-instance v0, Lׅ/iq1;

    .line 269
    .line 270
    const/4 v4, 0x1

    .line 271
    invoke-direct {v0, v11, v15, v4}, Lׅ/iq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;[ZI)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_15

    .line 278
    .line 279
    :cond_f
    sget-boolean v14, Lׅ/s41;->у:Z

    .line 280
    .line 281
    if-eqz v14, :cond_11

    .line 282
    .line 283
    if-ge v0, v10, :cond_11

    .line 284
    .line 285
    if-eqz v6, :cond_10

    .line 286
    .line 287
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    goto :goto_8

    .line 292
    :cond_10
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    const v6, 0x7f08076f

    .line 297
    .line 298
    .line 299
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    invoke-static {v0, v4, v6}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    :goto_8
    invoke-virtual {v13, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 308
    .line 309
    .line 310
    new-instance v0, Lׅ/iq1;

    .line 311
    .line 312
    const/4 v4, 0x0

    .line 313
    invoke-direct {v0, v11, v15, v4}, Lׅ/iq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;[ZI)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 317
    .line 318
    .line 319
    goto/16 :goto_15

    .line 320
    .line 321
    :cond_11
    invoke-static {}, Lׅ/nq1;->Y()Z

    .line 322
    .line 323
    .line 324
    move-result v10

    .line 325
    if-eqz v10, :cond_13

    .line 326
    .line 327
    const v0, 0x7f080533

    .line 328
    .line 329
    .line 330
    if-eqz v6, :cond_12

    .line 331
    .line 332
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    goto :goto_9

    .line 337
    :cond_12
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    const v6, 0x7f08079e

    .line 342
    .line 343
    .line 344
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    const v9, 0x7f08076f

    .line 349
    .line 350
    .line 351
    invoke-virtual {v11, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    new-instance v10, Ljava/lang/StringBuilder;

    .line 356
    .line 357
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    :goto_9
    const v4, 0x7f080513

    .line 380
    .line 381
    .line 382
    invoke-virtual {v13, v4}, Landroid/preference/Preference;->setTitle(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v13, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 386
    .line 387
    .line 388
    new-instance v0, Lׅ/ak1;

    .line 389
    .line 390
    const/4 v4, 0x1

    .line 391
    invoke-direct {v0, v11, v15, v1, v4}, Lׅ/ak1;-><init>(Landroid/content/Context;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_15

    .line 398
    .line 399
    :cond_13
    sget-boolean v10, Lׅ/s41;->X:Z

    .line 400
    .line 401
    if-eqz v10, :cond_15

    .line 402
    .line 403
    const/16 v10, 0x1d

    .line 404
    .line 405
    if-lt v0, v10, :cond_14

    .line 406
    .line 407
    sget v0, Lׅ/s41;->P:I

    .line 408
    .line 409
    const v10, 0x608c6fd0

    .line 410
    .line 411
    .line 412
    if-lt v0, v10, :cond_14

    .line 413
    .line 414
    const v10, 0x613109a0

    .line 415
    .line 416
    .line 417
    if-lt v0, v10, :cond_17

    .line 418
    .line 419
    :cond_14
    sget v0, Lׅ/s41;->P:I

    .line 420
    .line 421
    const v10, 0x62790ea5

    .line 422
    .line 423
    .line 424
    if-ge v0, v10, :cond_17

    .line 425
    .line 426
    :cond_15
    sget-boolean v0, Lׅ/s41;->А:Z

    .line 427
    .line 428
    if-eqz v0, :cond_16

    .line 429
    .line 430
    const-string v0, "ro.build.version.emui"

    .line 431
    .line 432
    invoke-static {v0}, Lׅ/s41;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 437
    .line 438
    .line 439
    move-result v10

    .line 440
    if-nez v10, :cond_16

    .line 441
    .line 442
    const-string v10, "EmotionUI_"

    .line 443
    .line 444
    invoke-virtual {v0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 445
    .line 446
    .line 447
    move-result v10

    .line 448
    if-eqz v10, :cond_16

    .line 449
    .line 450
    const/4 v10, -0x1

    .line 451
    const/16 v14, 0xa

    .line 452
    .line 453
    const/4 v9, 0x0

    .line 454
    invoke-static {v0, v14, v10, v14, v9}, Lcom/auris/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 455
    .line 456
    .line 457
    move-result v0

    .line 458
    move v9, v0

    .line 459
    goto :goto_a

    .line 460
    :cond_16
    const/4 v9, 0x0

    .line 461
    :goto_a
    const/16 v0, 0xc

    .line 462
    .line 463
    if-lt v9, v0, :cond_18

    .line 464
    .line 465
    :cond_17
    const/4 v9, 0x1

    .line 466
    goto :goto_b

    .line 467
    :cond_18
    const/4 v9, 0x0

    .line 468
    :goto_b
    const-string v10, ""

    .line 469
    .line 470
    if-eqz v6, :cond_19

    .line 471
    .line 472
    move-object v14, v10

    .line 473
    goto :goto_c

    .line 474
    :cond_19
    const v0, 0x7f08076f

    .line 475
    .line 476
    .line 477
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    move-object v14, v0

    .line 482
    :goto_c
    if-nez v9, :cond_1b

    .line 483
    .line 484
    :try_start_0
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 485
    .line 486
    .line 487
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 488
    move/from16 v16, v6

    .line 489
    .line 490
    :try_start_1
    const-string v6, "development_settings_enabled"

    .line 491
    .line 492
    invoke-static {v0, v6}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 493
    .line 494
    .line 495
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 496
    if-eqz v0, :cond_1a

    .line 497
    .line 498
    const/4 v0, 0x1

    .line 499
    goto :goto_d

    .line 500
    :cond_1a
    const/4 v0, 0x0

    .line 501
    :goto_d
    move-object/from16 v17, v10

    .line 502
    .line 503
    goto :goto_10

    .line 504
    :catchall_0
    move-exception v0

    .line 505
    goto :goto_e

    .line 506
    :catchall_1
    move-exception v0

    .line 507
    move/from16 v16, v6

    .line 508
    .line 509
    :goto_e
    const-string v6, "SettingsHelperAudioDvc"

    .line 510
    .line 511
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v0

    .line 515
    move-object/from16 v17, v10

    .line 516
    .line 517
    const/4 v10, 0x0

    .line 518
    invoke-static {v6, v0, v10}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 519
    .line 520
    .line 521
    goto :goto_f

    .line 522
    :cond_1b
    move/from16 v16, v6

    .line 523
    .line 524
    move-object/from16 v17, v10

    .line 525
    .line 526
    :goto_f
    const/4 v0, 0x0

    .line 527
    :goto_10
    if-nez v0, :cond_1c

    .line 528
    .line 529
    if-eqz v9, :cond_1d

    .line 530
    .line 531
    :cond_1c
    const v6, 0x7f080610

    .line 532
    .line 533
    .line 534
    goto :goto_12

    .line 535
    :cond_1d
    if-eqz v16, :cond_1e

    .line 536
    .line 537
    move-object/from16 v10, v17

    .line 538
    .line 539
    goto :goto_11

    .line 540
    :cond_1e
    invoke-static {v14, v4}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v10

    .line 544
    :goto_11
    const v0, 0x7f08060f

    .line 545
    .line 546
    .line 547
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    invoke-static {v10, v0}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    new-instance v4, Lׅ/kq1;

    .line 556
    .line 557
    const/4 v6, 0x0

    .line 558
    invoke-direct {v4, v1, v6}, Lׅ/kq1;-><init>(Lׅ/nq1;I)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v13, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 562
    .line 563
    .line 564
    goto :goto_14

    .line 565
    :goto_12
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    if-eqz v16, :cond_1f

    .line 570
    .line 571
    move-object/from16 v10, v17

    .line 572
    .line 573
    goto :goto_13

    .line 574
    :cond_1f
    invoke-static {v4, v14}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v10

    .line 578
    :goto_13
    invoke-static {v0, v10}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    new-instance v4, Lׅ/jq1;

    .line 583
    .line 584
    invoke-direct {v4, v9, v11, v15}, Lׅ/jq1;-><init>(ZLcom/auris/audioplayer/preference/SettingsActivity;[Z)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v13, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 588
    .line 589
    .line 590
    :goto_14
    invoke-virtual {v13, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 591
    .line 592
    .line 593
    goto :goto_15

    .line 594
    :cond_20
    invoke-virtual {v13}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v0

    .line 598
    invoke-virtual {v1, v0}, Lׅ/js1;->f(Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    :cond_21
    :goto_15
    invoke-static {}, Lׅ/nq1;->Y()Z

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    if-eqz v0, :cond_22

    .line 606
    .line 607
    const v0, 0x7f0805ac

    .line 608
    .line 609
    .line 610
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    goto :goto_16

    .line 615
    :cond_22
    const v0, 0x7f0804ca

    .line 616
    .line 617
    .line 618
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v0

    .line 622
    :goto_16
    new-instance v4, Ljava/lang/StringBuilder;

    .line 623
    .line 624
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    const-string v0, " \u2794 <b>"

    .line 631
    .line 632
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    const-string v6, "</b>"

    .line 639
    .line 640
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 648
    .line 649
    .line 650
    const-string v4, "<br>"

    .line 651
    .line 652
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 653
    .line 654
    .line 655
    const v4, 0x7f080527

    .line 656
    .line 657
    .line 658
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v4

    .line 662
    new-instance v7, Ljava/lang/StringBuilder;

    .line 663
    .line 664
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 668
    .line 669
    .line 670
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 677
    .line 678
    .line 679
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    const/4 v4, 0x1

    .line 691
    const/4 v10, 0x0

    .line 692
    invoke-static {v11, v0, v4, v10, v10}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    invoke-virtual {v3, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 697
    .line 698
    .line 699
    if-eqz v12, :cond_23

    .line 700
    .line 701
    invoke-virtual {v3, v12}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 702
    .line 703
    .line 704
    goto :goto_17

    .line 705
    :cond_23
    const/4 v9, 0x0

    .line 706
    invoke-virtual {v3, v9}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 707
    .line 708
    .line 709
    :goto_17
    invoke-virtual {v3}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 710
    .line 711
    .line 712
    iput v2, v1, Lׅ/nq1;->D:I

    .line 713
    .line 714
    return-void
.end method

.method public final А(Ljava/lang/String;)Lׅ/q20;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/mq1;->valueOf(Ljava/lang/String;)Lׅ/mq1;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final В()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nq1;->v:Lׅ/eq1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v0, Lׅ/mq1;->A:I

    .line 7
    .line 8
    return v0
.end method

.method public final С()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/bq1;->С()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/nq1;->E:[Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-boolean v2, v0, v1

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    aput-boolean v1, v0, v1

    .line 12
    .line 13
    invoke-static {}, Lׅ/nq1;->Y()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const v0, 0x7f0805ac

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7f0804ca

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const v2, 0x7f08076f

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const v3, 0x7f0804da

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, "\n\n"

    .line 55
    .line 56
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p0, v0, v1}, Lׅ/js1;->E(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v0, p0, Lׅ/nq1;->G:Lׅ/s0;

    .line 70
    .line 71
    iget-object v1, v0, Lׅ/s0;->X:Landroid/os/HandlerThread;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_2

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 80
    .line 81
    .line 82
    :cond_2
    iget-object v2, v0, Lׅ/s0;->x:Landroid/os/Handler;

    .line 83
    .line 84
    if-nez v2, :cond_3

    .line 85
    .line 86
    new-instance v2, Landroid/os/Handler;

    .line 87
    .line 88
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 93
    .line 94
    .line 95
    iput-object v2, v0, Lׅ/s0;->x:Landroid/os/Handler;

    .line 96
    .line 97
    :cond_3
    const/4 v1, 0x1

    .line 98
    iput-boolean v1, v0, Lׅ/s0;->К:Z

    .line 99
    .line 100
    iget-object v0, v0, Lׅ/s0;->K:Lׅ/q0;

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final с()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/nq1;->G:Lׅ/s0;

    .line 3
    .line 4
    iput-boolean v0, v1, Lׅ/s0;->К:Z

    .line 5
    .line 6
    iget-object v0, v1, Lׅ/s0;->x:Landroid/os/Handler;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/s0;->K:Lׅ/q0;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lׅ/Н;

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    invoke-direct {v2, v3, v1}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-super {p0}, Lׅ/rq1;->с()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
