.class Lcom/auraudio/music/dingfang/ClassifyActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;->getAlbumListByArtistId(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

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
    .locals 3

    .line 1
    if-nez p1, :cond_5

    .line 2
    .line 3
    new-instance p1, Lcom/google/gson/Gson;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-class v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 15
    .line 16
    invoke-virtual {p1, p2, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$502(Lcom/auraudio/music/dingfang/ClassifyActivity;Lcom/auraudio/music/dingfang/ClassifySingerInfo;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 38
    .line 39
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->filter(Ljava/util/List;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iput-object p2, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 54
    .line 55
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object p2, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 71
    .line 72
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    iget p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->total:I

    .line 77
    .line 78
    iput p2, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->total:I

    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$500(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    const/16 p2, 0xf

    .line 93
    .line 94
    if-ge p1, p2, :cond_0

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 97
    .line 98
    const/4 p2, 0x1

    .line 99
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$202(Lcom/auraudio/music/dingfang/ClassifyActivity;Z)Z

    .line 100
    .line 101
    .line 102
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$700(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ListView;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    const/4 p2, 0x0

    .line 113
    if-nez p1, :cond_3

    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$800(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyListViewAdapter;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ProgressBar;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 134
    .line 135
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-nez p1, :cond_1

    .line 140
    .line 141
    return-void

    .line 142
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 143
    .line 144
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 149
    .line 150
    if-nez p1, :cond_2

    .line 151
    .line 152
    return-void

    .line 153
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 154
    .line 155
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 160
    .line 161
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$902(Lcom/auraudio/music/dingfang/ClassifyActivity;I)I

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 169
    .line 170
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1000(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    .line 171
    .line 172
    .line 173
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 174
    .line 175
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 180
    .line 181
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    if-ge p2, p1, :cond_4

    .line 186
    .line 187
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 188
    .line 189
    new-instance v0, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v1, "classifySingerInfo:::"

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-object v1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 200
    .line 201
    invoke-static {v1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    iget-object v1, v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 206
    .line 207
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    check-cast v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;

    .line 212
    .line 213
    invoke-virtual {v1}, Lcom/auraudio/music/dingfang/ClassifySingerInfo$Songer;->getId()J

    .line 214
    .line 215
    .line 216
    move-result-wide v1

    .line 217
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    add-int/lit8 p2, p2, 0x1

    .line 228
    .line 229
    goto :goto_0

    .line 230
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 231
    .line 232
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1100(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/GridView;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 237
    .line 238
    .line 239
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 240
    .line 241
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1200(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifyActivity$MyGridViewAdapter;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 246
    .line 247
    .line 248
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 249
    .line 250
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/ProgressBar;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    const/16 p2, 0x8

    .line 255
    .line 256
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 257
    .line 258
    .line 259
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 260
    .line 261
    invoke-static {p1}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1300(Lcom/auraudio/music/dingfang/ClassifyActivity;)Landroid/widget/TextView;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    new-instance p2, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 268
    .line 269
    .line 270
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 271
    .line 272
    invoke-static {v0}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$600(Lcom/auraudio/music/dingfang/ClassifyActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->getTotal()I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$3;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 284
    .line 285
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    const v1, 0x7f130065

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 304
    .line 305
    .line 306
    invoke-static {}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1400()Lorg/apache/log4j/Logger;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistListByGroudId Success !!!!!!!!!!!!!!!"

    .line 311
    .line 312
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    goto :goto_1

    .line 316
    :cond_5
    invoke-static {}, Lcom/auraudio/music/dingfang/ClassifyActivity;->access$1400()Lorg/apache/log4j/Logger;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetArtistListByGroudId error !!!!!!!!!!!!!!!"

    .line 321
    .line 322
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :goto_1
    return-void
.end method
