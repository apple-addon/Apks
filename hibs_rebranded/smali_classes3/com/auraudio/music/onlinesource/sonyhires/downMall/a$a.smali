.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->w(Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->a:I

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->j(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 35
    .line 36
    const-string v2, "not_download"

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->g:Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->h:Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 68
    .line 69
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 70
    .line 71
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->j(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const v5, 0x7f130105

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-object v4, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 90
    .line 91
    const v5, 0x7f0804e5

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v4, v5}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 95
    .line 96
    .line 97
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 98
    .line 99
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    goto/16 :goto_0

    .line 103
    .line 104
    :cond_2
    const-string v0, "wait_download"

    .line 105
    .line 106
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/4 v5, 0x4

    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 116
    .line 117
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->g:Landroid/widget/TextView;

    .line 121
    .line 122
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->h:Landroid/widget/TextView;

    .line 131
    .line 132
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object v4, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 140
    .line 141
    const v6, 0x7f0804a8

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v4, v6}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 145
    .line 146
    .line 147
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 148
    .line 149
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 150
    .line 151
    invoke-static {v4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->k(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    const v6, 0x7f130107

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 166
    .line 167
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_3
    const-string v0, "downloading"

    .line 172
    .line 173
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 182
    .line 183
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->h:Landroid/widget/TextView;

    .line 187
    .line 188
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 192
    .line 193
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->g:Landroid/widget/TextView;

    .line 197
    .line 198
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 199
    .line 200
    .line 201
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 202
    .line 203
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_4
    const-string v0, "downloaded"

    .line 208
    .line 209
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->b:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_5

    .line 216
    .line 217
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 218
    .line 219
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 220
    .line 221
    .line 222
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    iget-object v6, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 227
    .line 228
    const v7, 0x7f0804e6

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v6, v7}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 232
    .line 233
    .line 234
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->e:Landroid/widget/ImageView;

    .line 235
    .line 236
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 237
    .line 238
    invoke-static {v6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->l(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Landroid/content/Context;

    .line 239
    .line 240
    .line 241
    move-result-object v6

    .line 242
    const v7, 0x7f130108

    .line 243
    .line 244
    .line 245
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    invoke-virtual {v0, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->h:Landroid/widget/TextView;

    .line 253
    .line 254
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 258
    .line 259
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 260
    .line 261
    .line 262
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->g:Landroid/widget/TextView;

    .line 263
    .line 264
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 265
    .line 266
    .line 267
    iget-object v0, v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$e;->d:Landroid/widget/CheckBox;

    .line 268
    .line 269
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 270
    .line 271
    .line 272
    :cond_5
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 273
    .line 274
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->c(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Ljava/util/Map;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    :cond_6
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_7

    .line 291
    .line 292
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    check-cast v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;

    .line 297
    .line 298
    invoke-virtual {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$d;->d()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_6

    .line 307
    .line 308
    const/4 v1, 0x1

    .line 309
    const/4 v3, 0x1

    .line 310
    goto :goto_1

    .line 311
    :cond_7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 312
    .line 313
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    if-eqz v0, :cond_8

    .line 318
    .line 319
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$a;->c:Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;

    .line 320
    .line 321
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;->m(Lcom/auraudio/music/onlinesource/sonyhires/downMall/a;)Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-interface {v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/a$g;->b(Z)V

    .line 326
    .line 327
    .line 328
    :cond_8
    return-void
.end method
