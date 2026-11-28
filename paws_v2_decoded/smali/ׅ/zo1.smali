.class public final Lׅ/zo1;
.super Lׅ/dp1;
.source "_"

# interfaces
.implements Lׅ/g10;


# instance fields
.field public final D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

.field public E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

.field public F:I

.field public final G:[Z

.field public I:Z

.field public final J:Lׅ/v0;

.field public L:Landroid/preference/PreferenceScreen;

.field public final synthetic z:Lׅ/qo1;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160003

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/dp1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Lׅ/yo1;->B:Lׅ/qo1;

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/zo1;->z:Lׅ/qo1;

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 24
    .line 25
    iput-object p1, p0, Lׅ/zo1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 26
    .line 27
    const/4 p1, -0x1

    .line 28
    iput p1, p0, Lׅ/zo1;->F:I

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    new-array p1, p1, [Z

    .line 32
    .line 33
    iput-object p1, p0, Lׅ/zo1;->G:[Z

    .line 34
    .line 35
    new-instance p1, Lׅ/v0;

    .line 36
    .line 37
    iget-object p2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 38
    .line 39
    invoke-direct {p1, p2, p0}, Lׅ/v0;-><init>(Landroid/content/Context;Lׅ/zo1;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lׅ/zo1;->J:Lׅ/v0;

    .line 43
    .line 44
    return-void
.end method

.method public static d0()Z
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/p31;->В:Z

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
    sget-boolean v0, Lׅ/p31;->K:Z

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-boolean v0, Lׅ/p31;->К:Z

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
    iget-object v0, p0, Lׅ/zo1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sput p1, Lׅ/yo1;->A:I

    .line 7
    .line 8
    return-void
.end method

.method public final C()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/zo1;->J:Lׅ/v0;

    .line 3
    .line 4
    iput-boolean v0, v1, Lׅ/v0;->К:Z

    .line 5
    .line 6
    iget-object v0, v1, Lׅ/v0;->x:Landroid/os/Handler;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/v0;->K:Lׅ/t0;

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
    iget-object v0, v1, Lׅ/v0;->X:Landroid/os/HandlerThread;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    .line 27
    .line 28
    .line 29
    invoke-super {p0}, Lׅ/no1;->C()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final S()V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/zo1;->L:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 6
    .line 7
    const/4 v9, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    iget-object v10, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 10
    .line 11
    if-eq v1, v2, :cond_6

    .line 12
    .line 13
    const-string v1, "dvc_enabled"

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lׅ/to1;

    .line 20
    .line 21
    invoke-direct {v2, v0, v9}, Lׅ/to1;-><init>(Lׅ/zo1;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "no_dvc_gain_mb"

    .line 28
    .line 29
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 36
    .line 37
    new-instance v2, Lׅ/X;

    .line 38
    .line 39
    const/16 v4, 0xa

    .line 40
    .line 41
    invoke-direct {v2, v4, v0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/kj1;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lׅ/r0;->В()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    const-string v1, "no_dvc_bt_absvol_hint"

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const-string v1, "no_dvc_bt_absvol_hint_15"

    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 62
    .line 63
    const-string v2, "no_dvc_bt_absvol_shizuku_hint"

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    move-object v11, v1

    .line 70
    check-cast v11, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 71
    .line 72
    invoke-static {}, Lׅ/mr;->m()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_1

    .line 77
    .line 78
    if-eqz v11, :cond_2

    .line 79
    .line 80
    const v1, 0x7f080030

    .line 81
    .line 82
    .line 83
    invoke-virtual {v10, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    const/16 v22, 0x3f8

    .line 88
    .line 89
    const/16 v23, 0x0

    .line 90
    .line 91
    const/4 v12, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    const/16 v17, 0x0

    .line 97
    .line 98
    const/16 v18, 0x0

    .line 99
    .line 100
    const/16 v19, 0x0

    .line 101
    .line 102
    const/16 v20, 0x0

    .line 103
    .line 104
    const/16 v21, 0x0

    .line 105
    .line 106
    invoke-static/range {v11 .. v23}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setLines$default(Lcom/maxmpz/audioplayer/preference/RawTextPreference;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-virtual {v0, v2}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    :goto_1
    const-string v1, "compensate_dvc_vol"

    .line 114
    .line 115
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 116
    .line 117
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 122
    .line 123
    if-eqz v1, :cond_4

    .line 124
    .line 125
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    .line 127
    const/16 v4, 0x23

    .line 128
    .line 129
    if-ge v2, v4, :cond_3

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-eqz v2, :cond_4

    .line 136
    .line 137
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    new-instance v2, Lׅ/to1;

    .line 142
    .line 143
    invoke-direct {v2, v0, v3}, Lׅ/to1;-><init>(Lׅ/zo1;I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 147
    .line 148
    .line 149
    :cond_4
    :goto_2
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 150
    .line 151
    const-string v2, "no_dvc_bt_absvol"

    .line 152
    .line 153
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-eqz v1, :cond_5

    .line 158
    .line 159
    iget-object v2, v0, Lׅ/yq1;->f:Lׅ/nq1;

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 162
    .line 163
    .line 164
    :cond_5
    const-string v1, "bluetooth_headset"

    .line 165
    .line 166
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string v1, "peq_shizuku_absvol"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v1, "peq_shizuku_absvol_static"

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    const-string v1, "peq_shizuku_absvol_hint"

    .line 180
    .line 181
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 185
    .line 186
    const-string v2, "restore_defaults"

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    new-instance v2, Lׅ/wo1;

    .line 193
    .line 194
    invoke-direct {v2, v0, v3}, Lׅ/wo1;-><init>(Lׅ/zo1;I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 198
    .line 199
    .line 200
    :cond_6
    iget-object v1, v0, Lׅ/zo1;->L:Landroid/preference/PreferenceScreen;

    .line 201
    .line 202
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 203
    .line 204
    if-eq v1, v2, :cond_7

    .line 205
    .line 206
    const-string v1, "dvc_devices"

    .line 207
    .line 208
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 213
    .line 214
    iput-object v1, v0, Lׅ/zo1;->E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 215
    .line 216
    :cond_7
    iget-object v1, v0, Lׅ/zo1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 217
    .line 218
    if-nez v1, :cond_8

    .line 219
    .line 220
    goto :goto_7

    .line 221
    :cond_8
    iget-object v11, v0, Lׅ/zo1;->E:Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 222
    .line 223
    if-nez v11, :cond_9

    .line 224
    .line 225
    goto :goto_7

    .line 226
    :cond_9
    new-instance v1, Lׅ/dw1;

    .line 227
    .line 228
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Lׅ/zo1;->В()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    sget-object v12, Lׅ/yo1;->X:Lׅ/yo1;

    .line 236
    .line 237
    invoke-static {v12, v2}, Lׅ/hw1;->B(Lׅ/f10;I)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-eqz v2, :cond_a

    .line 242
    .line 243
    sget-object v2, Lׅ/vp0;->Н:[Ljava/lang/Integer;

    .line 244
    .line 245
    :goto_3
    move-object v13, v2

    .line 246
    goto :goto_4

    .line 247
    :cond_a
    sget-object v2, Lׅ/tt0;->р:[Ljava/lang/Integer;

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :goto_4
    array-length v14, v13

    .line 251
    const/4 v15, 0x0

    .line 252
    :goto_5
    if-ge v15, v14, :cond_c

    .line 253
    .line 254
    aget-object v2, v13, v15

    .line 255
    .line 256
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    invoke-static {v2}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    if-eqz v3, :cond_b

    .line 265
    .line 266
    const/16 v16, 0x0

    .line 267
    .line 268
    goto :goto_6

    .line 269
    :cond_b
    const-string v5, "\n"

    .line 270
    .line 271
    invoke-virtual {v1, v5}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 272
    .line 273
    .line 274
    move/from16 v16, v3

    .line 275
    .line 276
    :goto_6
    invoke-static {v10, v2}, Lׅ/f11;->К(Landroid/content/Context;I)I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    invoke-static {v1, v10, v3}, Lׅ/h0;->B(Lׅ/dw1;Landroid/content/Context;I)V

    .line 281
    .line 282
    .line 283
    const-string v3, "   "

    .line 284
    .line 285
    invoke-virtual {v1, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 286
    .line 287
    .line 288
    new-instance v8, Lׅ/tm;

    .line 289
    .line 290
    const/16 v3, 0x8

    .line 291
    .line 292
    invoke-direct {v8, v3}, Lׅ/tm;-><init>(I)V

    .line 293
    .line 294
    .line 295
    move v3, v2

    .line 296
    iget-object v2, v0, Lׅ/zo1;->D:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 297
    .line 298
    const/4 v5, 0x0

    .line 299
    const v6, 0x7f080665

    .line 300
    .line 301
    .line 302
    const-string v7, "no_dvc"

    .line 303
    .line 304
    invoke-virtual/range {v0 .. v8}, Lׅ/dp1;->a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 305
    .line 306
    .line 307
    add-int/lit8 v15, v15, 0x1

    .line 308
    .line 309
    move/from16 v3, v16

    .line 310
    .line 311
    goto :goto_5

    .line 312
    :cond_c
    invoke-virtual {v0, v1, v12}, Lׅ/dp1;->Y(Lׅ/dw1;Lׅ/f10;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v11, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 319
    .line 320
    .line 321
    :goto_7
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 322
    .line 323
    iput-object v1, v0, Lׅ/zo1;->L:Landroid/preference/PreferenceScreen;

    .line 324
    .line 325
    return-void
.end method

.method public final a()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/no1;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/zo1;->G:[Z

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
    invoke-static {}, Lׅ/zo1;->d0()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const v0, 0x7f08063a

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7f080554

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const v2, 0x7f080804

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const v3, 0x7f080564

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
    invoke-virtual {p0, v0, v1}, Lׅ/yq1;->I(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v0, p0, Lׅ/zo1;->J:Lׅ/v0;

    .line 70
    .line 71
    iget-object v1, v0, Lׅ/v0;->X:Landroid/os/HandlerThread;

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
    iget-object v2, v0, Lׅ/v0;->x:Landroid/os/Handler;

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
    iput-object v2, v0, Lׅ/v0;->x:Landroid/os/Handler;

    .line 96
    .line 97
    :cond_3
    const/4 v1, 0x1

    .line 98
    iput-boolean v1, v0, Lׅ/v0;->К:Z

    .line 99
    .line 100
    iget-object v0, v0, Lׅ/v0;->K:Lׅ/t0;

    .line 101
    .line 102
    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final c0(I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v2, p1

    .line 4
    .line 5
    iget v0, v1, Lׅ/zo1;->F:I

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
    iget-object v3, v1, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 14
    .line 15
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v3, v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    check-cast v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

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
    const v0, 0x7f0809e0

    .line 38
    .line 39
    .line 40
    const/4 v6, 0x2

    .line 41
    const v7, 0x7f080102

    .line 42
    .line 43
    .line 44
    const v8, 0x7f080496

    .line 45
    .line 46
    .line 47
    const/4 v9, 0x0

    .line 48
    const/4 v10, 0x1

    .line 49
    iget-object v11, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    iget-boolean v12, v1, Lׅ/zo1;->I:Z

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
    sget-object v12, Lׅ/p20;->Р:Lׅ/mt1;

    .line 74
    .line 75
    iget-boolean v12, v12, Lׅ/hh;->А:Z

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
    const v0, 0x7f0800fa

    .line 94
    .line 95
    .line 96
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sget-object v12, Lׅ/p20;->Р:Lׅ/mt1;

    .line 101
    .line 102
    iget-boolean v12, v12, Lׅ/hh;->А:Z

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
    iput-boolean v10, v1, Lׅ/zo1;->I:Z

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
    const v0, 0x7f080578

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-boolean v9, v1, Lׅ/zo1;->I:Z

    .line 133
    .line 134
    const-string v7, "-"

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_8
    const v0, 0x7f08021a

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
    iput-boolean v10, v1, Lׅ/zo1;->I:Z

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
    const v0, 0x7f080248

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
    iput-boolean v10, v1, Lׅ/zo1;->I:Z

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
    iget-boolean v12, v1, Lׅ/zo1;->I:Z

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
    sget-object v12, Lׅ/p20;->Р:Lׅ/mt1;

    .line 189
    .line 190
    iget-boolean v12, v12, Lׅ/hh;->А:Z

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
    iget-object v13, v1, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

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
    check-cast v13, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 214
    .line 215
    if-eqz v13, :cond_22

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
    if-lt v0, v14, :cond_21

    .line 227
    .line 228
    sget-boolean v14, Lׅ/p31;->Н:Z

    .line 229
    .line 230
    iget-object v15, v1, Lׅ/zo1;->G:[Z

    .line 231
    .line 232
    const/16 v4, 0x21

    .line 233
    .line 234
    const v10, 0x7f0806a2

    .line 235
    .line 236
    .line 237
    const-string v9, "\n\n"

    .line 238
    .line 239
    if-eqz v14, :cond_f

    .line 240
    .line 241
    if-lt v0, v4, :cond_f

    .line 242
    .line 243
    if-eqz v6, :cond_e

    .line 244
    .line 245
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    goto :goto_7

    .line 250
    :cond_e
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    const v4, 0x7f080804

    .line 255
    .line 256
    .line 257
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-static {v0, v9, v4}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    :goto_7
    invoke-virtual {v13, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 266
    .line 267
    .line 268
    new-instance v0, Lׅ/uo1;

    .line 269
    .line 270
    const/4 v4, 0x1

    .line 271
    invoke-direct {v0, v11, v15, v4}, Lׅ/uo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;[ZI)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_16

    .line 278
    .line 279
    :cond_f
    sget-boolean v14, Lׅ/p31;->К:Z

    .line 280
    .line 281
    if-eqz v14, :cond_11

    .line 282
    .line 283
    if-ge v0, v4, :cond_11

    .line 284
    .line 285
    if-eqz v6, :cond_10

    .line 286
    .line 287
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    goto :goto_8

    .line 292
    :cond_10
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    const v4, 0x7f080804

    .line 297
    .line 298
    .line 299
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-static {v0, v9, v4}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    :goto_8
    invoke-virtual {v13, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 308
    .line 309
    .line 310
    new-instance v0, Lׅ/uo1;

    .line 311
    .line 312
    const/4 v4, 0x0

    .line 313
    invoke-direct {v0, v11, v15, v4}, Lׅ/uo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;[ZI)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 317
    .line 318
    .line 319
    goto/16 :goto_16

    .line 320
    .line 321
    :cond_11
    invoke-static {}, Lׅ/zo1;->d0()Z

    .line 322
    .line 323
    .line 324
    move-result v4

    .line 325
    if-eqz v4, :cond_13

    .line 326
    .line 327
    const v0, 0x7f0805be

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
    const v4, 0x7f080833

    .line 342
    .line 343
    .line 344
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    const v6, 0x7f080804

    .line 349
    .line 350
    .line 351
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v6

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
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    const v4, 0x7f08059e

    .line 380
    .line 381
    .line 382
    invoke-virtual {v13, v4}, Landroid/preference/Preference;->setTitle(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v13, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 386
    .line 387
    .line 388
    new-instance v0, Lׅ/qi1;

    .line 389
    .line 390
    const/4 v4, 0x1

    .line 391
    invoke-direct {v0, v11, v15, v1, v4}, Lׅ/qi1;-><init>(Landroid/content/Context;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v13, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_16

    .line 398
    .line 399
    :cond_13
    sget-boolean v4, Lׅ/p31;->x:Z

    .line 400
    .line 401
    if-eqz v4, :cond_16

    .line 402
    .line 403
    const/16 v4, 0x1d

    .line 404
    .line 405
    if-lt v0, v4, :cond_15

    .line 406
    .line 407
    sget v4, Lׅ/p31;->р:I

    .line 408
    .line 409
    const v14, 0x608c6fd0

    .line 410
    .line 411
    .line 412
    if-lt v4, v14, :cond_15

    .line 413
    .line 414
    const v14, 0x613109a0

    .line 415
    .line 416
    .line 417
    if-lt v4, v14, :cond_14

    .line 418
    .line 419
    goto :goto_a

    .line 420
    :cond_14
    move/from16 v17, v6

    .line 421
    .line 422
    goto :goto_c

    .line 423
    :cond_15
    :goto_a
    sget v4, Lׅ/p31;->р:I

    .line 424
    .line 425
    const v14, 0x62790ea5

    .line 426
    .line 427
    .line 428
    if-ge v4, v14, :cond_14

    .line 429
    .line 430
    :cond_16
    sget-boolean v4, Lׅ/p31;->А:Z

    .line 431
    .line 432
    if-eqz v4, :cond_17

    .line 433
    .line 434
    const-string v4, "ro.build.version.emui"

    .line 435
    .line 436
    invoke-static {v4}, Lׅ/p31;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 441
    .line 442
    .line 443
    move-result v14

    .line 444
    if-nez v14, :cond_17

    .line 445
    .line 446
    const-string v14, "EmotionUI_"

    .line 447
    .line 448
    invoke-virtual {v4, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 449
    .line 450
    .line 451
    move-result v14

    .line 452
    if-eqz v14, :cond_17

    .line 453
    .line 454
    const/4 v14, -0x1

    .line 455
    const/16 v10, 0xa

    .line 456
    .line 457
    move/from16 v17, v6

    .line 458
    .line 459
    const/4 v6, 0x0

    .line 460
    invoke-static {v4, v10, v14, v10, v6}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 461
    .line 462
    .line 463
    move-result v4

    .line 464
    goto :goto_b

    .line 465
    :cond_17
    move/from16 v17, v6

    .line 466
    .line 467
    const/4 v4, 0x0

    .line 468
    :goto_b
    const/16 v6, 0xc

    .line 469
    .line 470
    if-ge v4, v6, :cond_19

    .line 471
    .line 472
    const/16 v4, 0x23

    .line 473
    .line 474
    if-lt v0, v4, :cond_18

    .line 475
    .line 476
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 477
    .line 478
    const-string v4, "HONOR"

    .line 479
    .line 480
    invoke-static {v0, v4}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    if-eqz v0, :cond_18

    .line 485
    .line 486
    goto :goto_c

    .line 487
    :cond_18
    const/4 v4, 0x0

    .line 488
    goto :goto_d

    .line 489
    :cond_19
    :goto_c
    const/4 v4, 0x1

    .line 490
    :goto_d
    const-string v6, ""

    .line 491
    .line 492
    if-eqz v17, :cond_1a

    .line 493
    .line 494
    move-object v10, v6

    .line 495
    goto :goto_e

    .line 496
    :cond_1a
    const v0, 0x7f080804

    .line 497
    .line 498
    .line 499
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    move-object v10, v0

    .line 504
    :goto_e
    if-nez v4, :cond_1c

    .line 505
    .line 506
    :try_start_0
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    const-string v14, "development_settings_enabled"

    .line 511
    .line 512
    invoke-static {v0, v14}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 513
    .line 514
    .line 515
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 516
    if-eqz v0, :cond_1b

    .line 517
    .line 518
    const/4 v0, 0x1

    .line 519
    goto :goto_f

    .line 520
    :cond_1b
    const/4 v0, 0x0

    .line 521
    :goto_f
    move-object/from16 v16, v6

    .line 522
    .line 523
    goto :goto_11

    .line 524
    :catchall_0
    move-exception v0

    .line 525
    const-string v14, "SettingsHelperAudioDvc"

    .line 526
    .line 527
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    move-object/from16 v16, v6

    .line 532
    .line 533
    const/4 v6, 0x0

    .line 534
    invoke-static {v14, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 535
    .line 536
    .line 537
    goto :goto_10

    .line 538
    :cond_1c
    move-object/from16 v16, v6

    .line 539
    .line 540
    :goto_10
    const/4 v0, 0x0

    .line 541
    :goto_11
    if-nez v0, :cond_1d

    .line 542
    .line 543
    if-eqz v4, :cond_1e

    .line 544
    .line 545
    :cond_1d
    const v6, 0x7f0806a2

    .line 546
    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_1e
    if-eqz v17, :cond_1f

    .line 550
    .line 551
    move-object/from16 v6, v16

    .line 552
    .line 553
    goto :goto_12

    .line 554
    :cond_1f
    invoke-static {v10, v9}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v6

    .line 558
    :goto_12
    const v0, 0x7f0806a1

    .line 559
    .line 560
    .line 561
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    invoke-static {v6, v0}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    new-instance v4, Lׅ/wo1;

    .line 570
    .line 571
    const/4 v6, 0x0

    .line 572
    invoke-direct {v4, v1, v6}, Lׅ/wo1;-><init>(Lׅ/zo1;I)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v13, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 576
    .line 577
    .line 578
    goto :goto_15

    .line 579
    :goto_13
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    if-eqz v17, :cond_20

    .line 584
    .line 585
    move-object/from16 v6, v16

    .line 586
    .line 587
    goto :goto_14

    .line 588
    :cond_20
    invoke-static {v9, v10}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v6

    .line 592
    :goto_14
    invoke-static {v0, v6}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    new-instance v6, Lׅ/vo1;

    .line 597
    .line 598
    invoke-direct {v6, v4, v11, v15}, Lׅ/vo1;-><init>(ZLcom/maxmpz/audioplayer/preference/SettingsActivity;[Z)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v13, v6}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 602
    .line 603
    .line 604
    :goto_15
    invoke-virtual {v13, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 605
    .line 606
    .line 607
    goto :goto_16

    .line 608
    :cond_21
    invoke-virtual {v13}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    invoke-virtual {v1, v0}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    :cond_22
    :goto_16
    invoke-static {}, Lׅ/zo1;->d0()Z

    .line 616
    .line 617
    .line 618
    move-result v0

    .line 619
    if-eqz v0, :cond_23

    .line 620
    .line 621
    const v0, 0x7f08063a

    .line 622
    .line 623
    .line 624
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    goto :goto_17

    .line 629
    :cond_23
    const v0, 0x7f080554

    .line 630
    .line 631
    .line 632
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    :goto_17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 637
    .line 638
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    const-string v0, " \u2794 <b>"

    .line 645
    .line 646
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    .line 652
    const-string v6, "</b>"

    .line 653
    .line 654
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v4

    .line 661
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    const-string v4, "<br>"

    .line 665
    .line 666
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    const v4, 0x7f0805b2

    .line 670
    .line 671
    .line 672
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    move-result-object v4

    .line 676
    new-instance v7, Ljava/lang/StringBuilder;

    .line 677
    .line 678
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 682
    .line 683
    .line 684
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 685
    .line 686
    .line 687
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 688
    .line 689
    .line 690
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 698
    .line 699
    .line 700
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v0

    .line 704
    const/4 v4, 0x1

    .line 705
    const/4 v6, 0x0

    .line 706
    invoke-static {v11, v0, v4, v6, v6}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 707
    .line 708
    .line 709
    move-result-object v0

    .line 710
    invoke-virtual {v3, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 711
    .line 712
    .line 713
    if-eqz v12, :cond_24

    .line 714
    .line 715
    invoke-virtual {v3, v12}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 716
    .line 717
    .line 718
    goto :goto_18

    .line 719
    :cond_24
    const/4 v6, 0x0

    .line 720
    invoke-virtual {v3, v6}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIcon(I)V

    .line 721
    .line 722
    .line 723
    :goto_18
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateSizeChangeOnBind()V

    .line 724
    .line 725
    .line 726
    iput v2, v1, Lׅ/zo1;->F:I

    .line 727
    .line 728
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/zo1;->J:Lׅ/v0;

    .line 3
    .line 4
    iput-boolean v0, v1, Lׅ/v0;->К:Z

    .line 5
    .line 6
    iget-object v0, v1, Lׅ/v0;->x:Landroid/os/Handler;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/v0;->K:Lׅ/t0;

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
    invoke-super {p0}, Lׅ/dp1;->d()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final А(Ljava/lang/String;)Lׅ/f10;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zo1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/yo1;->valueOf(Ljava/lang/String;)Lׅ/yo1;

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
    iget-object v0, p0, Lׅ/zo1;->z:Lׅ/qo1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v0, Lׅ/yo1;->A:I

    .line 7
    .line 8
    return v0
.end method
