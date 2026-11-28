.class public Lcom/maxmpz/audioplayer/preference/SettingsHelperUiTheme$SearchIndexer;
.super Lׅ/de;
.source "_"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/de;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final X(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 19

    .line 1
    move-object/from16 v1, p3

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v8, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v9

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-ge v0, v9, :cond_9

    .line 13
    .line 14
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    add-int/lit8 v10, v0, 0x1

    .line 19
    .line 20
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 21
    .line 22
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 23
    .line 24
    move-object/from16 v11, p0

    .line 25
    .line 26
    iget-object v3, v11, Lׅ/de;->В:Landroid/content/Context;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    :goto_1
    move v0, v10

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v15

    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v3, "_page"

    .line 49
    .line 50
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    move-object v3, v2

    .line 54
    check-cast v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 55
    .line 56
    iget v4, v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    move-object/from16 v13, p2

    .line 71
    .line 72
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v4, " / "

    .line 76
    .line 77
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v4, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v4, "theme_page_path"

    .line 90
    .line 91
    invoke-virtual {v1, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_1

    .line 96
    .line 97
    new-instance v4, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v5, "&theme_page_path="

    .line 106
    .line 107
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget v3, v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 111
    .line 112
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    :goto_2
    move-object v12, v3

    .line 120
    goto :goto_3

    .line 121
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v5, "/"

    .line 130
    .line 131
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    iget v3, v3, Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;->K:I

    .line 135
    .line 136
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    goto :goto_2

    .line 144
    :goto_3
    const/16 v16, 0x0

    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    move/from16 v18, p5

    .line 149
    .line 150
    invoke-virtual/range {v11 .. v18}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 151
    .line 152
    .line 153
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 154
    .line 155
    move-object/from16 v11, p0

    .line 156
    .line 157
    move/from16 v15, p4

    .line 158
    .line 159
    move/from16 v16, p5

    .line 160
    .line 161
    move-object v13, v0

    .line 162
    move-object v14, v12

    .line 163
    move-object v12, v2

    .line 164
    invoke-virtual/range {v11 .. v16}, Lcom/maxmpz/audioplayer/preference/SettingsHelperUiTheme$SearchIndexer;->X(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Ljava/lang/String;Ljava/lang/String;II)V

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_2
    instance-of v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 169
    .line 170
    if-eqz v0, :cond_3

    .line 171
    .line 172
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 173
    .line 174
    move-object/from16 v0, p0

    .line 175
    .line 176
    move/from16 v4, p4

    .line 177
    .line 178
    move/from16 v5, p5

    .line 179
    .line 180
    move-object v3, v1

    .line 181
    move-object v1, v2

    .line 182
    move-object/from16 v2, p2

    .line 183
    .line 184
    invoke-virtual/range {v0 .. v5}, Lcom/maxmpz/audioplayer/preference/SettingsHelperUiTheme$SearchIndexer;->X(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Ljava/lang/String;Ljava/lang/String;II)V

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_3
    if-eqz v2, :cond_4

    .line 189
    .line 190
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 191
    .line 192
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_4

    .line 197
    .line 198
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-eqz v1, :cond_5

    .line 207
    .line 208
    :cond_4
    :goto_4
    move-object/from16 v1, p3

    .line 209
    .line 210
    goto/16 :goto_1

    .line 211
    .line 212
    :cond_5
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 217
    .line 218
    invoke-static {v0}, Lׅ/de;->B(Ljava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    const-string v1, ""

    .line 223
    .line 224
    if-nez v0, :cond_6

    .line 225
    .line 226
    const/4 v0, 0x0

    .line 227
    :goto_5
    move-object v5, v0

    .line 228
    goto :goto_7

    .line 229
    :cond_6
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    if-eqz v0, :cond_7

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_7
    move-object v0, v1

    .line 237
    :goto_6
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    goto :goto_5

    .line 242
    :goto_7
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 243
    .line 244
    if-eqz v0, :cond_8

    .line 245
    .line 246
    move-object v3, v0

    .line 247
    goto :goto_8

    .line 248
    :cond_8
    move-object v3, v1

    .line 249
    :goto_8
    const/4 v6, 0x0

    .line 250
    move-object/from16 v0, p0

    .line 251
    .line 252
    move-object/from16 v2, p2

    .line 253
    .line 254
    move-object/from16 v1, p3

    .line 255
    .line 256
    move/from16 v7, p4

    .line 257
    .line 258
    invoke-virtual/range {v0 .. v7}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_9
    return-void
.end method

.method public indexXml(Landroid/content/res/XmlResourceParser;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;)V
    .locals 15

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lׅ/ka1;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/de;->В:Landroid/content/Context;

    .line 11
    .line 12
    const/4 v3, 0x6

    .line 13
    invoke-direct {v1, v2, v3}, Lׅ/ka1;-><init>(Landroid/content/Context;I)V

    .line 14
    .line 15
    .line 16
    iget-boolean v2, p0, Lׅ/de;->A:Z

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1, v3, v0}, Lׅ/ka1;->О(ILjava/util/ArrayList;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {v1, v3, v0}, Lׅ/ka1;->p(ILjava/util/ArrayList;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    :cond_1
    :goto_0
    if-ge v2, v1, :cond_7

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    move-object v6, v4

    .line 41
    check-cast v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 42
    .line 43
    iget-object v4, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    move-object/from16 v11, p5

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {v6}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->X()Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    iget-boolean v5, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 59
    .line 60
    if-eqz v5, :cond_3

    .line 61
    .line 62
    new-instance v5, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v7, "ui_theme?theme_id="

    .line 65
    .line 66
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget v7, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 70
    .line 71
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    :goto_1
    move-object v8, v5

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    if-eqz v4, :cond_4

    .line 81
    .line 82
    const-string v5, "ui_theme"

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    new-instance v5, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    const-string v7, "ui_theme_opts?theme_pak="

    .line 88
    .line 89
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v7, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v7, "&theme_id="

    .line 98
    .line 99
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget v7, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 103
    .line 104
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    goto :goto_1

    .line 112
    :goto_2
    iget-boolean v5, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 113
    .line 114
    if-eqz v5, :cond_5

    .line 115
    .line 116
    const/4 v14, 0x0

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    const/16 v7, 0xa

    .line 119
    .line 120
    const/16 v14, 0xa

    .line 121
    .line 122
    :goto_3
    if-eqz v5, :cond_6

    .line 123
    .line 124
    const/4 v5, 0x1

    .line 125
    goto :goto_4

    .line 126
    :cond_6
    const/16 v5, 0xb

    .line 127
    .line 128
    :goto_4
    iget-object v11, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 129
    .line 130
    iget-object v12, v6, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->c:Ljava/lang/String;

    .line 131
    .line 132
    const/4 v13, 0x0

    .line 133
    const-string v10, ""

    .line 134
    .line 135
    move-object v7, p0

    .line 136
    move-object/from16 v9, p5

    .line 137
    .line 138
    invoke-virtual/range {v7 .. v14}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 139
    .line 140
    .line 141
    new-instance v7, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    move-object/from16 v11, p5

    .line 147
    .line 148
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v9, " / "

    .line 152
    .line 153
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    iget-object v9, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    if-nez v4, :cond_1

    .line 166
    .line 167
    move v10, v5

    .line 168
    move v9, v14

    .line 169
    move-object v5, p0

    .line 170
    invoke-virtual/range {v5 .. v10}, Lcom/maxmpz/audioplayer/preference/SettingsHelperUiTheme$SearchIndexer;->X(Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;Ljava/lang/String;Ljava/lang/String;II)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_7
    return-void
.end method
