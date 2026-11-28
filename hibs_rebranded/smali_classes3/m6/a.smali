.class public Lm6/a;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/a$a;,
        Lm6/a$c;,
        Lm6/a$b;
    }
.end annotation


# instance fields
.field public a:Lm6/a$b;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp6/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:Landroid/content/Context;

.field public d:Lm6/a$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lm6/a;->b:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lm6/a;->c:Landroid/content/Context;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lm6/a;)Lm6/a$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/a;->d:Lm6/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lm6/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/a;->c:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const v0, 0x7f080491

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final d(Lm6/a$c;Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm6/a$c;",
            "Ljava/util/List<",
            "Lp6/b;",
            ">;I)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lm6/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3}, Lm6/a$b;-><init>(Lm6/a;Ljava/util/List;I)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lm6/a;->a:Lm6/a$b;

    .line 7
    .line 8
    iget-object p2, p1, Lm6/a$c;->k:Landroid/widget/LinearLayout;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p1, Lm6/a$c;->l:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    iget-object p3, p0, Lm6/a;->a:Lm6/a$b;

    .line 16
    .line 17
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p1, Lm6/a$c;->m:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    iget-object p3, p0, Lm6/a;->a:Lm6/a$b;

    .line 23
    .line 24
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p1, Lm6/a$c;->o:Landroid/widget/RelativeLayout;

    .line 28
    .line 29
    iget-object p2, p0, Lm6/a;->a:Lm6/a$b;

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public e(Lm6/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/a;->d:Lm6/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lm6/a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lm6/a;->b:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/a;->b:Ljava/util/List;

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
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object v2, v0, Lm6/a;->c:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const v3, 0x7f0d02e0

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    new-instance v3, Lm6/a$c;

    .line 22
    .line 23
    invoke-direct {v3, v0}, Lm6/a$c;-><init>(Lm6/a;)V

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0a0622

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Landroid/widget/TextView;

    .line 34
    .line 35
    const v5, 0x7f0a060e

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Landroid/widget/TextView;

    .line 43
    .line 44
    const v6, 0x7f0a060f

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, Landroid/widget/TextView;

    .line 52
    .line 53
    const v7, 0x7f0a0610

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    check-cast v7, Landroid/widget/TextView;

    .line 61
    .line 62
    const v8, 0x7f0a0614

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    check-cast v8, Landroid/widget/TextView;

    .line 70
    .line 71
    const v9, 0x7f0a0615

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    check-cast v9, Landroid/widget/TextView;

    .line 79
    .line 80
    const v10, 0x7f0a0616

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    check-cast v10, Landroid/widget/TextView;

    .line 88
    .line 89
    const v11, 0x7f0a061a

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    check-cast v11, Landroid/widget/ImageView;

    .line 97
    .line 98
    const v12, 0x7f0a061b

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    check-cast v12, Landroid/widget/ImageView;

    .line 106
    .line 107
    const v13, 0x7f0a061c

    .line 108
    .line 109
    .line 110
    invoke-virtual {v2, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v13

    .line 114
    check-cast v13, Landroid/widget/ImageView;

    .line 115
    .line 116
    const v14, 0x7f0a0608

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    check-cast v14, Landroid/widget/LinearLayout;

    .line 124
    .line 125
    const v15, 0x7f0a0609

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v15

    .line 132
    check-cast v15, Landroid/widget/LinearLayout;

    .line 133
    .line 134
    const v1, 0x7f0a060a

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    check-cast v1, Landroid/widget/LinearLayout;

    .line 142
    .line 143
    const v0, 0x7f0a0620

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 151
    .line 152
    iput-object v4, v3, Lm6/a$c;->a:Landroid/widget/TextView;

    .line 153
    .line 154
    iput-object v5, v3, Lm6/a$c;->b:Landroid/widget/TextView;

    .line 155
    .line 156
    iput-object v6, v3, Lm6/a$c;->c:Landroid/widget/TextView;

    .line 157
    .line 158
    iput-object v7, v3, Lm6/a$c;->d:Landroid/widget/TextView;

    .line 159
    .line 160
    iput-object v11, v3, Lm6/a$c;->h:Landroid/widget/ImageView;

    .line 161
    .line 162
    iput-object v12, v3, Lm6/a$c;->i:Landroid/widget/ImageView;

    .line 163
    .line 164
    iput-object v13, v3, Lm6/a$c;->j:Landroid/widget/ImageView;

    .line 165
    .line 166
    iput-object v8, v3, Lm6/a$c;->e:Landroid/widget/TextView;

    .line 167
    .line 168
    iput-object v9, v3, Lm6/a$c;->f:Landroid/widget/TextView;

    .line 169
    .line 170
    iput-object v10, v3, Lm6/a$c;->g:Landroid/widget/TextView;

    .line 171
    .line 172
    iput-object v14, v3, Lm6/a$c;->k:Landroid/widget/LinearLayout;

    .line 173
    .line 174
    iput-object v15, v3, Lm6/a$c;->l:Landroid/widget/LinearLayout;

    .line 175
    .line 176
    iput-object v1, v3, Lm6/a$c;->m:Landroid/widget/LinearLayout;

    .line 177
    .line 178
    iput-object v0, v3, Lm6/a$c;->o:Landroid/widget/RelativeLayout;

    .line 179
    .line 180
    const v0, 0x7f0a0602

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    check-cast v0, Landroid/widget/ImageView;

    .line 188
    .line 189
    iput-object v0, v3, Lm6/a$c;->n:Landroid/widget/ImageView;

    .line 190
    .line 191
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    move-object/from16 v0, p0

    .line 195
    .line 196
    goto :goto_0

    .line 197
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    move-object v3, v0

    .line 202
    check-cast v3, Lm6/a$c;

    .line 203
    .line 204
    move-object/from16 v0, p0

    .line 205
    .line 206
    move-object/from16 v2, p2

    .line 207
    .line 208
    :goto_0
    iget-object v1, v0, Lm6/a;->b:Ljava/util/List;

    .line 209
    .line 210
    if-eqz v1, :cond_8

    .line 211
    .line 212
    move/from16 v4, p1

    .line 213
    .line 214
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Lp6/a;

    .line 219
    .line 220
    invoke-virtual {v1}, Lp6/a;->d()Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_8

    .line 229
    .line 230
    iget-object v5, v0, Lm6/a;->b:Ljava/util/List;

    .line 231
    .line 232
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    check-cast v5, Lp6/a;

    .line 237
    .line 238
    invoke-virtual {v5}, Lp6/a;->c()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v5

    .line 242
    const-string v6, "null"

    .line 243
    .line 244
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    const/16 v6, 0x8

    .line 249
    .line 250
    const-string v7, ""

    .line 251
    .line 252
    if-eqz v5, :cond_1

    .line 253
    .line 254
    iget-object v5, v3, Lm6/a$c;->o:Landroid/widget/RelativeLayout;

    .line 255
    .line 256
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 257
    .line 258
    .line 259
    goto :goto_1

    .line 260
    :cond_1
    iget-object v5, v3, Lm6/a$c;->a:Landroid/widget/TextView;

    .line 261
    .line 262
    new-instance v8, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    iget-object v9, v0, Lm6/a;->b:Ljava/util/List;

    .line 268
    .line 269
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v9

    .line 273
    check-cast v9, Lp6/a;

    .line 274
    .line 275
    invoke-virtual {v9}, Lp6/a;->c()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v9

    .line 279
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v8

    .line 289
    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 290
    .line 291
    .line 292
    :goto_1
    iget-object v5, v3, Lm6/a$c;->b:Landroid/widget/TextView;

    .line 293
    .line 294
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 295
    .line 296
    .line 297
    move-result v8

    .line 298
    const/4 v9, 0x0

    .line 299
    if-lez v8, :cond_2

    .line 300
    .line 301
    new-instance v8, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    check-cast v10, Lp6/b;

    .line 311
    .line 312
    invoke-virtual {v10}, Lp6/b;->d()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v8

    .line 326
    goto :goto_2

    .line 327
    :cond_2
    move-object v8, v7

    .line 328
    :goto_2
    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 329
    .line 330
    .line 331
    iget-object v5, v3, Lm6/a$c;->c:Landroid/widget/TextView;

    .line 332
    .line 333
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 334
    .line 335
    .line 336
    move-result v8

    .line 337
    const/4 v10, 0x1

    .line 338
    if-le v8, v10, :cond_3

    .line 339
    .line 340
    new-instance v8, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    check-cast v11, Lp6/b;

    .line 350
    .line 351
    invoke-virtual {v11}, Lp6/b;->d()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v11

    .line 355
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    goto :goto_3

    .line 366
    :cond_3
    move-object v8, v7

    .line 367
    :goto_3
    invoke-virtual {v5, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 368
    .line 369
    .line 370
    iget-object v5, v3, Lm6/a$c;->d:Landroid/widget/TextView;

    .line 371
    .line 372
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 373
    .line 374
    .line 375
    move-result v8

    .line 376
    const/4 v11, 0x2

    .line 377
    if-le v8, v11, :cond_4

    .line 378
    .line 379
    new-instance v8, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 382
    .line 383
    .line 384
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v12

    .line 388
    check-cast v12, Lp6/b;

    .line 389
    .line 390
    invoke-virtual {v12}, Lp6/b;->d()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v7

    .line 404
    :cond_4
    invoke-virtual {v5, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    if-lez v5, :cond_5

    .line 412
    .line 413
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    check-cast v5, Lp6/b;

    .line 418
    .line 419
    invoke-virtual {v5}, Lp6/b;->c()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v5

    .line 423
    iget-object v7, v3, Lm6/a$c;->h:Landroid/widget/ImageView;

    .line 424
    .line 425
    invoke-virtual {v0, v5, v7}, Lm6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 426
    .line 427
    .line 428
    :cond_5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    if-le v5, v10, :cond_6

    .line 433
    .line 434
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    check-cast v5, Lp6/b;

    .line 439
    .line 440
    invoke-virtual {v5}, Lp6/b;->c()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v5

    .line 444
    iget-object v7, v3, Lm6/a$c;->i:Landroid/widget/ImageView;

    .line 445
    .line 446
    invoke-virtual {v0, v5, v7}, Lm6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 447
    .line 448
    .line 449
    :cond_6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 450
    .line 451
    .line 452
    move-result v5

    .line 453
    if-le v5, v11, :cond_7

    .line 454
    .line 455
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v5

    .line 459
    check-cast v5, Lp6/b;

    .line 460
    .line 461
    invoke-virtual {v5}, Lp6/b;->c()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v5

    .line 465
    iget-object v7, v3, Lm6/a$c;->j:Landroid/widget/ImageView;

    .line 466
    .line 467
    invoke-virtual {v0, v5, v7}, Lm6/a;->c(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 468
    .line 469
    .line 470
    :cond_7
    iget-object v5, v3, Lm6/a$c;->e:Landroid/widget/TextView;

    .line 471
    .line 472
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 473
    .line 474
    .line 475
    iget-object v5, v3, Lm6/a$c;->f:Landroid/widget/TextView;

    .line 476
    .line 477
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 478
    .line 479
    .line 480
    iget-object v5, v3, Lm6/a$c;->g:Landroid/widget/TextView;

    .line 481
    .line 482
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v0, v3, v1, v4}, Lm6/a;->d(Lm6/a$c;Ljava/util/List;I)V

    .line 486
    .line 487
    .line 488
    :cond_8
    return-object v2
.end method
