.class public final Lׅ/ks1;
.super Lׅ/yq1;
.source "_"


# virtual methods
.method public final w()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "SettingsHelperUiIcon"

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 6
    .line 7
    const-string v3, "icon_list"

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    move-object v3, v0

    .line 14
    check-cast v3, Landroid/preference/PreferenceGroup;

    .line 15
    .line 16
    iget-object v4, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    :try_start_0
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/16 v6, 0x281

    .line 27
    .line 28
    invoke-virtual {v5, v0, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->activities:[Landroid/content/pm/ActivityInfo;

    .line 33
    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    goto/16 :goto_b

    .line 37
    .line 38
    :cond_0
    const-class v6, Lcom/maxmpz/app/base/BaseApplication;

    .line 39
    .line 40
    invoke-static {v4, v6}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Lcom/maxmpz/app/base/BaseApplication;

    .line 45
    .line 46
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const-class v6, Lcom/maxmpz/audioplayer/MainActivity;

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    new-instance v7, Lׅ/bx;

    .line 56
    .line 57
    const-class v8, Landroid/content/ComponentName;

    .line 58
    .line 59
    invoke-direct {v7, v8}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 60
    .line 61
    .line 62
    new-instance v8, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v10, 0x0

    .line 69
    :goto_0
    array-length v11, v0

    .line 70
    const-string v12, "_icon_name"

    .line 71
    .line 72
    if-ge v10, v11, :cond_2

    .line 73
    .line 74
    aget-object v11, v0, v10

    .line 75
    .line 76
    if-eqz v11, :cond_1

    .line 77
    .line 78
    iget-object v13, v11, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 79
    .line 80
    if-eqz v13, :cond_1

    .line 81
    .line 82
    iget-object v13, v11, Landroid/content/pm/ActivityInfo;->targetActivity:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v13

    .line 88
    if-eqz v13, :cond_1

    .line 89
    .line 90
    iget-object v13, v11, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-virtual {v13, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    if-eqz v12, :cond_1

    .line 97
    .line 98
    iget-object v13, v11, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 99
    .line 100
    const-string v14, "_icon_name_resolved"

    .line 101
    .line 102
    invoke-virtual {v4, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    invoke-virtual {v13, v14, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    :cond_1
    add-int/lit8 v10, v10, 0x1

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    new-instance v0, Lׅ/a50;

    .line 116
    .line 117
    const/4 v10, 0x1

    .line 118
    invoke-direct {v0, v10}, Lׅ/a50;-><init>(I)V

    .line 119
    .line 120
    .line 121
    invoke-static {v8, v0}, Lj$/util/List$-EL;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 125
    .line 126
    .line 127
    move-result v10

    .line 128
    const/4 v0, 0x0

    .line 129
    move-object v11, v0

    .line 130
    const/4 v0, 0x0

    .line 131
    :goto_1
    if-ge v0, v10, :cond_9

    .line 132
    .line 133
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    add-int/lit8 v14, v0, 0x1

    .line 138
    .line 139
    check-cast v13, Landroid/content/pm/ActivityInfo;

    .line 140
    .line 141
    iget-object v0, v13, Landroid/content/pm/ActivityInfo;->targetActivity:Ljava/lang/String;

    .line 142
    .line 143
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_8

    .line 148
    .line 149
    iget v0, v13, Landroid/content/pm/ActivityInfo;->icon:I

    .line 150
    .line 151
    if-eqz v0, :cond_8

    .line 152
    .line 153
    :try_start_1
    new-instance v15, Lcom/maxmpz/audioplayer/preference/RadioPreference;

    .line 154
    .line 155
    invoke-direct {v15, v4}, Lcom/maxmpz/audioplayer/preference/RadioPreference;-><init>(Landroid/content/Context;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v15, v9}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 159
    .line 160
    .line 161
    new-instance v9, Landroid/content/ComponentName;

    .line 162
    .line 163
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 167
    move-object/from16 v16, v4

    .line 168
    .line 169
    :try_start_2
    iget-object v4, v13, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 170
    .line 171
    invoke-direct {v9, v0, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 172
    .line 173
    .line 174
    :try_start_3
    invoke-virtual {v5, v9}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 175
    .line 176
    .line 177
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 178
    const/4 v4, 0x2

    .line 179
    if-eq v0, v4, :cond_3

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_3
    const/4 v0, 0x0

    .line 183
    goto :goto_3

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    :try_start_4
    iget-object v4, v13, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 186
    .line 187
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 188
    .line 189
    .line 190
    :goto_2
    const/4 v0, 0x1

    .line 191
    :goto_3
    if-eqz v0, :cond_4

    .line 192
    .line 193
    :try_start_5
    invoke-virtual {v7, v9}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :catchall_1
    nop

    .line 198
    :goto_4
    const/4 v4, 0x0

    .line 199
    goto :goto_a

    .line 200
    :cond_4
    :goto_5
    if-eqz v0, :cond_5

    .line 201
    .line 202
    if-nez v11, :cond_5

    .line 203
    .line 204
    iget-object v11, v13, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 205
    .line 206
    const/4 v4, 0x1

    .line 207
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 208
    .line 209
    .line 210
    const/4 v4, 0x0

    .line 211
    goto :goto_6

    .line 212
    :cond_5
    const/4 v4, 0x0

    .line 213
    :try_start_6
    invoke-virtual {v15, v4}, Lcom/maxmpz/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 214
    .line 215
    .line 216
    :goto_6
    iget v0, v13, Landroid/content/pm/ActivityInfo;->icon:I

    .line 217
    .line 218
    invoke-virtual {v15, v0}, Landroid/preference/Preference;->setIcon(I)V

    .line 219
    .line 220
    .line 221
    iget-object v0, v13, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 222
    .line 223
    invoke-virtual {v0, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_6

    .line 228
    .line 229
    invoke-virtual {v15, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 230
    .line 231
    .line 232
    goto :goto_8

    .line 233
    :catchall_2
    :goto_7
    nop

    .line 234
    goto :goto_a

    .line 235
    :cond_6
    :goto_8
    iget-object v0, v13, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 236
    .line 237
    const-string v9, "_icon_summary"

    .line 238
    .line 239
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_7

    .line 244
    .line 245
    invoke-virtual {v15, v0}, Landroid/preference/Preference;->setSummary(I)V

    .line 246
    .line 247
    .line 248
    :cond_7
    invoke-virtual {v15, v3}, Lcom/maxmpz/audioplayer/preference/RadioPreference;->setGroupForUnsettingOtherRadios(Landroid/preference/PreferenceGroup;)V

    .line 249
    .line 250
    .line 251
    iget-object v0, v13, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v15, v0}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v3, v15}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 257
    .line 258
    .line 259
    new-instance v0, Lׅ/op1;

    .line 260
    .line 261
    const/4 v9, 0x1

    .line 262
    invoke-direct {v0, v1, v5, v7, v9}, Lׅ/op1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v15, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 266
    .line 267
    .line 268
    goto :goto_a

    .line 269
    :catchall_3
    :goto_9
    const/4 v4, 0x0

    .line 270
    goto :goto_7

    .line 271
    :catchall_4
    move-object/from16 v16, v4

    .line 272
    .line 273
    goto :goto_9

    .line 274
    :cond_8
    move-object/from16 v16, v4

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :goto_a
    move v0, v14

    .line 278
    move-object/from16 v4, v16

    .line 279
    .line 280
    const/4 v9, 0x0

    .line 281
    goto/16 :goto_1

    .line 282
    .line 283
    :cond_9
    :goto_b
    return-void

    .line 284
    :catch_0
    move-exception v0

    .line 285
    const-string v3, ""

    .line 286
    .line 287
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 288
    .line 289
    .line 290
    return-void
.end method
