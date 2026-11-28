.class Lcom/auraudio/music/tools/ScanMusicDialogTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ScanMusicDialogTool;->updataDialogView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/tools/ScanMusicDialogTool$3;ZZLjava/lang/String;III)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->lambda$onScanState$0(ZZLjava/lang/String;III)V

    return-void
.end method

.method private synthetic lambda$onScanState$0(ZZLjava/lang/String;III)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$500(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v1, 0x7f0a05bd

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/TextView;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const v2, 0x7f0a0210

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Landroid/widget/TextView;

    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, LP6/A;->s()Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    const v3, 0x7f0a0211

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Landroid/widget/TextView;

    .line 106
    .line 107
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    new-instance p3, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v0, " "

    .line 119
    .line 120
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    iget-object p3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 131
    .line 132
    invoke-static {p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object p3

    .line 140
    const v0, 0x7f1301b9

    .line 141
    .line 142
    .line 143
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p3

    .line 147
    invoke-virtual {v2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 148
    .line 149
    .line 150
    :cond_2
    if-eqz p2, :cond_4

    .line 151
    .line 152
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 153
    .line 154
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-eqz p2, :cond_3

    .line 159
    .line 160
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 161
    .line 162
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-eqz p2, :cond_3

    .line 171
    .line 172
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 173
    .line 174
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 175
    .line 176
    .line 177
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 178
    .line 179
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    if-eqz p2, :cond_4

    .line 184
    .line 185
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 186
    .line 187
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$800(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    if-nez p2, :cond_4

    .line 192
    .line 193
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 194
    .line 195
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p2, p5}, LP6/v1;->k(I)V

    .line 200
    .line 201
    .line 202
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 203
    .line 204
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p2, p6}, LP6/v1;->n(I)V

    .line 209
    .line 210
    .line 211
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 212
    .line 213
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-virtual {p2}, LP6/v1;->m()V

    .line 218
    .line 219
    .line 220
    :cond_4
    if-nez p1, :cond_8

    .line 221
    .line 222
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 223
    .line 224
    .line 225
    move-result-wide p2

    .line 226
    iget-object p5, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 227
    .line 228
    invoke-static {p5}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$900(Lcom/auraudio/music/tools/ScanMusicDialogTool;)J

    .line 229
    .line 230
    .line 231
    move-result-wide p5

    .line 232
    sub-long/2addr p2, p5

    .line 233
    const-wide/16 p5, 0x7d0

    .line 234
    .line 235
    cmp-long v0, p2, p5

    .line 236
    .line 237
    if-lez v0, :cond_8

    .line 238
    .line 239
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 240
    .line 241
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/Timer;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    if-eqz p2, :cond_5

    .line 246
    .line 247
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 248
    .line 249
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/Timer;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-virtual {p2}, Ljava/util/Timer;->cancel()V

    .line 254
    .line 255
    .line 256
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 257
    .line 258
    const/4 p3, 0x0

    .line 259
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1002(Lcom/auraudio/music/tools/ScanMusicDialogTool;Ljava/util/Timer;)Ljava/util/Timer;

    .line 260
    .line 261
    .line 262
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 263
    .line 264
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    if-eqz p2, :cond_6

    .line 269
    .line 270
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 271
    .line 272
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/A;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 277
    .line 278
    .line 279
    move-result p2

    .line 280
    if-eqz p2, :cond_6

    .line 281
    .line 282
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 283
    .line 284
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 285
    .line 286
    .line 287
    :cond_6
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 288
    .line 289
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$700(Lcom/auraudio/music/tools/ScanMusicDialogTool;)LP6/v1;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    if-eqz p2, :cond_7

    .line 294
    .line 295
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 296
    .line 297
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1100(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 298
    .line 299
    .line 300
    :cond_7
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 301
    .line 302
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1200(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Z

    .line 303
    .line 304
    .line 305
    move-result p2

    .line 306
    if-nez p2, :cond_9

    .line 307
    .line 308
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 309
    .line 310
    const/4 p3, 0x1

    .line 311
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1202(Lcom/auraudio/music/tools/ScanMusicDialogTool;Z)Z

    .line 312
    .line 313
    .line 314
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 315
    .line 316
    invoke-static {p2, p4}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1300(Lcom/auraudio/music/tools/ScanMusicDialogTool;I)V

    .line 317
    .line 318
    .line 319
    goto :goto_0

    .line 320
    :cond_8
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 321
    .line 322
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/Timer;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    if-eqz p2, :cond_9

    .line 327
    .line 328
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 329
    .line 330
    new-instance p3, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;

    .line 331
    .line 332
    iget-object p4, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 333
    .line 334
    invoke-direct {p3, p4}, Lcom/auraudio/music/tools/ScanMusicDialogTool$UpdateScanTask;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 335
    .line 336
    .line 337
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1402(Lcom/auraudio/music/tools/ScanMusicDialogTool;Ljava/util/TimerTask;)Ljava/util/TimerTask;

    .line 338
    .line 339
    .line 340
    iget-object p2, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 341
    .line 342
    invoke-static {p2}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1000(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/Timer;

    .line 343
    .line 344
    .line 345
    move-result-object p2

    .line 346
    iget-object p3, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 347
    .line 348
    invoke-static {p3}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$1400(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Ljava/util/TimerTask;

    .line 349
    .line 350
    .line 351
    move-result-object p3

    .line 352
    const-wide/16 p4, 0x64

    .line 353
    .line 354
    invoke-virtual {p2, p3, p4, p5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 355
    .line 356
    .line 357
    :cond_9
    :goto_0
    if-nez p1, :cond_a

    .line 358
    .line 359
    iget-object p1, p0, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 360
    .line 361
    invoke-static {p1}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$600(Lcom/auraudio/music/tools/ScanMusicDialogTool;)V

    .line 362
    .line 363
    .line 364
    :cond_a
    return-void
.end method


# virtual methods
.method public TimeOut()V
    .locals 0

    return-void
.end method

.method public onScanState(Ljava/lang/String;IZZII)V
    .locals 11

    .line 1
    move-object v8, p0

    .line 2
    iget-object v0, v8, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 3
    .line 4
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, v8, Lcom/auraudio/music/tools/ScanMusicDialogTool$3;->this$0:Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->access$300(Lcom/auraudio/music/tools/ScanMusicDialogTool;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v9

    .line 17
    new-instance v10, Lcom/auraudio/music/tools/a2;

    .line 18
    .line 19
    move-object v0, v10

    .line 20
    move-object v1, p0

    .line 21
    move v2, p3

    .line 22
    move v3, p4

    .line 23
    move-object v4, p1

    .line 24
    move v5, p2

    .line 25
    move/from16 v6, p5

    .line 26
    .line 27
    move/from16 v7, p6

    .line 28
    .line 29
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/tools/a2;-><init>(Lcom/auraudio/music/tools/ScanMusicDialogTool$3;ZZLjava/lang/String;III)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v9, v10}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
