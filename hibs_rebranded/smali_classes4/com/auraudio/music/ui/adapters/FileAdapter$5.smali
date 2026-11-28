.class Lcom/auraudio/music/ui/adapters/FileAdapter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

.field final synthetic val$mFile:Ljava/io/File;

.field final synthetic val$mpos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;ILjava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const p4, 0x7f13005c

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 p2, 0x1

    .line 33
    const/4 p4, -0x1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 37
    .line 38
    if-eq p1, p4, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 41
    .line 42
    iget-boolean p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string p3, "cue"

    .line 58
    .line 59
    invoke-virtual {p1, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 72
    .line 73
    invoke-virtual {p1, p3, p4, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->AddintoPlaylist(Landroid/content/Context;Ljava/io/File;Z)V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 85
    .line 86
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$400(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_2

    .line 94
    .line 95
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    const/4 p3, 0x0

    .line 102
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_2

    .line 106
    .line 107
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 108
    .line 109
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Ljava/lang/String;

    .line 116
    .line 117
    iget-object p5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 118
    .line 119
    invoke-static {p5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object p5

    .line 123
    invoke-virtual {p5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object p5

    .line 127
    const v0, 0x7f1300b5

    .line 128
    .line 129
    .line 130
    invoke-virtual {p5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p5

    .line 134
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_d

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 141
    .line 142
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 143
    .line 144
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    check-cast p1, Ljava/lang/String;

    .line 149
    .line 150
    iget-object p5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 151
    .line 152
    invoke-static {p5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object p5

    .line 156
    invoke-virtual {p5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object p5

    .line 160
    const v0, 0x7f1300b6

    .line 161
    .line 162
    .line 163
    invoke-virtual {p5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p5

    .line 167
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_4

    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 176
    .line 177
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 178
    .line 179
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Ljava/lang/String;

    .line 184
    .line 185
    iget-object p5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 186
    .line 187
    invoke-static {p5}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object p5

    .line 191
    invoke-virtual {p5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 192
    .line 193
    .line 194
    move-result-object p5

    .line 195
    const v0, 0x7f1301de

    .line 196
    .line 197
    .line 198
    invoke-virtual {p5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p5

    .line 202
    invoke-virtual {p1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result p1

    .line 206
    if-eqz p1, :cond_6

    .line 207
    .line 208
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 209
    .line 210
    iget-boolean p3, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 211
    .line 212
    if-eqz p3, :cond_5

    .line 213
    .line 214
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 215
    .line 216
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-nez p1, :cond_5

    .line 221
    .line 222
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 223
    .line 224
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    const p2, 0x7f1305e7

    .line 229
    .line 230
    .line 231
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 232
    .line 233
    .line 234
    goto/16 :goto_2

    .line 235
    .line 236
    :cond_5
    new-instance p1, LP6/A;

    .line 237
    .line 238
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 239
    .line 240
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 241
    .line 242
    .line 243
    move-result-object p3

    .line 244
    const p4, 0x7f140154

    .line 245
    .line 246
    .line 247
    invoke-direct {p1, p3, p4}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 251
    .line 252
    .line 253
    iget-object p2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 254
    .line 255
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 256
    .line 257
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 258
    .line 259
    .line 260
    move-result-object p3

    .line 261
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 262
    .line 263
    invoke-static {p4}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object p4

    .line 267
    const/high16 p5, 0x41700000    # 15.0f

    .line 268
    .line 269
    invoke-static {p4, p5}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 270
    .line 271
    .line 272
    move-result p4

    .line 273
    int-to-float p4, p4

    .line 274
    invoke-static {p3, p4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->px2dip(Landroid/content/Context;F)I

    .line 275
    .line 276
    .line 277
    move-result p3

    .line 278
    int-to-float p3, p3

    .line 279
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 280
    .line 281
    .line 282
    iget-object p2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 283
    .line 284
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 285
    .line 286
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$500(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/res/Resources;

    .line 287
    .line 288
    .line 289
    move-result-object p3

    .line 290
    const p4, 0x7f130263

    .line 291
    .line 292
    .line 293
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object p3

    .line 297
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 298
    .line 299
    .line 300
    iget-object p2, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 301
    .line 302
    new-instance p3, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;

    .line 303
    .line 304
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$5$1;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$5;LP6/A;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 308
    .line 309
    .line 310
    iget-object p2, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 311
    .line 312
    new-instance p3, Lcom/auraudio/music/ui/adapters/FileAdapter$5$2;

    .line 313
    .line 314
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$5$2;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter$5;LP6/A;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1}, LP6/A;->show()V

    .line 321
    .line 322
    .line 323
    goto/16 :goto_2

    .line 324
    .line 325
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 326
    .line 327
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 328
    .line 329
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    check-cast p1, Ljava/lang/String;

    .line 334
    .line 335
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 336
    .line 337
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    const p5, 0x7f1301b1

    .line 346
    .line 347
    .line 348
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p2

    .line 352
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    if-eqz p1, :cond_7

    .line 357
    .line 358
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 359
    .line 360
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$900(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/util/List;

    .line 361
    .line 362
    .line 363
    move-result-object p2

    .line 364
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$802(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/util/List;)Ljava/util/List;

    .line 365
    .line 366
    .line 367
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 368
    .line 369
    iget p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_COPY:I

    .line 370
    .line 371
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1002(Lcom/auraudio/music/ui/adapters/FileAdapter;I)I

    .line 372
    .line 373
    .line 374
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 375
    .line 376
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 377
    .line 378
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1100(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)V

    .line 379
    .line 380
    .line 381
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 382
    .line 383
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 384
    .line 385
    .line 386
    goto/16 :goto_2

    .line 387
    .line 388
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 389
    .line 390
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 391
    .line 392
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    check-cast p1, Ljava/lang/String;

    .line 397
    .line 398
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 399
    .line 400
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 401
    .line 402
    .line 403
    move-result-object p2

    .line 404
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 405
    .line 406
    .line 407
    move-result-object p2

    .line 408
    const p5, 0x7f1301cd

    .line 409
    .line 410
    .line 411
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object p2

    .line 415
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result p1

    .line 419
    if-eqz p1, :cond_8

    .line 420
    .line 421
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 422
    .line 423
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$900(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/util/List;

    .line 424
    .line 425
    .line 426
    move-result-object p2

    .line 427
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$802(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/util/List;)Ljava/util/List;

    .line 428
    .line 429
    .line 430
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 431
    .line 432
    iget p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_CUT:I

    .line 433
    .line 434
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1002(Lcom/auraudio/music/ui/adapters/FileAdapter;I)I

    .line 435
    .line 436
    .line 437
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 438
    .line 439
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 440
    .line 441
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1100(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)V

    .line 442
    .line 443
    .line 444
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 445
    .line 446
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 447
    .line 448
    .line 449
    goto/16 :goto_2

    .line 450
    .line 451
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 452
    .line 453
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 454
    .line 455
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object p1

    .line 459
    check-cast p1, Ljava/lang/String;

    .line 460
    .line 461
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 462
    .line 463
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 464
    .line 465
    .line 466
    move-result-object p2

    .line 467
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 468
    .line 469
    .line 470
    move-result-object p2

    .line 471
    const p5, 0x7f13058c

    .line 472
    .line 473
    .line 474
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object p2

    .line 478
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result p1

    .line 482
    if-eqz p1, :cond_9

    .line 483
    .line 484
    iget p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 485
    .line 486
    if-eq p1, p4, :cond_f

    .line 487
    .line 488
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 489
    .line 490
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 491
    .line 492
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1200(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)V

    .line 493
    .line 494
    .line 495
    goto/16 :goto_2

    .line 496
    .line 497
    :cond_9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 498
    .line 499
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 500
    .line 501
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object p1

    .line 505
    check-cast p1, Ljava/lang/String;

    .line 506
    .line 507
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 508
    .line 509
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 514
    .line 515
    .line 516
    move-result-object p2

    .line 517
    const p5, 0x7f1301c5

    .line 518
    .line 519
    .line 520
    invoke-virtual {p2, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object p2

    .line 524
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result p1

    .line 528
    if-eqz p1, :cond_b

    .line 529
    .line 530
    iget p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mpos:I

    .line 531
    .line 532
    if-eq p1, p4, :cond_a

    .line 533
    .line 534
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 535
    .line 536
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 537
    .line 538
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1300(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)Z

    .line 539
    .line 540
    .line 541
    goto/16 :goto_2

    .line 542
    .line 543
    :cond_a
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 544
    .line 545
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->val$mFile:Ljava/io/File;

    .line 546
    .line 547
    invoke-virtual {p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object p2

    .line 551
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1400(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/lang/String;)Z

    .line 552
    .line 553
    .line 554
    goto/16 :goto_2

    .line 555
    .line 556
    :cond_b
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 557
    .line 558
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 559
    .line 560
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object p1

    .line 564
    check-cast p1, Ljava/lang/String;

    .line 565
    .line 566
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 567
    .line 568
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 569
    .line 570
    .line 571
    move-result-object p2

    .line 572
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 573
    .line 574
    .line 575
    move-result-object p2

    .line 576
    const p4, 0x7f1304c4

    .line 577
    .line 578
    .line 579
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object p2

    .line 583
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result p1

    .line 587
    if-eqz p1, :cond_c

    .line 588
    .line 589
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 590
    .line 591
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1500(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    .line 592
    .line 593
    .line 594
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 595
    .line 596
    iget p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_NORMAL:I

    .line 597
    .line 598
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1002(Lcom/auraudio/music/ui/adapters/FileAdapter;I)I

    .line 599
    .line 600
    .line 601
    goto :goto_2

    .line 602
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 603
    .line 604
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 605
    .line 606
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object p1

    .line 610
    check-cast p1, Ljava/lang/String;

    .line 611
    .line 612
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 613
    .line 614
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 615
    .line 616
    .line 617
    move-result-object p2

    .line 618
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 619
    .line 620
    .line 621
    move-result-object p2

    .line 622
    const p3, 0x7f130631

    .line 623
    .line 624
    .line 625
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object p2

    .line 629
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result p1

    .line 633
    if-eqz p1, :cond_f

    .line 634
    .line 635
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 636
    .line 637
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 638
    .line 639
    .line 640
    move-result-object p1

    .line 641
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 642
    .line 643
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$400(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 644
    .line 645
    .line 646
    move-result-object p2

    .line 647
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 648
    .line 649
    .line 650
    goto :goto_2

    .line 651
    :cond_d
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 652
    .line 653
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 654
    .line 655
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 656
    .line 657
    .line 658
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 659
    .line 660
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$100(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/view/View;

    .line 661
    .line 662
    .line 663
    move-result-object p1

    .line 664
    if-eqz p1, :cond_e

    .line 665
    .line 666
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 667
    .line 668
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$100(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/view/View;

    .line 669
    .line 670
    .line 671
    move-result-object p1

    .line 672
    const/4 p3, 0x0

    .line 673
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 674
    .line 675
    .line 676
    :cond_e
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 677
    .line 678
    iput-boolean p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 679
    .line 680
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 681
    .line 682
    .line 683
    :cond_f
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$5;->this$0:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 684
    .line 685
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 686
    .line 687
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 688
    .line 689
    .line 690
    return-void
.end method
