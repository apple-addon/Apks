.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x5

    .line 8
    const/4 v3, 0x7

    .line 9
    const/4 v4, 0x6

    .line 10
    const/16 v5, 0x8

    .line 11
    .line 12
    const/16 v6, 0x9

    .line 13
    .line 14
    const/4 v7, 0x3

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x4

    .line 17
    packed-switch p1, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-static {p1, v9, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-static {p1, v8, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_0

    .line 63
    .line 64
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-static {p1, v7, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_0

    .line 84
    .line 85
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-static {p1, v6, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-static {p1, v5, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 123
    .line 124
    .line 125
    goto/16 :goto_0

    .line 126
    .line 127
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 128
    .line 129
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-static {p1, v4, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 149
    .line 150
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Ljava/lang/Integer;

    .line 163
    .line 164
    invoke-static {p1, v3, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_0

    .line 168
    .line 169
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 170
    .line 171
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Ljava/lang/Integer;

    .line 184
    .line 185
    invoke-static {p1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 191
    .line 192
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Ljava/lang/Integer;

    .line 205
    .line 206
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 212
    .line 213
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-interface {v1}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    check-cast v1, Ljava/lang/Integer;

    .line 226
    .line 227
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->R3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 228
    .line 229
    .line 230
    goto/16 :goto_0

    .line 231
    .line 232
    :pswitch_a
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 233
    .line 234
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    check-cast v0, Ljava/lang/Integer;

    .line 247
    .line 248
    invoke-static {p1, v9, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :pswitch_b
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 254
    .line 255
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Ljava/lang/Integer;

    .line 268
    .line 269
    invoke-static {p1, v8, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 270
    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :pswitch_c
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 275
    .line 276
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Ljava/lang/Integer;

    .line 289
    .line 290
    invoke-static {p1, v7, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 291
    .line 292
    .line 293
    goto/16 :goto_0

    .line 294
    .line 295
    :pswitch_d
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 296
    .line 297
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    check-cast v0, Ljava/lang/Integer;

    .line 310
    .line 311
    invoke-static {p1, v6, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :pswitch_e
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 317
    .line 318
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    check-cast v0, Ljava/lang/Integer;

    .line 331
    .line 332
    invoke-static {p1, v5, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 333
    .line 334
    .line 335
    goto :goto_0

    .line 336
    :pswitch_f
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 337
    .line 338
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    check-cast v0, Ljava/lang/Integer;

    .line 351
    .line 352
    invoke-static {p1, v4, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 353
    .line 354
    .line 355
    goto :goto_0

    .line 356
    :pswitch_10
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 357
    .line 358
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    check-cast v0, Ljava/lang/Integer;

    .line 371
    .line 372
    invoke-static {p1, v3, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 373
    .line 374
    .line 375
    goto :goto_0

    .line 376
    :pswitch_11
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 377
    .line 378
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    check-cast v0, Ljava/lang/Integer;

    .line 391
    .line 392
    invoke-static {p1, v2, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 393
    .line 394
    .line 395
    goto :goto_0

    .line 396
    :pswitch_12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 397
    .line 398
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-interface {v0}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    check-cast v0, Ljava/lang/Integer;

    .line 411
    .line 412
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 413
    .line 414
    .line 415
    goto :goto_0

    .line 416
    :pswitch_13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$m;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 417
    .line 418
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-interface {v1}, Lt5/G;->getmDatalist()Ljava/util/List;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    check-cast v1, Ljava/lang/Integer;

    .line 431
    .line 432
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->P3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;ILjava/lang/Integer;)V

    .line 433
    .line 434
    .line 435
    :goto_0
    return-void

    .line 436
    nop

    .line 437
    :pswitch_data_0
    .packed-switch 0x7f0a0586
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
