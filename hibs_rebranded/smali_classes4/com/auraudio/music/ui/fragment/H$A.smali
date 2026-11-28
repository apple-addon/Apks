.class public Lcom/auraudio/music/ui/fragment/H$A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "A"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, -0x1

    .line 17
    sparse-switch v1, :sswitch_data_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :sswitch_0
    const-string v1, "UseGPRSConnectedSetting"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :cond_0
    const/16 v4, 0xc

    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :sswitch_1
    const-string v1, "FILE_SKIP"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :cond_1
    const/16 v4, 0xb

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :sswitch_2
    const-string v1, "ShowHiByScreenSwitch"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :cond_2
    const/16 v4, 0xa

    .line 61
    .line 62
    goto/16 :goto_0

    .line 63
    .line 64
    :sswitch_3
    const-string v1, "DRIVE_MODE"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    goto/16 :goto_0

    .line 73
    .line 74
    :cond_3
    const/16 v4, 0x9

    .line 75
    .line 76
    goto/16 :goto_0

    .line 77
    .line 78
    :sswitch_4
    const-string v1, "isUsbConnected"

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_4

    .line 85
    .line 86
    goto/16 :goto_0

    .line 87
    .line 88
    :cond_4
    const/16 v4, 0x8

    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :sswitch_5
    const-string v1, "UAT_SWITCH"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    const/4 v4, 0x7

    .line 102
    goto :goto_0

    .line 103
    :sswitch_6
    const-string v1, "UPDATE_APP"

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_6

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_6
    const/4 v4, 0x6

    .line 113
    goto :goto_0

    .line 114
    :sswitch_7
    const-string v1, "s_isPlayLastSong"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_7

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_7
    const/4 v4, 0x5

    .line 124
    goto :goto_0

    .line 125
    :sswitch_8
    const-string v1, "UAT_LOW_LATENCY"

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_8

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_8
    const/4 v4, 0x4

    .line 135
    goto :goto_0

    .line 136
    :sswitch_9
    const-string v1, "ALBUM_SKIP"

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_9

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_9
    const/4 v4, 0x3

    .line 146
    goto :goto_0

    .line 147
    :sswitch_a
    const-string v1, "LHDC_SEETTING"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_a

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_a
    const/4 v4, 0x2

    .line 157
    goto :goto_0

    .line 158
    :sswitch_b
    const-string v1, "ShowLyricSetting"

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_b

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_b
    const/4 v4, 0x1

    .line 168
    goto :goto_0

    .line 169
    :sswitch_c
    const-string v1, "IS_UPLOAD_INFORMATION"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_c

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_c
    const/4 v4, 0x0

    .line 179
    :goto_0
    packed-switch v4, :pswitch_data_0

    .line 180
    .line 181
    .line 182
    const-string v0, ""

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :pswitch_0
    const-string v1, "is_open_before_open_driver_mode"

    .line 186
    .line 187
    if-eqz p2, :cond_d

    .line 188
    .line 189
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 194
    .line 195
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/H;->y2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-virtual {v4}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v4}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 208
    .line 209
    iget-object v5, v5, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 210
    .line 211
    invoke-virtual {v2, v1, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 212
    .line 213
    .line 214
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 215
    .line 216
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/H;->y2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {v1, v3}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_d
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 233
    .line 234
    iget-object v4, v4, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 235
    .line 236
    invoke-virtual {v3, v1, v4, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 241
    .line 242
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/H;->y2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-virtual {v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2, v1}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 251
    .line 252
    .line 253
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 254
    .line 255
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/H;->y2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    xor-int/lit8 v2, p2, 0x1

    .line 260
    .line 261
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->setEnabled(Z)V

    .line 262
    .line 263
    .line 264
    goto :goto_2

    .line 265
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 266
    .line 267
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/fragment/H;->R3(Z)V

    .line 268
    .line 269
    .line 270
    :pswitch_2
    return-void

    .line 271
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 272
    .line 273
    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/ui/fragment/H;->P3(Ljava/lang/String;Z)V

    .line 274
    .line 275
    .line 276
    return-void

    .line 277
    :goto_2
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v1, v0, p2, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 286
    .line 287
    .line 288
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H$A;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 289
    .line 290
    invoke-static {p2, v0, p1}, Lcom/auraudio/music/ui/fragment/H;->z2(Lcom/auraudio/music/ui/fragment/H;Ljava/lang/String;Landroid/widget/CompoundButton;)V

    .line 291
    .line 292
    .line 293
    return-void

    .line 294
    nop

    .line 295
    :sswitch_data_0
    .sparse-switch
        -0x4c71c6fd -> :sswitch_c
        -0x4737f752 -> :sswitch_b
        -0x1b315e4d -> :sswitch_a
        -0x13c35691 -> :sswitch_9
        -0x485d3a4 -> :sswitch_8
        -0x130b84b -> :sswitch_7
        0xb59cd8b -> :sswitch_6
        0xba4200b -> :sswitch_5
        0x1295342f -> :sswitch_4
        0x41189b58 -> :sswitch_3
        0x49eb3555 -> :sswitch_2
        0x5965b662 -> :sswitch_1
        0x6e1727f8 -> :sswitch_0
    .end sparse-switch

    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_4
        :pswitch_4
        :pswitch_1
        :pswitch_4
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method
