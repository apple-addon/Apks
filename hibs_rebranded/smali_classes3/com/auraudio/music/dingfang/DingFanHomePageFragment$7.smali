.class Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->getIndexNetData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 11

    .line 1
    const-string v0, "#########################################################"

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$800()Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "code = "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v3, ", data="

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ProgressBar;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const/16 v2, 0x8

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    if-nez p1, :cond_9

    .line 52
    .line 53
    instance-of p1, p2, Lorg/json/JSONObject;

    .line 54
    .line 55
    if-nez p1, :cond_0

    .line 56
    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    invoke-static {p1, v3}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1102(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 63
    .line 64
    .line 65
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 66
    .line 67
    new-instance v3, Lcom/auraudio/music/online/df/IndexInfo;

    .line 68
    .line 69
    check-cast p2, Lorg/json/JSONObject;

    .line 70
    .line 71
    invoke-direct {v3, p2}, Lcom/auraudio/music/online/df/IndexInfo;-><init>(Lorg/json/JSONObject;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1, v3}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1102(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 80
    .line 81
    .line 82
    new-instance p1, Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 88
    .line 89
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    const/4 v3, 0x0

    .line 108
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_5

    .line 113
    .line 114
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    check-cast v4, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 119
    .line 120
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    const-string v6, "album"

    .line 125
    .line 126
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_4

    .line 131
    .line 132
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->albumName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    const-string v6, "DTS"

    .line 137
    .line 138
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-nez v5, :cond_4

    .line 143
    .line 144
    const/4 v5, 0x0

    .line 145
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    if-ge v5, v6, :cond_3

    .line 150
    .line 151
    invoke-virtual {v4}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 152
    .line 153
    .line 154
    move-result-wide v6

    .line 155
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    check-cast v8, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 160
    .line 161
    invoke-virtual {v8}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 162
    .line 163
    .line 164
    move-result-wide v8

    .line 165
    cmp-long v10, v6, v8

    .line 166
    .line 167
    if-nez v10, :cond_2

    .line 168
    .line 169
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :catch_0
    move-exception p1

    .line 177
    goto :goto_3

    .line 178
    :cond_2
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_3
    invoke-interface {p1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 185
    .line 186
    :cond_4
    const/4 v4, 0x2

    .line 187
    if-le v3, v4, :cond_1

    .line 188
    .line 189
    :cond_5
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 190
    .line 191
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    const/4 p2, 0x0

    .line 195
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-ge p2, v3, :cond_6

    .line 200
    .line 201
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 202
    .line 203
    new-instance v4, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v5, "# tag-n debug 9-26 mBeautyPagerAdapter setContentData "

    .line 209
    .line 210
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    check-cast v5, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 218
    .line 219
    invoke-virtual {v5}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->albumName()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    add-int/lit8 p2, p2, 0x1

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_6
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 237
    .line 238
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 242
    .line 243
    invoke-static {p2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1400(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    invoke-virtual {p2, p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$BeautyPagerAdapter;->setContentData(Ljava/util/List;)V

    .line 248
    .line 249
    .line 250
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 251
    .line 252
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ListView;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 257
    .line 258
    .line 259
    move-result p1

    .line 260
    if-ne p1, v2, :cond_7

    .line 261
    .line 262
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 263
    .line 264
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ListView;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 272
    .line 273
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 281
    .line 282
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1500(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 287
    .line 288
    .line 289
    goto :goto_4

    .line 290
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    :cond_7
    :goto_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 294
    .line 295
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1100(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    if-eqz p1, :cond_8

    .line 300
    .line 301
    invoke-static {}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$800()Lorg/apache/log4j/Logger;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testIndex Success !!!!!!!!!!!!!!!"

    .line 306
    .line 307
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_8
    invoke-static {}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$800()Lorg/apache/log4j/Logger;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testIndex Failed !!!!!!!!!!!!!!!"

    .line 316
    .line 317
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :goto_5
    return-void

    .line 321
    :cond_9
    :goto_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 322
    .line 323
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$900(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Z

    .line 324
    .line 325
    .line 326
    move-result p1

    .line 327
    if-eqz p1, :cond_a

    .line 328
    .line 329
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 330
    .line 331
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1000(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/ListView;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 336
    .line 337
    .line 338
    iget-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$7;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 339
    .line 340
    invoke-static {p1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$200(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/widget/RelativeLayout;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 345
    .line 346
    .line 347
    :cond_a
    return-void
.end method
