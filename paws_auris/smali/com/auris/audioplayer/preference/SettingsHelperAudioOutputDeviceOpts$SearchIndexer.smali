.class public final Lcom/auris/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;
.super Lׅ/de;
.source "_"


# instance fields
.field public final х:Lׅ/oy;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 20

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
    new-instance v2, Lׅ/oy;

    .line 9
    .line 10
    const-class v3, Lׅ/mr1;

    .line 11
    .line 12
    invoke-direct {v2, v3}, Lׅ/oy;-><init>(Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    iput-object v2, v0, Lcom/auris/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/oy;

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
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.plugin.NativePluginManager"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v2, Lcom/auris/audioplayer/plugin/NativePluginManager;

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
    invoke-virtual {v2, v3, v4}, Lcom/auris/audioplayer/plugin/NativePluginManager;->А(Ljava/util/ArrayList;[I)V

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
    if-ge v10, v8, :cond_7

    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    check-cast v11, Lׅ/e61;

    .line 86
    .line 87
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    iget-object v12, v11, Lׅ/e61;->B:Ljava/lang/String;

    .line 91
    .line 92
    iget-boolean v13, v11, Lׅ/e61;->C:Z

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
    goto/16 :goto_6

    .line 103
    .line 104
    :cond_1
    invoke-virtual {v2, v12}, Lcom/auris/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    if-nez v13, :cond_2

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    iget v14, v13, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 112
    .line 113
    invoke-static {v14}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->В(I)I

    .line 114
    .line 115
    .line 116
    move-result v14

    .line 117
    const/4 v15, -0x1

    .line 118
    if-ne v14, v15, :cond_3

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 122
    .line 123
    .line 124
    iget-object v15, v13, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v15, "&device="

    .line 130
    .line 131
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 135
    .line 136
    .line 137
    move-result v15

    .line 138
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v11, v1}, Lׅ/e61;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v11, " / "

    .line 149
    .line 150
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    move-object/from16 v16, v2

    .line 158
    .line 159
    const/4 v9, 0x0

    .line 160
    :goto_2
    const/4 v2, 0x6

    .line 161
    if-ge v9, v2, :cond_0

    .line 162
    .line 163
    const/4 v2, 0x1

    .line 164
    shl-int v17, v2, v9

    .line 165
    .line 166
    and-int v17, v14, v17

    .line 167
    .line 168
    if-nez v17, :cond_4

    .line 169
    .line 170
    move-object/from16 v18, v3

    .line 171
    .line 172
    move-object/from16 v19, v4

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_4
    invoke-static {v9}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 186
    .line 187
    .line 188
    invoke-static {v1, v9}, Lׅ/i21;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    new-instance v2, Lׅ/mr1;

    .line 196
    .line 197
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iput-object v1, v2, Lׅ/mr1;->В:Ljava/lang/String;

    .line 205
    .line 206
    iget v1, v13, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 207
    .line 208
    move-object/from16 v18, v3

    .line 209
    .line 210
    const/4 v3, 0x0

    .line 211
    move-object/from16 v19, v4

    .line 212
    .line 213
    invoke-static {v1, v9, v3}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 214
    .line 215
    .line 216
    move-result-wide v3

    .line 217
    iput-wide v3, v2, Lׅ/mr1;->B:J

    .line 218
    .line 219
    iput-object v12, v2, Lׅ/mr1;->А:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    iput-object v1, v2, Lׅ/mr1;->A:Ljava/lang/String;

    .line 226
    .line 227
    iget v1, v13, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 228
    .line 229
    sget-object v3, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->В:Lcom/auris/audioplayer/plugin/OutputInternalHelper;

    .line 230
    .line 231
    const/4 v4, 0x0

    .line 232
    invoke-virtual {v3, v1, v9, v4}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->х(IIZ)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    const/4 v4, 0x1

    .line 241
    if-le v1, v4, :cond_5

    .line 242
    .line 243
    const/4 v1, 0x1

    .line 244
    goto :goto_3

    .line 245
    :cond_5
    const/4 v1, 0x0

    .line 246
    :goto_3
    iput-boolean v1, v2, Lׅ/mr1;->х:Z

    .line 247
    .line 248
    iget v1, v13, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 249
    .line 250
    invoke-virtual {v3, v1, v9}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->A(II)I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-le v1, v4, :cond_6

    .line 259
    .line 260
    goto :goto_4

    .line 261
    :cond_6
    const/4 v4, 0x0

    .line 262
    :goto_4
    iput-boolean v4, v2, Lׅ/mr1;->Х:Z

    .line 263
    .line 264
    iget-object v1, v0, Lcom/auris/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/oy;

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 270
    .line 271
    move-object/from16 v1, p1

    .line 272
    .line 273
    move-object/from16 v3, v18

    .line 274
    .line 275
    move-object/from16 v4, v19

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :goto_6
    add-int/lit8 v10, v10, 0x1

    .line 279
    .line 280
    move-object/from16 v1, p1

    .line 281
    .line 282
    move-object/from16 v2, v16

    .line 283
    .line 284
    move-object/from16 v3, v18

    .line 285
    .line 286
    move-object/from16 v4, v19

    .line 287
    .line 288
    goto/16 :goto_0

    .line 289
    .line 290
    :cond_7
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/preference/SettingsHelperAudioOutputDeviceOpts$SearchIndexer;->х:Lׅ/oy;

    .line 2
    .line 3
    iget p2, p1, Lׅ/oy;->A:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v8, 0x0

    .line 7
    :goto_0
    if-ge v8, p2, :cond_1a

    .line 8
    .line 9
    iget-object v0, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, [Lׅ/mr1;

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
    iget-wide v1, v0, Lׅ/mr1;->B:J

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
    if-nez v4, :cond_17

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
    iget-wide v1, v0, Lׅ/mr1;->B:J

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
    if-nez v4, :cond_17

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
    iget-wide v1, v0, Lׅ/mr1;->B:J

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
    if-nez v4, :cond_17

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
    iget-wide v1, v0, Lׅ/mr1;->B:J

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
    if-nez v4, :cond_17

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
    iget-wide v1, v0, Lׅ/mr1;->B:J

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
    if-nez v4, :cond_17

    .line 134
    .line 135
    goto/16 :goto_3

    .line 136
    .line 137
    :sswitch_5
    const-string v1, "cc_force_aa"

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
    const-string v1, "dsd_remaster_allow_48k"

    .line 148
    .line 149
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_5

    .line 154
    .line 155
    goto/16 :goto_1

    .line 156
    .line 157
    :cond_5
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 158
    .line 159
    const-wide v4, 0x80000000L

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    and-long/2addr v1, v4

    .line 165
    cmp-long v4, v1, v6

    .line 166
    .line 167
    if-nez v4, :cond_17

    .line 168
    .line 169
    goto/16 :goto_3

    .line 170
    .line 171
    :sswitch_7
    const-string v1, "pcm_dsd_extra_warmup"

    .line 172
    .line 173
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-nez v1, :cond_6

    .line 178
    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :cond_6
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 182
    .line 183
    const-wide/32 v4, 0x40000000

    .line 184
    .line 185
    .line 186
    and-long/2addr v1, v4

    .line 187
    cmp-long v4, v1, v6

    .line 188
    .line 189
    if-nez v4, :cond_17

    .line 190
    .line 191
    goto/16 :goto_3

    .line 192
    .line 193
    :sswitch_8
    const-string v1, "sample_rate"

    .line 194
    .line 195
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-nez v1, :cond_7

    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :cond_7
    iget-boolean v1, v0, Lׅ/mr1;->х:Z

    .line 204
    .line 205
    if-nez v1, :cond_17

    .line 206
    .line 207
    goto/16 :goto_3

    .line 208
    .line 209
    :sswitch_9
    const-string v1, "sample_fmt"

    .line 210
    .line 211
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    if-nez v1, :cond_8

    .line 216
    .line 217
    goto/16 :goto_1

    .line 218
    .line 219
    :cond_8
    iget-boolean v1, v0, Lׅ/mr1;->Х:Z

    .line 220
    .line 221
    if-nez v1, :cond_17

    .line 222
    .line 223
    goto/16 :goto_3

    .line 224
    .line 225
    :sswitch_a
    const-string v1, "no_af"

    .line 226
    .line 227
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    if-nez v1, :cond_9

    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :cond_9
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 236
    .line 237
    const-wide/32 v4, 0x100000

    .line 238
    .line 239
    .line 240
    and-long/2addr v1, v4

    .line 241
    cmp-long v4, v1, v6

    .line 242
    .line 243
    if-nez v4, :cond_17

    .line 244
    .line 245
    goto/16 :goto_3

    .line 246
    .line 247
    :sswitch_b
    const-string v1, "float"

    .line 248
    .line 249
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-nez v1, :cond_a

    .line 254
    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_a
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 258
    .line 259
    const-wide/16 v4, 0x80

    .line 260
    .line 261
    and-long/2addr v1, v4

    .line 262
    cmp-long v4, v1, v6

    .line 263
    .line 264
    if-nez v4, :cond_17

    .line 265
    .line 266
    goto/16 :goto_3

    .line 267
    .line 268
    :sswitch_c
    const-string v1, "force_usb_full_speed"

    .line 269
    .line 270
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    if-nez v1, :cond_b

    .line 275
    .line 276
    goto/16 :goto_1

    .line 277
    .line 278
    :cond_b
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 279
    .line 280
    const-wide/32 v4, 0x80000

    .line 281
    .line 282
    .line 283
    and-long/2addr v1, v4

    .line 284
    cmp-long v4, v1, v6

    .line 285
    .line 286
    if-nez v4, :cond_17

    .line 287
    .line 288
    goto/16 :goto_3

    .line 289
    .line 290
    :sswitch_d
    const-string v1, "target_alt_sr_quirk"

    .line 291
    .line 292
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    if-nez v1, :cond_c

    .line 297
    .line 298
    goto/16 :goto_1

    .line 299
    .line 300
    :cond_c
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 301
    .line 302
    const-wide/32 v4, 0x10000000

    .line 303
    .line 304
    .line 305
    and-long/2addr v1, v4

    .line 306
    cmp-long v4, v1, v6

    .line 307
    .line 308
    if-nez v4, :cond_17

    .line 309
    .line 310
    goto/16 :goto_3

    .line 311
    .line 312
    :sswitch_e
    const-string v1, "perfect_bit_perfect"

    .line 313
    .line 314
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-nez v1, :cond_d

    .line 319
    .line 320
    goto/16 :goto_1

    .line 321
    .line 322
    :cond_d
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 323
    .line 324
    const-wide/32 v4, 0x8000000

    .line 325
    .line 326
    .line 327
    and-long/2addr v1, v4

    .line 328
    cmp-long v4, v1, v6

    .line 329
    .line 330
    if-nez v4, :cond_17

    .line 331
    .line 332
    goto/16 :goto_3

    .line 333
    .line 334
    :sswitch_f
    const-string v1, "dsd_remaster_sample_rate"

    .line 335
    .line 336
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-nez v1, :cond_e

    .line 341
    .line 342
    goto/16 :goto_1

    .line 343
    .line 344
    :cond_e
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 345
    .line 346
    const-wide/32 v4, 0x4000000

    .line 347
    .line 348
    .line 349
    and-long/2addr v1, v4

    .line 350
    cmp-long v4, v1, v6

    .line 351
    .line 352
    if-nez v4, :cond_17

    .line 353
    .line 354
    goto/16 :goto_3

    .line 355
    .line 356
    :sswitch_10
    const-string v1, "volume_type"

    .line 357
    .line 358
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-nez v1, :cond_f

    .line 363
    .line 364
    goto/16 :goto_1

    .line 365
    .line 366
    :cond_f
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 367
    .line 368
    and-long/2addr v1, v4

    .line 369
    cmp-long v4, v1, v6

    .line 370
    .line 371
    if-nez v4, :cond_17

    .line 372
    .line 373
    goto/16 :goto_3

    .line 374
    .line 375
    :sswitch_11
    const-string v1, "prefer_dsd_raw"

    .line 376
    .line 377
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    if-nez v1, :cond_10

    .line 382
    .line 383
    goto/16 :goto_1

    .line 384
    .line 385
    :cond_10
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 386
    .line 387
    const-wide/32 v4, 0x20000

    .line 388
    .line 389
    .line 390
    and-long/2addr v1, v4

    .line 391
    cmp-long v4, v1, v6

    .line 392
    .line 393
    if-nez v4, :cond_17

    .line 394
    .line 395
    goto/16 :goto_3

    .line 396
    .line 397
    :sswitch_12
    const-string v1, "cc_show_meta"

    .line 398
    .line 399
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    if-nez v1, :cond_11

    .line 404
    .line 405
    goto/16 :goto_1

    .line 406
    .line 407
    :cond_11
    const-string v1, "com.auris.audioplayer/output.cc"

    .line 408
    .line 409
    iget-object v2, v0, Lׅ/mr1;->А:Ljava/lang/String;

    .line 410
    .line 411
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-nez v1, :cond_17

    .line 416
    .line 417
    goto/16 :goto_3

    .line 418
    .line 419
    :sswitch_13
    const-string v1, "pipeline64"

    .line 420
    .line 421
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-nez v1, :cond_12

    .line 426
    .line 427
    goto :goto_1

    .line 428
    :cond_12
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 429
    .line 430
    const-wide/32 v4, 0x2000000

    .line 431
    .line 432
    .line 433
    and-long/2addr v1, v4

    .line 434
    cmp-long v4, v1, v6

    .line 435
    .line 436
    if-nez v4, :cond_17

    .line 437
    .line 438
    goto/16 :goto_3

    .line 439
    .line 440
    :sswitch_14
    const-string v1, "set_codec_sr"

    .line 441
    .line 442
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v1

    .line 446
    if-nez v1, :cond_13

    .line 447
    .line 448
    goto :goto_1

    .line 449
    :cond_13
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 450
    .line 451
    const-wide/32 v4, 0x1000000

    .line 452
    .line 453
    .line 454
    and-long/2addr v1, v4

    .line 455
    cmp-long v4, v1, v6

    .line 456
    .line 457
    if-nez v4, :cond_17

    .line 458
    .line 459
    goto :goto_3

    .line 460
    :sswitch_15
    const-string v1, "sync_hw_volume"

    .line 461
    .line 462
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    move-result v1

    .line 466
    if-nez v1, :cond_14

    .line 467
    .line 468
    goto :goto_1

    .line 469
    :cond_14
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 470
    .line 471
    and-long/2addr v1, v4

    .line 472
    cmp-long v4, v1, v6

    .line 473
    .line 474
    if-nez v4, :cond_17

    .line 475
    .line 476
    goto :goto_3

    .line 477
    :sswitch_16
    const-string v1, "no_headroom"

    .line 478
    .line 479
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v1

    .line 483
    if-nez v1, :cond_15

    .line 484
    .line 485
    goto :goto_1

    .line 486
    :cond_15
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 487
    .line 488
    const-wide/16 v4, 0x20

    .line 489
    .line 490
    and-long/2addr v1, v4

    .line 491
    cmp-long v4, v1, v6

    .line 492
    .line 493
    if-nez v4, :cond_17

    .line 494
    .line 495
    goto :goto_3

    .line 496
    :sswitch_17
    const-string v1, "pause_usb_release"

    .line 497
    .line 498
    invoke-virtual {p3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-nez v1, :cond_16

    .line 503
    .line 504
    goto :goto_1

    .line 505
    :cond_16
    iget-wide v1, v0, Lׅ/mr1;->B:J

    .line 506
    .line 507
    const-wide v4, 0x100000000L

    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    and-long/2addr v1, v4

    .line 513
    cmp-long v4, v1, v6

    .line 514
    .line 515
    if-nez v4, :cond_17

    .line 516
    .line 517
    goto :goto_3

    .line 518
    :cond_17
    :goto_1
    iget-object v1, v0, Lׅ/mr1;->В:Ljava/lang/String;

    .line 519
    .line 520
    const-string v2, ""

    .line 521
    .line 522
    if-nez v1, :cond_18

    .line 523
    .line 524
    move-object v1, v2

    .line 525
    :cond_18
    iget-object v0, v0, Lׅ/mr1;->A:Ljava/lang/String;

    .line 526
    .line 527
    if-nez v0, :cond_19

    .line 528
    .line 529
    goto :goto_2

    .line 530
    :cond_19
    move-object v2, v0

    .line 531
    :goto_2
    const/4 v7, 0x0

    .line 532
    move-object v0, p0

    .line 533
    move-object v3, p3

    .line 534
    move-object v4, p4

    .line 535
    move-object v5, p5

    .line 536
    move v6, p6

    .line 537
    invoke-virtual/range {v0 .. v7}, Lׅ/de;->insertIndexEntry(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 538
    .line 539
    .line 540
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 541
    .line 542
    goto/16 :goto_0

    .line 543
    .line 544
    :cond_1a
    return-void

    .line 545
    :sswitch_data_0
    .sparse-switch
        -0x679bec7d -> :sswitch_17
        -0x56f19487 -> :sswitch_16
        -0x4cd5585a -> :sswitch_15
        -0x4a01599b -> :sswitch_14
        -0x402d6f20 -> :sswitch_13
        -0x3c10a718 -> :sswitch_12
        -0x348c2c91 -> :sswitch_11
        -0x34233ec1 -> :sswitch_10
        -0x327dc04b -> :sswitch_f
        -0x2cbb0657 -> :sswitch_e
        -0x4cf985e -> :sswitch_d
        0x642406 -> :sswitch_c
        0x5d0225c -> :sswitch_b
        0x641ff63 -> :sswitch_a
        0x88d4c78 -> :sswitch_9
        0x9218a55 -> :sswitch_8
        0x130f9dfe -> :sswitch_7
        0x13ff5dd1 -> :sswitch_6
        0x2df38af3 -> :sswitch_5
        0x4572aa9f -> :sswitch_4
        0x472448c5 -> :sswitch_3
        0x5a31dadd -> :sswitch_2
        0x6a24f21f -> :sswitch_1
        0x7dc15477 -> :sswitch_0
    .end sparse-switch
.end method
