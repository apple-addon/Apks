.class Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/ScanFileAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CheckBoxclicklistener"
.end annotation


# instance fields
.field private holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

.field private position:I

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;ILcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 4
    .line 5
    const v1, 0x7f0804c4

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setButtonDrawable(I)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_6

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {p1, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 34
    .line 35
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 36
    .line 37
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 38
    .line 39
    aget-object p1, p1, v2

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 46
    .line 47
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-ge p1, v2, :cond_1

    .line 54
    .line 55
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 56
    .line 57
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Ljava/lang/String;

    .line 64
    .line 65
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 66
    .line 67
    iget-object v3, v3, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 68
    .line 69
    iget v4, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 70
    .line 71
    aget-object v3, v3, v4

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_0

    .line 82
    .line 83
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 84
    .line 85
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v2, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    add-int/lit8 p1, p1, -0x1

    .line 91
    .line 92
    :cond_0
    add-int/2addr p1, v1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 95
    .line 96
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->access$008(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 100
    .line 101
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->access$000(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 106
    .line 107
    iget-object v3, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 108
    .line 109
    array-length v4, v3

    .line 110
    if-ne p1, v4, :cond_5

    .line 111
    .line 112
    iget p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 113
    .line 114
    aget-object p1, v3, p1

    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string v2, "/storage"

    .line 121
    .line 122
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_4

    .line 127
    .line 128
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 129
    .line 130
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-ge v0, p1, :cond_3

    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 139
    .line 140
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 141
    .line 142
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Ljava/lang/String;

    .line 147
    .line 148
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 149
    .line 150
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 151
    .line 152
    iget v3, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 153
    .line 154
    aget-object v2, v2, v3

    .line 155
    .line 156
    invoke-virtual {v2}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {p1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_2

    .line 165
    .line 166
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 167
    .line 168
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 169
    .line 170
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    add-int/lit8 v0, v0, -0x1

    .line 174
    .line 175
    :cond_2
    add-int/2addr v0, v1

    .line 176
    goto :goto_1

    .line 177
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 178
    .line 179
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 180
    .line 181
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 182
    .line 183
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 184
    .line 185
    aget-object p1, p1, v2

    .line 186
    .line 187
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 195
    .line 196
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 197
    .line 198
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 199
    .line 200
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 201
    .line 202
    aget-object p1, p1, v2

    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 213
    .line 214
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 215
    .line 216
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 217
    .line 218
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 219
    .line 220
    aget-object p1, p1, v2

    .line 221
    .line 222
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 230
    .line 231
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 232
    .line 233
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 234
    .line 235
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 236
    .line 237
    aget-object p1, p1, v2

    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 247
    .line 248
    iput-boolean v1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 249
    .line 250
    goto/16 :goto_4

    .line 251
    .line 252
    :cond_5
    iget-object p1, v2, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 253
    .line 254
    iget v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 255
    .line 256
    aget-object v0, v3, v0

    .line 257
    .line 258
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 266
    .line 267
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 268
    .line 269
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 270
    .line 271
    iget v1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 272
    .line 273
    aget-object p1, p1, v1

    .line 274
    .line 275
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    goto :goto_4

    .line 283
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->holder:Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;

    .line 284
    .line 285
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$ViewHolder;->cb:Landroid/widget/CheckBox;

    .line 286
    .line 287
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 288
    .line 289
    .line 290
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 291
    .line 292
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->access$010(Lcom/auraudio/music/ui/adapters/ScanFileAdapter;)I

    .line 293
    .line 294
    .line 295
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 296
    .line 297
    iget-boolean v1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 298
    .line 299
    if-eqz v1, :cond_8

    .line 300
    .line 301
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 302
    .line 303
    array-length v1, p1

    .line 304
    const/4 v2, 0x0

    .line 305
    :goto_3
    if-ge v2, v1, :cond_7

    .line 306
    .line 307
    aget-object v3, p1, v2

    .line 308
    .line 309
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 310
    .line 311
    iget-object v4, v4, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 312
    .line 313
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v5

    .line 317
    invoke-interface {v4, v5}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 321
    .line 322
    iget-object v4, v4, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 323
    .line 324
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    add-int/lit8 v2, v2, 0x1

    .line 332
    .line 333
    goto :goto_3

    .line 334
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 335
    .line 336
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 337
    .line 338
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 339
    .line 340
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 341
    .line 342
    aget-object p1, p1, v2

    .line 343
    .line 344
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 352
    .line 353
    iget-object v1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 354
    .line 355
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 356
    .line 357
    iget v2, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 358
    .line 359
    aget-object p1, p1, v2

    .line 360
    .line 361
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object p1

    .line 365
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 369
    .line 370
    iput-boolean v0, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->ischekck:Z

    .line 371
    .line 372
    goto :goto_4

    .line 373
    :cond_8
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->filelist:[Ljava/io/File;

    .line 374
    .line 375
    iget v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->position:I

    .line 376
    .line 377
    aget-object p1, p1, v0

    .line 378
    .line 379
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter$CheckBoxclicklistener;->this$0:Lcom/auraudio/music/ui/adapters/ScanFileAdapter;

    .line 384
    .line 385
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/ScanFileAdapter;->list:Ljava/util/List;

    .line 386
    .line 387
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    :goto_4
    return-void
.end method
