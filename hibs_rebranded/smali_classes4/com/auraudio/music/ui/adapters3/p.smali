.class public Lcom/auraudio/music/ui/adapters3/p;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters3/p$b;,
        Lcom/auraudio/music/ui/adapters3/p$c;,
        Lcom/auraudio/music/ui/adapters3/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "Landroid/view/View$OnLongClickListener;"
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/ui/adapters3/p$b;

.field public c:Lcom/auraudio/music/ui/adapters3/p$c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH4/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method

.method private adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 20
    .line 21
    const/high16 v2, 0x42280000    # 42.0f

    .line 22
    .line 23
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sub-int/2addr p1, v1

    .line 28
    div-int/lit8 p1, p1, 0x3

    .line 29
    .line 30
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 31
    .line 32
    iput p1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method


# virtual methods
.method public final c(Lcom/auraudio/music/ui/adapters3/p$a;LH4/t;)V
    .locals 4

    .line 1
    iget v0, p2, LH4/t;->b:I

    .line 2
    .line 3
    const v1, 0x7f13016c

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0804a1

    .line 7
    .line 8
    .line 9
    const v3, 0x7f0804a2

    .line 10
    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    :pswitch_0
    goto/16 :goto_1

    .line 16
    .line 17
    :pswitch_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p2, v0, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    const v0, 0x7f130349

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_1

    .line 49
    .line 50
    :pswitch_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 59
    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const p2, 0x7f130070

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :pswitch_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const-string p2, "Jellyfin"

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_1

    .line 94
    .line 95
    :pswitch_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string p2, "Emby"

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :pswitch_5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 126
    .line 127
    .line 128
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string p2, "Navidrome"

    .line 133
    .line 134
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :pswitch_6
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 148
    .line 149
    .line 150
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    const p2, 0x7f13068b

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :pswitch_7
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 171
    .line 172
    .line 173
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :pswitch_8
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    const v1, 0x7f0804a5

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 194
    .line 195
    .line 196
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    const-string p2, "WebDAV"

    .line 201
    .line 202
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_1

    .line 206
    .line 207
    :pswitch_9
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 216
    .line 217
    .line 218
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    const p2, 0x7f13016e

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_1

    .line 229
    .line 230
    :pswitch_a
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-virtual {p2, v0, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 239
    .line 240
    .line 241
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_1

    .line 249
    .line 250
    :pswitch_b
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    const v2, 0x7f0804a3

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 262
    .line 263
    .line 264
    iget-object p2, p2, LH4/t;->a:Ljava/lang/String;

    .line 265
    .line 266
    if-eqz p2, :cond_0

    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 270
    .line 271
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    const v0, 0x7f130737

    .line 276
    .line 277
    .line 278
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    :goto_0
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_1

    .line 290
    .line 291
    :pswitch_c
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 300
    .line 301
    .line 302
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    iget-object p2, p2, LH4/t;->a:Ljava/lang/String;

    .line 307
    .line 308
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 309
    .line 310
    .line 311
    goto :goto_1

    .line 312
    :pswitch_d
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    const v1, 0x7f08049e

    .line 321
    .line 322
    .line 323
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 324
    .line 325
    .line 326
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    const p2, 0x7f130044

    .line 331
    .line 332
    .line 333
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 334
    .line 335
    .line 336
    goto :goto_1

    .line 337
    :pswitch_e
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {p2, v0, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 346
    .line 347
    .line 348
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 349
    .line 350
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    const v0, 0x7f130203

    .line 355
    .line 356
    .line 357
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object p2

    .line 361
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 366
    .line 367
    .line 368
    goto :goto_1

    .line 369
    :pswitch_f
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    const v1, 0x7f0804a0

    .line 378
    .line 379
    .line 380
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 381
    .line 382
    .line 383
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    const p2, 0x7f13022d

    .line 388
    .line 389
    .line 390
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 391
    .line 392
    .line 393
    goto :goto_1

    .line 394
    :pswitch_10
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    const v1, 0x7f08049f

    .line 403
    .line 404
    .line 405
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 406
    .line 407
    .line 408
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->e(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/TextView;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    const/high16 p2, 0x7f130000

    .line 413
    .line 414
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(I)V

    .line 415
    .line 416
    .line 417
    :goto_1
    return-void

    .line 418
    nop

    .line 419
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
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
    .end packed-switch
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/p;->d:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/ui/adapters3/p$a;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->b(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/p;->d:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, LH4/t;

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/adapters3/p;->c(Lcom/auraudio/music/ui/adapters3/p$a;LH4/t;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->c(Lcom/auraudio/music/ui/adapters3/p$a;)Landroid/widget/RelativeLayout;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters3/p$a;->d(Lcom/auraudio/music/ui/adapters3/p$a;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters3/p;->adjustItemHeight(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/p;->b:Lcom/auraudio/music/ui/adapters3/p$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/p$b;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01c3

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    new-instance p2, Lcom/auraudio/music/ui/adapters3/p$a;

    .line 35
    .line 36
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters3/p$a;-><init>(Lcom/auraudio/music/ui/adapters3/p;Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    return-object p2
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/p;->c:Lcom/auraudio/music/ui/adapters3/p$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/p$c;->onItemLongClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public setData(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LH4/t;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/p$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->b:Lcom/auraudio/music/ui/adapters3/p$b;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/p$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/p;->c:Lcom/auraudio/music/ui/adapters3/p$c;

    .line 2
    .line 3
    return-void
.end method
