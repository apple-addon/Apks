.class Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DingFanHomePageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "myOnClickListener"
.end annotation


# instance fields
.field private intent:Landroid/content/Intent;

.field private position:I

.field sliderContentList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->position:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0620

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eq p1, v0, :cond_3

    .line 10
    .line 11
    const-string v0, "musiclist"

    .line 12
    .line 13
    const-string v2, "album"

    .line 14
    .line 15
    packed-switch p1, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 v1, 0x2

    .line 27
    if-le p1, v1, :cond_6

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_6

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 71
    .line 72
    .line 73
    move-result-wide v1

    .line 74
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$3000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_1

    .line 78
    .line 79
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-le p1, v1, :cond_6

    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 88
    .line 89
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_1

    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_1

    .line 115
    .line 116
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_6

    .line 125
    .line 126
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 127
    .line 128
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 129
    .line 130
    .line 131
    move-result-wide v1

    .line 132
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$3000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 133
    .line 134
    .line 135
    goto/16 :goto_1

    .line 136
    .line 137
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 138
    .line 139
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-lez p1, :cond_6

    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->sliderContentList:Ljava/util/List;

    .line 146
    .line 147
    const/4 v1, 0x0

    .line 148
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_2

    .line 163
    .line 164
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 167
    .line 168
    .line 169
    move-result-wide v1

    .line 170
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_6

    .line 184
    .line 185
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 188
    .line 189
    .line 190
    move-result-wide v1

    .line 191
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$3000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;J)V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_1

    .line 195
    .line 196
    :cond_3
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    if-nez p1, :cond_7

    .line 205
    .line 206
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_7

    .line 215
    .line 216
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 217
    .line 218
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-eqz p1, :cond_4

    .line 227
    .line 228
    goto/16 :goto_2

    .line 229
    .line 230
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 231
    .line 232
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    iget v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->position:I

    .line 237
    .line 238
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->moretype()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    const-string v2, "Musiclist"

    .line 249
    .line 250
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    if-eqz v0, :cond_5

    .line 255
    .line 256
    new-instance v0, Landroid/content/Intent;

    .line 257
    .line 258
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 259
    .line 260
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$3100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    const-class v3, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 265
    .line 266
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 267
    .line 268
    .line 269
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->intent:Landroid/content/Intent;

    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_5
    new-instance v0, Landroid/content/Intent;

    .line 273
    .line 274
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 275
    .line 276
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$3200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    const-class v3, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 281
    .line 282
    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 283
    .line 284
    .line 285
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->intent:Landroid/content/Intent;

    .line 286
    .line 287
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->intent:Landroid/content/Intent;

    .line 288
    .line 289
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 290
    .line 291
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    iget v3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->position:I

    .line 296
    .line 297
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    check-cast v2, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 302
    .line 303
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuid()I

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    const-string v3, "menuid"

    .line 308
    .line 309
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 310
    .line 311
    .line 312
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->intent:Landroid/content/Intent;

    .line 313
    .line 314
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 315
    .line 316
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    iget v3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->position:I

    .line 321
    .line 322
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    check-cast v2, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 327
    .line 328
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    const-string v3, "artisttype"

    .line 333
    .line 334
    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 335
    .line 336
    .line 337
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 338
    .line 339
    iget-object v2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->intent:Landroid/content/Intent;

    .line 340
    .line 341
    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 342
    .line 343
    .line 344
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    invoke-virtual {v0, p1, v1, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 353
    .line 354
    .line 355
    :cond_6
    :goto_1
    return-void

    .line 356
    :cond_7
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 357
    .line 358
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    const v0, 0x7f130309

    .line 363
    .line 364
    .line 365
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :pswitch_data_0
    .packed-switch 0x7f0a0608
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
