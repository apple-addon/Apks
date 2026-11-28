.class public final Lׅ/ur1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lׅ/ur1;->j:I

    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ur1;->j:I

    const v0, 0x7f160006

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

    .line 3
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    const p2, 0x7f0d0035

    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    move-result-object p1

    iput-object p1, p0, Lׅ/ur1;->k:Ljava/lang/Object;

    .line 4
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    const p2, 0x7f0d0036

    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    move-result-object p1

    iput-object p1, p0, Lׅ/ur1;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public H()Landroid/os/Bundle;
    .locals 8

    .line 1
    iget v0, p0, Lׅ/ur1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->H()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/js1;->K:Lׅ/is1;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/is1;->getArguments()Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "theme_page_path"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    const-string v3, "theme_pak"

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v0}, Lcom/auris/utils/AUtils;->d(Landroid/os/Bundle;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    new-instance v5, Landroid/os/Bundle;

    .line 40
    .line 41
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 42
    .line 43
    .line 44
    :try_start_0
    iget-object v6, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 45
    .line 46
    invoke-virtual {v6}, Lcom/auris/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    iget v7, p0, Lׅ/js1;->A:I

    .line 51
    .line 52
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    goto :goto_0

    .line 57
    :catch_0
    const/4 v6, 0x0

    .line 58
    :goto_0
    const-string v7, "open_path"

    .line 59
    .line 60
    invoke-virtual {v5, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v3, "theme_id"

    .line 67
    .line 68
    invoke-virtual {v5, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    invoke-static {v2}, Lׅ/uh;->z(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_1

    .line 80
    .line 81
    invoke-virtual {v5, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_0
    invoke-super {p0}, Lׅ/js1;->H()Landroid/os/Bundle;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    :cond_1
    :goto_1
    return-object v5

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final t()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/ur1;->j:I

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, Lׅ/js1;->K:Lׅ/is1;

    .line 13
    .line 14
    invoke-interface {v0}, Lׅ/is1;->getArguments()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v5, "theme_pak"

    .line 19
    .line 20
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    invoke-static {v0}, Lcom/auris/utils/AUtils;->d(Landroid/os/Bundle;)I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    iget-object v8, v1, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    invoke-virtual {v8}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    move-result-object v9

    .line 34
    const-string v10, " resId=0x"

    .line 35
    .line 36
    const-string v11, "SettingsHelperUiThemeOpts"

    .line 37
    .line 38
    if-nez v7, :cond_0

    .line 39
    .line 40
    invoke-virtual {v9, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    const-string v5, "theme_id"

    .line 45
    .line 46
    invoke-virtual {v9, v5, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_0

    .line 51
    .line 52
    const-string v2, "setup FAIL pak="

    .line 53
    .line 54
    invoke-static {v2, v6, v10}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v3, " args="

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Lcom/auris/utils/AUtils;->dumpBundle(Landroid/os/BaseBundle;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Lׅ/js1;->x()V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_8

    .line 88
    .line 89
    :cond_0
    const-string v5, "open"

    .line 90
    .line 91
    invoke-virtual {v9, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const-string v9, "theme"

    .line 96
    .line 97
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_1

    .line 102
    .line 103
    sput-boolean v3, Lcom/auris/preference/PrefSearchIndexer;->x:Z

    .line 104
    .line 105
    :cond_1
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    new-instance v9, Ljava/util/ArrayList;

    .line 110
    .line 111
    const/16 v12, 0x14

    .line 112
    .line 113
    invoke-direct {v9, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 114
    .line 115
    .line 116
    new-instance v12, Lׅ/vb1;

    .line 117
    .line 118
    const/4 v13, 0x6

    .line 119
    invoke-direct {v12, v2, v13}, Lׅ/vb1;-><init>(Landroid/content/Context;I)V

    .line 120
    .line 121
    .line 122
    invoke-static {v6}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    const-string v14, ""

    .line 127
    .line 128
    if-eqz v13, :cond_2

    .line 129
    .line 130
    invoke-virtual {v12, v4, v9}, Lׅ/vb1;->О(ILjava/util/ArrayList;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_2
    const/16 v13, 0x80

    .line 135
    .line 136
    :try_start_0
    invoke-virtual {v5, v6, v13}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 137
    .line 138
    .line 139
    move-result-object v13
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    invoke-virtual {v12, v5, v13, v9, v4}, Lׅ/vb1;->х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I

    .line 141
    .line 142
    .line 143
    :goto_0
    const/4 v5, 0x0

    .line 144
    :goto_1
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v12

    .line 148
    if-ge v5, v12, :cond_5

    .line 149
    .line 150
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    check-cast v12, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 155
    .line 156
    iget-object v13, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v13, v6}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result v13

    .line 162
    if-eqz v13, :cond_4

    .line 163
    .line 164
    iget v13, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 165
    .line 166
    if-ne v13, v7, :cond_3

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_3
    new-instance v13, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    const-string v15, "setup pak="

    .line 172
    .line 173
    invoke-direct {v13, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-object v15, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v15, " but theme_id=0x"

    .line 182
    .line 183
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v15, " vs item.resId=0x"

    .line 194
    .line 195
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    iget v12, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 199
    .line 200
    invoke-static {v12}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v12

    .line 204
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v12

    .line 211
    invoke-static {v11, v12}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_5
    const/4 v12, 0x0

    .line 218
    :goto_2
    if-nez v12, :cond_6

    .line 219
    .line 220
    const-string v0, "setup FAIL not found skin item for pak="

    .line 221
    .line 222
    const-string v3, " theme_id=0x"

    .line 223
    .line 224
    invoke-static {v0, v6, v3}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string v3, " opening all skins"

    .line 236
    .line 237
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, Lׅ/js1;->x()V

    .line 248
    .line 249
    .line 250
    new-instance v0, Landroid/content/Intent;

    .line 251
    .line 252
    const-class v3, Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 253
    .line 254
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 255
    .line 256
    .line 257
    const-string v3, "open_path"

    .line 258
    .line 259
    const-string v4, "ui_theme"

    .line 260
    .line 261
    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v2, v0}, Lcom/auris/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 265
    .line 266
    .line 267
    goto/16 :goto_8

    .line 268
    .line 269
    :cond_6
    iput-object v12, v1, Lׅ/ur1;->k:Ljava/lang/Object;

    .line 270
    .line 271
    const-string v5, "theme_page_path"

    .line 272
    .line 273
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v12}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 278
    .line 279
    .line 280
    move-result v5

    .line 281
    if-eqz v5, :cond_8

    .line 282
    .line 283
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_8

    .line 288
    .line 289
    invoke-virtual {v8}, Landroid/app/Activity;->getCallingPackage()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v5

    .line 293
    iget-boolean v8, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->Р:Z

    .line 294
    .line 295
    if-nez v8, :cond_7

    .line 296
    .line 297
    if-eqz v5, :cond_7

    .line 298
    .line 299
    iget-object v8, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 300
    .line 301
    invoke-static {v5, v8}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 302
    .line 303
    .line 304
    move-result v8

    .line 305
    if-eqz v8, :cond_7

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    const-string v2, "setup BLOCK unverified ui_theme_opts pak="

    .line 311
    .line 312
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    iget-object v2, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-static {v7}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    const-string v2, " caller="

    .line 331
    .line 332
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string v2, " state="

    .line 339
    .line 340
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    iget v2, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->р:I

    .line 344
    .line 345
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-static {v11, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 353
    .line 354
    .line 355
    invoke-virtual {v1}, Lׅ/js1;->x()V

    .line 356
    .line 357
    .line 358
    goto/16 :goto_8

    .line 359
    .line 360
    :cond_8
    :goto_3
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 361
    .line 362
    .line 363
    move-result v5

    .line 364
    if-eqz v5, :cond_a

    .line 365
    .line 366
    new-instance v5, Lcom/auris/audioplayer/preference/SkinSwitchPreference;

    .line 367
    .line 368
    invoke-direct {v5, v2}, Lcom/auris/audioplayer/preference/SkinSwitchPreference;-><init>(Landroid/content/Context;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v5, v12}, Lcom/auris/audioplayer/preference/SkinRadioPreference;->setSkinInfo(Lcom/auris/audioplayer/plugin/SkinInfo;)V

    .line 372
    .line 373
    .line 374
    sget-object v2, Lׅ/c40;->H:Lׅ/ti0;

    .line 375
    .line 376
    iget v2, v2, Lׅ/qg0;->А:I

    .line 377
    .line 378
    iget v8, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 379
    .line 380
    if-ne v2, v8, :cond_9

    .line 381
    .line 382
    sget-object v2, Lׅ/c40;->Н:Lׅ/wi0;

    .line 383
    .line 384
    iget-object v2, v2, Lׅ/fy1;->А:Ljava/lang/String;

    .line 385
    .line 386
    iget-object v8, v12, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 387
    .line 388
    invoke-static {v2, v8}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    if-eqz v2, :cond_9

    .line 393
    .line 394
    goto :goto_4

    .line 395
    :cond_9
    const/4 v4, 0x0

    .line 396
    :goto_4
    invoke-virtual {v5, v4}, Lcom/auris/audioplayer/preference/FixedTwoStatePreference;->setChecked(Z)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v5, v3}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 400
    .line 401
    .line 402
    iget-object v2, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 403
    .line 404
    invoke-virtual {v2, v5}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 405
    .line 406
    .line 407
    goto :goto_5

    .line 408
    :cond_a
    new-instance v4, Lׅ/ft0;

    .line 409
    .line 410
    invoke-direct {v4, v2, v12}, Lׅ/ft0;-><init>(Landroid/content/Context;Lcom/auris/audioplayer/plugin/SkinInfo;)V

    .line 411
    .line 412
    .line 413
    iget-object v2, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 414
    .line 415
    invoke-virtual {v4, v2, v3, v3, v0}, Lׅ/ft0;->Н(Landroid/preference/PreferenceGroup;ZZLjava/lang/String;)Lcom/auris/audioplayer/plugin/SkinPageOptions;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    if-eqz v2, :cond_b

    .line 420
    .line 421
    iget-object v2, v2, Lcom/auris/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 422
    .line 423
    invoke-virtual {v1, v2}, Lׅ/js1;->s(Ljava/lang/CharSequence;)V

    .line 424
    .line 425
    .line 426
    :cond_b
    :goto_5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 427
    .line 428
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 429
    .line 430
    .line 431
    invoke-super {v1}, Lׅ/js1;->р()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    const-string v3, "?theme_pak="

    .line 439
    .line 440
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    if-eqz v6, :cond_c

    .line 444
    .line 445
    goto :goto_6

    .line 446
    :cond_c
    move-object v6, v14

    .line 447
    :goto_6
    invoke-static {v6}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    const-string v3, "&theme_id="

    .line 455
    .line 456
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 463
    .line 464
    .line 465
    move-result v3

    .line 466
    if-eqz v3, :cond_d

    .line 467
    .line 468
    goto :goto_7

    .line 469
    :cond_d
    const-string v3, "&theme_page_path="

    .line 470
    .line 471
    invoke-static {v3, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v14

    .line 475
    :goto_7
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    iput-object v0, v1, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 483
    .line 484
    goto :goto_8

    .line 485
    :catch_0
    move-exception v0

    .line 486
    invoke-static {v11, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 487
    .line 488
    .line 489
    invoke-virtual {v1}, Lׅ/js1;->x()V

    .line 490
    .line 491
    .line 492
    :goto_8
    return-void

    .line 493
    :pswitch_0
    iget-object v0, v1, Lׅ/ur1;->k:Ljava/lang/Object;

    .line 494
    .line 495
    check-cast v0, Lcom/auris/widget/StateBus;

    .line 496
    .line 497
    const v5, 0x7f0d0484

    .line 498
    .line 499
    .line 500
    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    check-cast v0, [Lcom/auris/dsp/data/Band;

    .line 505
    .line 506
    if-eqz v0, :cond_f

    .line 507
    .line 508
    array-length v5, v0

    .line 509
    const/4 v6, 0x2

    .line 510
    if-ge v5, v6, :cond_e

    .line 511
    .line 512
    goto/16 :goto_9

    .line 513
    .line 514
    :cond_e
    aget-object v5, v0, v3

    .line 515
    .line 516
    new-instance v7, Lׅ/zr;

    .line 517
    .line 518
    const v15, 0x7f0801f4

    .line 519
    .line 520
    .line 521
    const/16 v16, 0x0

    .line 522
    .line 523
    const v8, 0x7f0800a6

    .line 524
    .line 525
    .line 526
    const-wide/high16 v9, 0x4034000000000000L    # 20.0

    .line 527
    .line 528
    const-wide v11, 0x406f400000000000L    # 250.0

    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    const-wide v13, 0x4056800000000000L    # 90.0

    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    invoke-direct/range {v7 .. v16}, Lׅ/zr;-><init>(IDDDII)V

    .line 539
    .line 540
    .line 541
    const-string v8, "_bassFreq"

    .line 542
    .line 543
    iget-object v9, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 544
    .line 545
    invoke-virtual {v9, v8}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    check-cast v8, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 550
    .line 551
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 552
    .line 553
    .line 554
    move-result-object v9

    .line 555
    const v10, 0x7f0800ae

    .line 556
    .line 557
    .line 558
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v11

    .line 562
    const v12, 0x7f080233

    .line 563
    .line 564
    .line 565
    invoke-virtual {v2, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v13

    .line 569
    invoke-virtual {v13, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v13

    .line 573
    new-array v14, v6, [Ljava/lang/Object;

    .line 574
    .line 575
    aput-object v11, v14, v3

    .line 576
    .line 577
    aput-object v13, v14, v4

    .line 578
    .line 579
    const v11, 0x7f0803b6

    .line 580
    .line 581
    .line 582
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v13

    .line 586
    invoke-static {v13, v14}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v13

    .line 590
    invoke-virtual {v8, v13}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setTitle(Ljava/lang/CharSequence;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v8, v7}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setDSPParamDef(Lׅ/zr;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v5}, Lcom/auris/dsp/data/Band;->B()I

    .line 597
    .line 598
    .line 599
    move-result v13

    .line 600
    int-to-double v13, v13

    .line 601
    invoke-virtual {v8, v13, v14}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValueScaled(D)V

    .line 602
    .line 603
    .line 604
    new-instance v13, Lׅ/tr1;

    .line 605
    .line 606
    invoke-direct {v13, v1, v7, v3}, Lׅ/tr1;-><init>(Lׅ/ur1;Lׅ/zr;I)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v8, v13}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 610
    .line 611
    .line 612
    new-instance v14, Lׅ/zr;

    .line 613
    .line 614
    const v22, 0x7f0801fa

    .line 615
    .line 616
    .line 617
    const/16 v23, 0x2

    .line 618
    .line 619
    const v15, 0x7f0800ab

    .line 620
    .line 621
    .line 622
    const-wide v16, 0x3fb99999a0000000L    # 0.10000000149011612

    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    const-wide/high16 v18, 0x4000000000000000L    # 2.0

    .line 628
    .line 629
    const-wide v20, 0x3fb99999a0000000L    # 0.10000000149011612

    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    invoke-direct/range {v14 .. v23}, Lׅ/zr;-><init>(IDDDII)V

    .line 635
    .line 636
    .line 637
    const-string v7, "_bassQ"

    .line 638
    .line 639
    iget-object v8, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 640
    .line 641
    invoke-virtual {v8, v7}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 642
    .line 643
    .line 644
    move-result-object v7

    .line 645
    check-cast v7, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 646
    .line 647
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v8

    .line 651
    const v10, 0x7f0800ab

    .line 652
    .line 653
    .line 654
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v13

    .line 658
    new-array v15, v6, [Ljava/lang/Object;

    .line 659
    .line 660
    aput-object v8, v15, v3

    .line 661
    .line 662
    aput-object v13, v15, v4

    .line 663
    .line 664
    invoke-virtual {v2, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object v8

    .line 668
    invoke-static {v8, v15}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v8

    .line 672
    invoke-virtual {v7, v8}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setTitle(Ljava/lang/CharSequence;)V

    .line 673
    .line 674
    .line 675
    const/high16 v8, 0x447a0000    # 1000.0f

    .line 676
    .line 677
    invoke-virtual {v7, v8}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setScale(F)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v7, v14}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setDSPParamDef(Lׅ/zr;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v5}, Lcom/auris/dsp/data/Band;->А()F

    .line 684
    .line 685
    .line 686
    move-result v5

    .line 687
    float-to-double v10, v5

    .line 688
    invoke-virtual {v7, v10, v11}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValueScaled(D)V

    .line 689
    .line 690
    .line 691
    new-instance v5, Lׅ/tr1;

    .line 692
    .line 693
    invoke-direct {v5, v1, v14, v4}, Lׅ/tr1;-><init>(Lׅ/ur1;Lׅ/zr;I)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v7, v5}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 697
    .line 698
    .line 699
    new-instance v16, Lׅ/zr;

    .line 700
    .line 701
    const v24, 0x7f0801f4

    .line 702
    .line 703
    .line 704
    const/16 v25, 0x0

    .line 705
    .line 706
    const v17, 0x7f0800a6

    .line 707
    .line 708
    .line 709
    const-wide v18, 0x40b3880000000000L    # 5000.0

    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    const-wide v20, 0x40cd4c0000000000L    # 15000.0

    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    const-wide v22, 0x40c3880000000000L    # 10000.0

    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    invoke-direct/range {v16 .. v25}, Lׅ/zr;-><init>(IDDDII)V

    .line 725
    .line 726
    .line 727
    move-object/from16 v5, v16

    .line 728
    .line 729
    const-string v7, "_trebleFreq"

    .line 730
    .line 731
    iget-object v10, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 732
    .line 733
    invoke-virtual {v10, v7}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 734
    .line 735
    .line 736
    move-result-object v7

    .line 737
    check-cast v7, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 738
    .line 739
    const v10, 0x7f08097c

    .line 740
    .line 741
    .line 742
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v11

    .line 746
    invoke-virtual {v2, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v12

    .line 750
    invoke-virtual {v12, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    move-result-object v9

    .line 754
    new-array v12, v6, [Ljava/lang/Object;

    .line 755
    .line 756
    aput-object v11, v12, v3

    .line 757
    .line 758
    aput-object v9, v12, v4

    .line 759
    .line 760
    const v13, 0x7f0803b6

    .line 761
    .line 762
    .line 763
    invoke-virtual {v2, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v9

    .line 767
    invoke-static {v9, v12}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v9

    .line 771
    invoke-virtual {v7, v9}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setTitle(Ljava/lang/CharSequence;)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v7, v5}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setDSPParamDef(Lׅ/zr;)V

    .line 775
    .line 776
    .line 777
    aget-object v0, v0, v4

    .line 778
    .line 779
    invoke-virtual {v0}, Lcom/auris/dsp/data/Band;->B()I

    .line 780
    .line 781
    .line 782
    move-result v9

    .line 783
    int-to-double v11, v9

    .line 784
    invoke-virtual {v7, v11, v12}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValueScaled(D)V

    .line 785
    .line 786
    .line 787
    new-instance v9, Lׅ/tr1;

    .line 788
    .line 789
    invoke-direct {v9, v1, v5, v6}, Lׅ/tr1;-><init>(Lׅ/ur1;Lׅ/zr;I)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {v7, v9}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 793
    .line 794
    .line 795
    const-string v5, "_trebleQ"

    .line 796
    .line 797
    iget-object v7, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 798
    .line 799
    invoke-virtual {v7, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    check-cast v5, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 804
    .line 805
    invoke-virtual {v2, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v7

    .line 809
    const v15, 0x7f0800ab

    .line 810
    .line 811
    .line 812
    invoke-virtual {v2, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v9

    .line 816
    new-array v6, v6, [Ljava/lang/Object;

    .line 817
    .line 818
    aput-object v7, v6, v3

    .line 819
    .line 820
    aput-object v9, v6, v4

    .line 821
    .line 822
    const v13, 0x7f0803b6

    .line 823
    .line 824
    .line 825
    invoke-virtual {v2, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v2

    .line 829
    invoke-static {v2, v6}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v2

    .line 833
    invoke-virtual {v5, v2}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setTitle(Ljava/lang/CharSequence;)V

    .line 834
    .line 835
    .line 836
    invoke-virtual {v5, v8}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setScale(F)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v5, v14}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setDSPParamDef(Lׅ/zr;)V

    .line 840
    .line 841
    .line 842
    invoke-virtual {v0}, Lcom/auris/dsp/data/Band;->А()F

    .line 843
    .line 844
    .line 845
    move-result v0

    .line 846
    float-to-double v2, v0

    .line 847
    invoke-virtual {v5, v2, v3}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setValueScaled(D)V

    .line 848
    .line 849
    .line 850
    new-instance v0, Lׅ/tr1;

    .line 851
    .line 852
    const/4 v2, 0x3

    .line 853
    invoke-direct {v0, v1, v14, v2}, Lׅ/tr1;-><init>(Lׅ/ur1;Lׅ/zr;I)V

    .line 854
    .line 855
    .line 856
    invoke-virtual {v5, v0}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 857
    .line 858
    .line 859
    const-string v0, "restore_defaults"

    .line 860
    .line 861
    iget-object v2, v1, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 862
    .line 863
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    new-instance v2, Lׅ/bk1;

    .line 868
    .line 869
    const/4 v3, 0x7

    .line 870
    invoke-direct {v2, v3, v1}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 874
    .line 875
    .line 876
    :cond_f
    :goto_9
    return-void

    .line 877
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public р()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ur1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->р()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/ur1;->l:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public с()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ur1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->с()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-super {p0}, Lׅ/js1;->с()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/ur1;->k:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v1, Lׅ/pv1;->B:Lׅ/pv1;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lׅ/pv1;->x(Lcom/auris/audioplayer/plugin/SkinInfo;)Lׅ/o30;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lׅ/o30;->Н()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
