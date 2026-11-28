.class public Lcom/auraudio/music/widget/t$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/widget/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/t;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/widget/t;Lcom/auraudio/music/widget/t$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/widget/t$f;-><init>(Lcom/auraudio/music/widget/t;)V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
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
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 4
    .line 5
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/adapters/SwapItemAdapter;->getItem(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 12
    .line 13
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const/high16 p4, 0x7f130000

    .line 18
    .line 19
    invoke-static {p2, p4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-nez p2, :cond_0

    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const p4, 0x7f13022d

    .line 36
    .line 37
    .line 38
    invoke-static {p2, p4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_1

    .line 47
    .line 48
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 49
    .line 50
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->isLogin()Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_1

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 71
    .line 72
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const p3, 0x7f13037b

    .line 77
    .line 78
    .line 79
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 88
    .line 89
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    const p4, 0x7f130553

    .line 94
    .line 95
    .line 96
    invoke-static {p2, p4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-nez p2, :cond_2

    .line 105
    .line 106
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 107
    .line 108
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const p4, 0x7f130068

    .line 113
    .line 114
    .line 115
    invoke-static {p2, p4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_3

    .line 124
    .line 125
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-nez p1, :cond_8

    .line 134
    .line 135
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_3

    .line 144
    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->i(Lcom/auraudio/music/widget/t;)LC5/d;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    if-eqz p1, :cond_4

    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 156
    .line 157
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->i(Lcom/auraudio/music/widget/t;)LC5/d;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    new-instance p2, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    iget-object p4, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 167
    .line 168
    invoke-static {p4}, Lcom/auraudio/music/widget/t;->j(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object p4

    .line 172
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p4

    .line 176
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string p4, ""

    .line 180
    .line 181
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p1, p2}, LC5/d;->t(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 192
    .line 193
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    if-eqz p1, :cond_5

    .line 198
    .line 199
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 200
    .line 201
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 206
    .line 207
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->j(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    check-cast p2, Ljava/lang/Integer;

    .line 216
    .line 217
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 221
    .line 222
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->k(Lcom/auraudio/music/widget/t;)I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    const/4 p2, 0x1

    .line 227
    if-ne p1, p2, :cond_6

    .line 228
    .line 229
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 234
    .line 235
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveLocalMenuStringListForIntegerList(Ljava/util/List;)V

    .line 240
    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 244
    .line 245
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->k(Lcom/auraudio/music/widget/t;)I

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    const/4 p2, 0x3

    .line 250
    if-ne p1, p2, :cond_7

    .line 251
    .line 252
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 257
    .line 258
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object p2

    .line 262
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveOnlineSrouceMenuStringListForIntegerList(Ljava/util/List;)V

    .line 263
    .line 264
    .line 265
    goto :goto_0

    .line 266
    :cond_7
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 271
    .line 272
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->d(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/MenuListTool;->saveListMenuStringListForIntegerList(Ljava/util/List;)V

    .line 277
    .line 278
    .line 279
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 280
    .line 281
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->l(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-interface {p1, p3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 289
    .line 290
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->j(Lcom/auraudio/music/widget/t;)Ljava/util/List;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-interface {p1, p3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 298
    .line 299
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->h:Lcom/auraudio/music/ui/adapters/SwapItemAdapter;

    .line 300
    .line 301
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_8
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 306
    .line 307
    invoke-static {p1}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    iget-object p2, p0, Lcom/auraudio/music/widget/t$f;->a:Lcom/auraudio/music/widget/t;

    .line 312
    .line 313
    invoke-static {p2}, Lcom/auraudio/music/widget/t;->h(Lcom/auraudio/music/widget/t;)Landroid/content/Context;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    const p3, 0x7f130309

    .line 318
    .line 319
    .line 320
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p2

    .line 324
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    return-void
.end method
