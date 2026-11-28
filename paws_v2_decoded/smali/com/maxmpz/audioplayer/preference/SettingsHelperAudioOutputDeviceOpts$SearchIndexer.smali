.class public final Lcom/maxmpz/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;
.super Lׅ/de;
.source "_"


# instance fields
.field public final х:Lׅ/bx;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-direct/range {p0 .. p1}, Lׅ/de;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lׅ/bx;

    .line 9
    .line 10
    const-class v3, Lׅ/yp1;

    .line 11
    .line 12
    invoke-direct {v2, v3}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    iput-object v2, v0, Lcom/maxmpz/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/bx;

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/de;->В:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "__NativePluginManager"

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.plugin.NativePluginManager"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v2, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 35
    .line 36
    new-instance v3, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    const v4, -0x7ffffffd

    .line 42
    .line 43
    .line 44
    filled-new-array {v4}, [I

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v3, v4}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->А(Ljava/util/ArrayList;[I)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v5, "audio_output_device_opts?uniqName="

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    new-instance v6, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    const/4 v10, 0x0

    .line 79
    :goto_0
    if-ge v10, v8, :cond_9

    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    check-cast v11, Lׅ/b51;

    .line 86
    .line 87
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    iget-object v12, v11, Lׅ/b51;->B:Ljava/lang/String;

    .line 91
    .line 92
    iget-boolean v13, v11, Lׅ/b51;->C:Z

    .line 93
    .line 94
    if-eqz v13, :cond_1

    .line 95
    .line 96
    :goto_1
    move-object/from16 v16, v2

    .line 97
    .line 98
    :cond_0
    move-object/from16 v18, v3

    .line 99
    .line 100
    move-object/from16 v19, v4

    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    goto/16 :goto_7

    .line 104
    .line 105
    :cond_1
    invoke-virtual {v2, v12}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    if-nez v13, :cond_2

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    iget v14, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 113
    .line 114
    invoke-static {v14}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В(I)I

    .line 115
    .line 116
    .line 117
    move-result v14

    .line 118
    const/4 v15, -0x1

    .line 119
    if-ne v14, v15, :cond_3

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_3
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 123
    .line 124
    .line 125
    iget-object v9, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v9, "&device="

    .line 131
    .line 132
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v11, v1}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v11, " / "

    .line 150
    .line 151
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 155
    .line 156
    .line 157
    move-result v11

    .line 158
    move-object/from16 v16, v2

    .line 159
    .line 160
    const/4 v15, 0x0

    .line 161
    :goto_2
    const/4 v2, 0x6

    .line 162
    if-ge v15, v2, :cond_0

    .line 163
    .line 164
    const/4 v2, 0x1

    .line 165
    shl-int v17, v2, v15

    .line 166
    .line 167
    and-int v17, v14, v17

    .line 168
    .line 169
    if-nez v17, :cond_4

    .line 170
    .line 171
    move-object/from16 v18, v3

    .line 172
    .line 173
    move-object/from16 v19, v4

    .line 174
    .line 175
    const/4 v4, 0x0

    .line 176
    goto/16 :goto_6

    .line 177
    .line 178
    :cond_4
    invoke-static {v15}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 189
    .line 190
    .line 191
    invoke-static {v1, v15}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    new-instance v2, Lׅ/yp1;

    .line 199
    .line 200
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 201
    .line 202
    .line 203
    const/4 v1, -0x1

    .line 204
    iput v1, v2, Lׅ/yp1;->А:I

    .line 205
    .line 206
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iput-object v1, v2, Lׅ/yp1;->В:Ljava/lang/String;

    .line 211
    .line 212
    iget v1, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 213
    .line 214
    move-object/from16 v18, v3

    .line 215
    .line 216
    const/4 v3, 0x0

    .line 217
    move-object/from16 v19, v4

    .line 218
    .line 219
    invoke-static {v1, v15, v3}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 220
    .line 221
    .line 222
    move-result-wide v3

    .line 223
    iput-wide v3, v2, Lׅ/yp1;->B:J

    .line 224
    .line 225
    iput v15, v2, Lׅ/yp1;->А:I

    .line 226
    .line 227
    iput-object v12, v2, Lׅ/yp1;->A:Ljava/lang/String;

    .line 228
    .line 229
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    iput-object v1, v2, Lׅ/yp1;->х:Ljava/lang/String;

    .line 234
    .line 235
    iget v1, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 236
    .line 237
    move-wide/from16 v20, v3

    .line 238
    .line 239
    sget-object v3, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    invoke-virtual {v3, v1, v15, v4}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->х(IIZ)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    and-int/lit16 v1, v1, 0x3ff0

    .line 247
    .line 248
    if-nez v1, :cond_7

    .line 249
    .line 250
    const-wide/32 v22, 0x800000

    .line 251
    .line 252
    .line 253
    and-long v22, v20, v22

    .line 254
    .line 255
    const-wide/16 v24, 0x0

    .line 256
    .line 257
    cmp-long v1, v22, v24

    .line 258
    .line 259
    if-eqz v1, :cond_5

    .line 260
    .line 261
    goto :goto_3

    .line 262
    :cond_5
    const/4 v1, 0x2

    .line 263
    if-ne v15, v1, :cond_6

    .line 264
    .line 265
    const-wide/high16 v22, 0x1000000000000000L

    .line 266
    .line 267
    and-long v20, v20, v22

    .line 268
    .line 269
    cmp-long v1, v20, v24

    .line 270
    .line 271
    if-eqz v1, :cond_6

    .line 272
    .line 273
    goto :goto_3

    .line 274
    :cond_6
    const/4 v1, 0x0

    .line 275
    goto :goto_4

    .line 276
    :cond_7
    :goto_3
    const/4 v1, 0x1

    .line 277
    :goto_4
    iput-boolean v1, v2, Lׅ/yp1;->Х:Z

    .line 278
    .line 279
    iget v1, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 280
    .line 281
    invoke-virtual {v3, v1, v15}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->A(II)I

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_8

    .line 286
    .line 287
    const/4 v1, 0x1

    .line 288
    goto :goto_5

    .line 289
    :cond_8
    const/4 v1, 0x0

    .line 290
    :goto_5
    iput-boolean v1, v2, Lׅ/yp1;->X:Z

    .line 291
    .line 292
    iget-object v1, v0, Lcom/maxmpz/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/bx;

    .line 293
    .line 294
    invoke-virtual {v1, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    :goto_6
    add-int/lit8 v15, v15, 0x1

    .line 298
    .line 299
    move-object/from16 v1, p1

    .line 300
    .line 301
    move-object/from16 v3, v18

    .line 302
    .line 303
    move-object/from16 v4, v19

    .line 304
    .line 305
    goto/16 :goto_2

    .line 306
    .line 307
    :goto_7
    add-int/lit8 v10, v10, 0x1

    .line 308
    .line 309
    move-object/from16 v1, p1

    .line 310
    .line 311
    move-object/from16 v2, v16

    .line 312
    .line 313
    move-object/from16 v3, v18

    .line 314
    .line 315
    move-object/from16 v4, v19

    .line 316
    .line 317
    goto/16 :goto_0

    .line 318
    .line 319
    :cond_9
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/bx;

    .line 2
    .line 3
    iget p2, p1, Lׅ/bx;->A:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v8, 0x0

    .line 7
    :goto_0
    if-ge v8, p2, :cond_20

    .line 8
    .line 9
    iget-object v0, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, [Lׅ/yp1;

    .line 12
    .line 13
    aget-object v0, v0, v8

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const-wide/32 v4, 0x40000

    .line 20
    .line 21
    .line 22
    const-wide/16 v6, 0x0

    .line 23
    .line 24
    sparse-switch v1, :sswitch_data_0

    .line 25
    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :sswitch_0
    const-string v1, "no_duck"

    .line 30
    .line 31
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_0
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 40
    .line 41
    const-wide/16 v4, 0x2000

    .line 42
    .line 43
    and-long/2addr v1, v4

    .line 44
    cmp-long v4, v1, v6

    .line 45
    .line 46
    if-nez v4, :cond_1c

    .line 47
    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :sswitch_1
    const-string v1, "prefer_base_rate"

    .line 51
    .line 52
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_1

    .line 57
    .line 58
    goto/16 :goto_1

    .line 59
    .line 60
    :cond_1
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 61
    .line 62
    const-wide/32 v4, 0x20000000

    .line 63
    .line 64
    .line 65
    and-long/2addr v1, v4

    .line 66
    cmp-long v4, v1, v6

    .line 67
    .line 68
    if-nez v4, :cond_1c

    .line 69
    .line 70
    goto/16 :goto_3

    .line 71
    .line 72
    :sswitch_2
    const-string v1, "allowed_srs"

    .line 73
    .line 74
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    goto/16 :goto_1

    .line 81
    .line 82
    :cond_2
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 83
    .line 84
    const-wide/32 v4, 0x800000

    .line 85
    .line 86
    .line 87
    and-long/2addr v1, v4

    .line 88
    cmp-long v4, v1, v6

    .line 89
    .line 90
    if-nez v4, :cond_1c

    .line 91
    .line 92
    goto/16 :goto_3

    .line 93
    .line 94
    :sswitch_3
    const-string v1, "allow_dsd_dop"

    .line 95
    .line 96
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_3

    .line 101
    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_3
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 105
    .line 106
    const-wide/32 v4, 0x10000

    .line 107
    .line 108
    .line 109
    and-long/2addr v1, v4

    .line 110
    cmp-long v4, v1, v6

    .line 111
    .line 112
    if-nez v4, :cond_1c

    .line 113
    .line 114
    goto/16 :goto_3

    .line 115
    .line 116
    :sswitch_4
    const-string v1, "play_silence_in_background"

    .line 117
    .line 118
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_4

    .line 123
    .line 124
    goto/16 :goto_1

    .line 125
    .line 126
    :cond_4
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 127
    .line 128
    const-wide/high16 v4, 0x200000000000000L

    .line 129
    .line 130
    and-long/2addr v1, v4

    .line 131
    cmp-long v4, v1, v6

    .line 132
    .line 133
    if-nez v4, :cond_1c

    .line 134
    .line 135
    goto/16 :goto_3

    .line 136
    .line 137
    :sswitch_5
    const-string v1, "dsd_remaster"

    .line 138
    .line 139
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_11

    .line 144
    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :sswitch_6
    const-string v1, "cc_force_aa"

    .line 148
    .line 149
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_14

    .line 154
    .line 155
    goto/16 :goto_1

    .line 156
    .line 157
    :sswitch_7
    const-string v1, "dsd_remaster_allow_48k"

    .line 158
    .line 159
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_5

    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :cond_5
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 168
    .line 169
    const-wide v4, 0x80000000L

    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    and-long/2addr v1, v4

    .line 175
    cmp-long v4, v1, v6

    .line 176
    .line 177
    if-nez v4, :cond_1c

    .line 178
    .line 179
    goto/16 :goto_3

    .line 180
    .line 181
    :sswitch_8
    const-string v1, "pcm_dsd_extra_warmup"

    .line 182
    .line 183
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-nez v1, :cond_6

    .line 188
    .line 189
    goto/16 :goto_1

    .line 190
    .line 191
    :cond_6
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 192
    .line 193
    const-wide/32 v4, 0x40000000

    .line 194
    .line 195
    .line 196
    and-long/2addr v1, v4

    .line 197
    cmp-long v4, v1, v6

    .line 198
    .line 199
    if-nez v4, :cond_1c

    .line 200
    .line 201
    goto/16 :goto_3

    .line 202
    .line 203
    :sswitch_9
    const-string v1, "sample_rate"

    .line 204
    .line 205
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-nez v1, :cond_7

    .line 210
    .line 211
    goto/16 :goto_1

    .line 212
    .line 213
    :cond_7
    iget-boolean v1, v0, Lׅ/yp1;->Х:Z

    .line 214
    .line 215
    if-nez v1, :cond_1c

    .line 216
    .line 217
    goto/16 :goto_3

    .line 218
    .line 219
    :sswitch_a
    const-string v1, "sample_fmt"

    .line 220
    .line 221
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-nez v1, :cond_8

    .line 226
    .line 227
    goto/16 :goto_1

    .line 228
    .line 229
    :cond_8
    iget-boolean v1, v0, Lׅ/yp1;->X:Z

    .line 230
    .line 231
    if-nez v1, :cond_1c

    .line 232
    .line 233
    goto/16 :goto_3

    .line 234
    .line 235
    :sswitch_b
    const-string v1, "no_af"

    .line 236
    .line 237
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-nez v1, :cond_9

    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :cond_9
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 246
    .line 247
    const-wide/32 v4, 0x100000

    .line 248
    .line 249
    .line 250
    and-long/2addr v1, v4

    .line 251
    cmp-long v4, v1, v6

    .line 252
    .line 253
    if-nez v4, :cond_1c

    .line 254
    .line 255
    goto/16 :goto_3

    .line 256
    .line 257
    :sswitch_c
    const-string v1, "float"

    .line 258
    .line 259
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-nez v1, :cond_a

    .line 264
    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_a
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 268
    .line 269
    const-wide/16 v4, 0x80

    .line 270
    .line 271
    and-long/2addr v1, v4

    .line 272
    cmp-long v4, v1, v6

    .line 273
    .line 274
    if-nez v4, :cond_1c

    .line 275
    .line 276
    goto/16 :goto_3

    .line 277
    .line 278
    :sswitch_d
    const-string v1, "force_usb_full_speed"

    .line 279
    .line 280
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-nez v1, :cond_b

    .line 285
    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :cond_b
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 289
    .line 290
    const-wide/32 v4, 0x80000

    .line 291
    .line 292
    .line 293
    and-long/2addr v1, v4

    .line 294
    cmp-long v4, v1, v6

    .line 295
    .line 296
    if-nez v4, :cond_1c

    .line 297
    .line 298
    goto/16 :goto_3

    .line 299
    .line 300
    :sswitch_e
    const-string v1, "target_alt_sr_quirk"

    .line 301
    .line 302
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-nez v1, :cond_c

    .line 307
    .line 308
    goto/16 :goto_1

    .line 309
    .line 310
    :cond_c
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 311
    .line 312
    const-wide/32 v4, 0x10000000

    .line 313
    .line 314
    .line 315
    and-long/2addr v1, v4

    .line 316
    cmp-long v4, v1, v6

    .line 317
    .line 318
    if-nez v4, :cond_1c

    .line 319
    .line 320
    goto/16 :goto_3

    .line 321
    .line 322
    :sswitch_f
    const-string v1, "shizuku_absvol"

    .line 323
    .line 324
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    if-nez v1, :cond_d

    .line 329
    .line 330
    goto/16 :goto_1

    .line 331
    .line 332
    :cond_d
    iget v1, v0, Lׅ/yp1;->А:I

    .line 333
    .line 334
    iget-wide v4, v0, Lׅ/yp1;->B:J

    .line 335
    .line 336
    invoke-static {}, Lׅ/mr;->m()Z

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_1f

    .line 341
    .line 342
    const/4 v2, 0x2

    .line 343
    if-ne v1, v2, :cond_1f

    .line 344
    .line 345
    const-wide/16 v1, 0x10

    .line 346
    .line 347
    and-long/2addr v1, v4

    .line 348
    cmp-long v4, v1, v6

    .line 349
    .line 350
    if-eqz v4, :cond_1f

    .line 351
    .line 352
    goto/16 :goto_1

    .line 353
    .line 354
    :sswitch_10
    const-string v1, "dsd_remaster_gain_mb"

    .line 355
    .line 356
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-nez v1, :cond_11

    .line 361
    .line 362
    goto/16 :goto_1

    .line 363
    .line 364
    :sswitch_11
    const-string v1, "restore_hw_volume"

    .line 365
    .line 366
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-nez v1, :cond_e

    .line 371
    .line 372
    goto/16 :goto_1

    .line 373
    .line 374
    :cond_e
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 375
    .line 376
    const-wide v4, 0x200000000L

    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    and-long/2addr v1, v4

    .line 382
    cmp-long v4, v1, v6

    .line 383
    .line 384
    if-nez v4, :cond_1c

    .line 385
    .line 386
    goto/16 :goto_3

    .line 387
    .line 388
    :sswitch_12
    const-string v1, "perfect_bit_perfect"

    .line 389
    .line 390
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    if-nez v1, :cond_f

    .line 395
    .line 396
    goto/16 :goto_1

    .line 397
    .line 398
    :cond_f
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 399
    .line 400
    const-wide/32 v4, 0x8000000

    .line 401
    .line 402
    .line 403
    and-long/2addr v1, v4

    .line 404
    cmp-long v4, v1, v6

    .line 405
    .line 406
    if-nez v4, :cond_1c

    .line 407
    .line 408
    goto/16 :goto_3

    .line 409
    .line 410
    :sswitch_13
    const-string v1, "warmup"

    .line 411
    .line 412
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-nez v1, :cond_10

    .line 417
    .line 418
    goto/16 :goto_1

    .line 419
    .line 420
    :cond_10
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 421
    .line 422
    const-wide/16 v4, 0x2

    .line 423
    .line 424
    and-long/2addr v1, v4

    .line 425
    cmp-long v4, v1, v6

    .line 426
    .line 427
    if-nez v4, :cond_1c

    .line 428
    .line 429
    goto/16 :goto_3

    .line 430
    .line 431
    :sswitch_14
    const-string v1, "dsd_remaster_sample_rate"

    .line 432
    .line 433
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    if-nez v1, :cond_11

    .line 438
    .line 439
    goto/16 :goto_1

    .line 440
    .line 441
    :cond_11
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 442
    .line 443
    const-wide/32 v4, 0x4000000

    .line 444
    .line 445
    .line 446
    and-long/2addr v1, v4

    .line 447
    cmp-long v4, v1, v6

    .line 448
    .line 449
    if-nez v4, :cond_1c

    .line 450
    .line 451
    goto/16 :goto_3

    .line 452
    .line 453
    :sswitch_15
    const-string v1, "volume_type"

    .line 454
    .line 455
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    if-nez v1, :cond_12

    .line 460
    .line 461
    goto/16 :goto_1

    .line 462
    .line 463
    :cond_12
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 464
    .line 465
    and-long/2addr v1, v4

    .line 466
    cmp-long v4, v1, v6

    .line 467
    .line 468
    if-nez v4, :cond_1c

    .line 469
    .line 470
    goto/16 :goto_3

    .line 471
    .line 472
    :sswitch_16
    const-string v1, "prefer_dsd_raw"

    .line 473
    .line 474
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-nez v1, :cond_13

    .line 479
    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :cond_13
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 483
    .line 484
    const-wide/32 v4, 0x20000

    .line 485
    .line 486
    .line 487
    and-long/2addr v1, v4

    .line 488
    cmp-long v4, v1, v6

    .line 489
    .line 490
    if-nez v4, :cond_1c

    .line 491
    .line 492
    goto/16 :goto_3

    .line 493
    .line 494
    :sswitch_17
    const-string v1, "cc_show_meta"

    .line 495
    .line 496
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    if-nez v1, :cond_14

    .line 501
    .line 502
    goto/16 :goto_1

    .line 503
    .line 504
    :cond_14
    const-string v1, "com.maxmpz.audioplayer/output.cc"

    .line 505
    .line 506
    iget-object v2, v0, Lׅ/yp1;->A:Ljava/lang/String;

    .line 507
    .line 508
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v1

    .line 512
    if-nez v1, :cond_1c

    .line 513
    .line 514
    goto/16 :goto_3

    .line 515
    .line 516
    :sswitch_18
    const-string v1, "no_equ"

    .line 517
    .line 518
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v1

    .line 522
    if-nez v1, :cond_15

    .line 523
    .line 524
    goto/16 :goto_1

    .line 525
    .line 526
    :cond_15
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 527
    .line 528
    const-wide/16 v4, 0x40

    .line 529
    .line 530
    and-long/2addr v1, v4

    .line 531
    cmp-long v4, v1, v6

    .line 532
    .line 533
    if-nez v4, :cond_1c

    .line 534
    .line 535
    goto/16 :goto_3

    .line 536
    .line 537
    :sswitch_19
    const-string v1, "pipeline64"

    .line 538
    .line 539
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v1

    .line 543
    if-nez v1, :cond_16

    .line 544
    .line 545
    goto/16 :goto_1

    .line 546
    .line 547
    :cond_16
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 548
    .line 549
    const-wide/32 v4, 0x2000000

    .line 550
    .line 551
    .line 552
    and-long/2addr v1, v4

    .line 553
    cmp-long v4, v1, v6

    .line 554
    .line 555
    if-nez v4, :cond_1c

    .line 556
    .line 557
    goto/16 :goto_3

    .line 558
    .line 559
    :sswitch_1a
    const-string v1, "reconfig_delay_ms"

    .line 560
    .line 561
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    if-nez v1, :cond_17

    .line 566
    .line 567
    goto :goto_1

    .line 568
    :cond_17
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 569
    .line 570
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 571
    .line 572
    and-long/2addr v1, v4

    .line 573
    cmp-long v4, v1, v6

    .line 574
    .line 575
    if-nez v4, :cond_1c

    .line 576
    .line 577
    goto/16 :goto_3

    .line 578
    .line 579
    :sswitch_1b
    const-string v1, "set_codec_sr"

    .line 580
    .line 581
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v1

    .line 585
    if-nez v1, :cond_18

    .line 586
    .line 587
    goto :goto_1

    .line 588
    :cond_18
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 589
    .line 590
    const-wide/32 v4, 0x1000000

    .line 591
    .line 592
    .line 593
    and-long/2addr v1, v4

    .line 594
    cmp-long v4, v1, v6

    .line 595
    .line 596
    if-nez v4, :cond_1c

    .line 597
    .line 598
    goto :goto_3

    .line 599
    :sswitch_1c
    const-string v1, "sync_hw_volume"

    .line 600
    .line 601
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    move-result v1

    .line 605
    if-nez v1, :cond_19

    .line 606
    .line 607
    goto :goto_1

    .line 608
    :cond_19
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 609
    .line 610
    and-long/2addr v1, v4

    .line 611
    cmp-long v4, v1, v6

    .line 612
    .line 613
    if-nez v4, :cond_1c

    .line 614
    .line 615
    goto :goto_3

    .line 616
    :sswitch_1d
    const-string v1, "no_headroom"

    .line 617
    .line 618
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    if-nez v1, :cond_1a

    .line 623
    .line 624
    goto :goto_1

    .line 625
    :cond_1a
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 626
    .line 627
    const-wide/16 v4, 0x20

    .line 628
    .line 629
    and-long/2addr v1, v4

    .line 630
    cmp-long v4, v1, v6

    .line 631
    .line 632
    if-nez v4, :cond_1c

    .line 633
    .line 634
    goto :goto_3

    .line 635
    :sswitch_1e
    const-string v1, "pause_usb_release"

    .line 636
    .line 637
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 638
    .line 639
    .line 640
    move-result v1

    .line 641
    if-nez v1, :cond_1b

    .line 642
    .line 643
    goto :goto_1

    .line 644
    :cond_1b
    iget-wide v1, v0, Lׅ/yp1;->B:J

    .line 645
    .line 646
    const-wide v4, 0x100000000L

    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    and-long/2addr v1, v4

    .line 652
    cmp-long v4, v1, v6

    .line 653
    .line 654
    if-nez v4, :cond_1c

    .line 655
    .line 656
    goto :goto_3

    .line 657
    :cond_1c
    :goto_1
    iget-object v1, v0, Lׅ/yp1;->В:Ljava/lang/String;

    .line 658
    .line 659
    const-string v2, ""

    .line 660
    .line 661
    if-nez v1, :cond_1d

    .line 662
    .line 663
    move-object v1, v2

    .line 664
    :cond_1d
    iget-object v0, v0, Lׅ/yp1;->х:Ljava/lang/String;

    .line 665
    .line 666
    if-nez v0, :cond_1e

    .line 667
    .line 668
    goto :goto_2

    .line 669
    :cond_1e
    move-object v2, v0

    .line 670
    :goto_2
    const/4 v7, 0x0

    .line 671
    move-object v0, p0

    .line 672
    move-object v3, p3

    .line 673
    move-object v4, p4

    .line 674
    move-object v5, p5

    .line 675
    move v6, p6

    .line 676
    invoke-virtual/range {v0 .. v7}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 677
    .line 678
    .line 679
    :cond_1f
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 680
    .line 681
    goto/16 :goto_0

    .line 682
    .line 683
    :cond_20
    return-void

    .line 684
    nop

    :sswitch_data_0
    .sparse-switch
        -0x679bec7d -> :sswitch_1e
        -0x56f19487 -> :sswitch_1d
        -0x4cd5585a -> :sswitch_1c
        -0x4a01599b -> :sswitch_1b
        -0x4850bc54 -> :sswitch_1a
        -0x402d6f20 -> :sswitch_19
        -0x3e020235 -> :sswitch_18
        -0x3c10a718 -> :sswitch_17
        -0x348c2c91 -> :sswitch_16
        -0x34233ec1 -> :sswitch_15
        -0x327dc04b -> :sswitch_14
        -0x2f62ec20 -> :sswitch_13
        -0x2cbb0657 -> :sswitch_12
        -0x2bc3b427 -> :sswitch_11
        -0x230a984b -> :sswitch_10
        -0x22a40a79 -> :sswitch_f
        -0x4cf985e -> :sswitch_e
        0x642406 -> :sswitch_d
        0x5d0225c -> :sswitch_c
        0x641ff63 -> :sswitch_b
        0x88d4c78 -> :sswitch_a
        0x9218a55 -> :sswitch_9
        0x130f9dfe -> :sswitch_8
        0x13ff5dd1 -> :sswitch_7
        0x2df38af3 -> :sswitch_6
        0x36decd9f -> :sswitch_5
        0x4572aa9f -> :sswitch_4
        0x472448c5 -> :sswitch_3
        0x5a31dadd -> :sswitch_2
        0x6a24f21f -> :sswitch_1
        0x7dc15477 -> :sswitch_0
    .end sparse-switch
.end method
