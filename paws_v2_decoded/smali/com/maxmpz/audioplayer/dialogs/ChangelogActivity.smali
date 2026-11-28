.class public final Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"


# instance fields
.field public f:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static К(Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "ChangelogActivity"

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :try_start_0
    invoke-virtual {p1, p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    :try_start_1
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v4, p4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    if-eqz p0, :cond_3

    .line 26
    .line 27
    return v2

    .line 28
    :catchall_0
    move-exception v2

    .line 29
    :try_start_2
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_1
    move-exception v2

    .line 34
    invoke-virtual {v2}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v1, v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    :cond_0
    :try_start_3
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p0, p1, p4, p3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    :try_start_4
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0, p4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 68
    if-eqz p0, :cond_2

    .line 69
    .line 70
    move p5, p1

    .line 71
    :cond_2
    return p5

    .line 72
    :catchall_2
    move-exception p0

    .line 73
    :try_start_5
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catchall_3
    move-exception p0

    .line 78
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-static {v1, p0, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_0
    return p5
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const v0, 0x7f0d0232

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->f:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 37
    .line 38
    .line 39
    const-string v0, "alt_full_content"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "title"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "content"

    .line 50
    .line 51
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->f:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    const-string v0, "ChangelogActivity"

    .line 62
    .line 63
    const-string v1, ""

    .line 64
    .line 65
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 69
    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_a

    .line 13
    .line 14
    :cond_0
    sget-object v0, Lׅ/m91;->J0:[I

    .line 15
    .line 16
    const v2, 0x1010034

    .line 17
    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    invoke-virtual {v1, v7, v0, v2, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v8, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/high16 v3, -0x1000000

    .line 30
    .line 31
    const/4 v9, 0x1

    .line 32
    invoke-virtual {v0, v9, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lׅ/hc1;

    .line 40
    .line 41
    invoke-direct {v0, v1, v3}, Lׅ/hc1;-><init>(Landroid/content/Context;I)V

    .line 42
    .line 43
    .line 44
    iput v2, v0, Lׅ/hc1;->Х:I

    .line 45
    .line 46
    iput v2, v0, Lׅ/hc1;->X:I

    .line 47
    .line 48
    const v2, 0x7f0d026b

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    move-object v10, v2

    .line 56
    check-cast v10, Landroid/widget/TextView;

    .line 57
    .line 58
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v10, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 63
    .line 64
    .line 65
    const v2, 0x7f0d02f4

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    move-object v11, v2

    .line 73
    check-cast v11, Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v11, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const v12, 0x7f0801a0

    .line 91
    .line 92
    .line 93
    const v13, 0x7f0f000b

    .line 94
    .line 95
    .line 96
    const v14, 0x7f0802a3

    .line 97
    .line 98
    .line 99
    if-eqz v2, :cond_3

    .line 100
    .line 101
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    const-string v5, "array"

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    const-string v3, "content"

    .line 109
    .line 110
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->К(Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 111
    .line 112
    .line 113
    move-result v15

    .line 114
    if-eqz v15, :cond_1

    .line 115
    .line 116
    const/16 v16, 0x0

    .line 117
    .line 118
    move-object/from16 v1, p0

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    const-string v5, "string"

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const-string v3, "content"

    .line 125
    .line 126
    move-object/from16 v1, p0

    .line 127
    .line 128
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->К(Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    move/from16 v16, v3

    .line 133
    .line 134
    :goto_0
    if-nez v15, :cond_2

    .line 135
    .line 136
    if-nez v16, :cond_2

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    move v13, v15

    .line 140
    :goto_1
    const-string v3, "alt_full_content"

    .line 141
    .line 142
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    iput-object v3, v1, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->f:Ljava/lang/String;

    .line 147
    .line 148
    const-string v3, "title"

    .line 149
    .line 150
    const-string v5, "string"

    .line 151
    .line 152
    const v6, 0x7f0801a0

    .line 153
    .line 154
    .line 155
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->К(Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    const-string v3, "altButton"

    .line 160
    .line 161
    const-string v5, "string"

    .line 162
    .line 163
    const v6, 0x7f0802a3

    .line 164
    .line 165
    .line 166
    move-object/from16 v1, p0

    .line 167
    .line 168
    invoke-static/range {v1 .. v6}, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->К(Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    move/from16 v2, v16

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_3
    const v6, 0x7f0801a0

    .line 176
    .line 177
    .line 178
    const/4 v2, 0x0

    .line 179
    const v12, 0x7f0801a0

    .line 180
    .line 181
    .line 182
    :goto_2
    const-string v4, ""

    .line 183
    .line 184
    if-eqz v13, :cond_8

    .line 185
    .line 186
    :try_start_0
    invoke-virtual {v1}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v13}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    new-instance v5, Lׅ/dw1;

    .line 198
    .line 199
    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    array-length v6, v2

    .line 203
    const/4 v13, 0x0

    .line 204
    :goto_3
    if-ge v13, v6, :cond_7

    .line 205
    .line 206
    aget-object v15, v2, v13

    .line 207
    .line 208
    if-eqz v9, :cond_5

    .line 209
    .line 210
    const-string v9, ":</b>"

    .line 211
    .line 212
    const/4 v3, 0x6

    .line 213
    invoke-static {v15, v9, v8, v3}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 214
    .line 215
    .line 216
    move-result v9

    .line 217
    if-lez v9, :cond_4

    .line 218
    .line 219
    const/16 v7, 0xc

    .line 220
    .line 221
    if-le v9, v7, :cond_4

    .line 222
    .line 223
    const/16 v7, 0x2d

    .line 224
    .line 225
    invoke-static {v15, v7, v8, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-lez v3, :cond_4

    .line 230
    .line 231
    sub-int v7, v9, v3

    .line 232
    .line 233
    const/4 v8, 0x5

    .line 234
    if-lt v7, v8, :cond_4

    .line 235
    .line 236
    invoke-static {v1}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    add-int/lit8 v3, v3, 0x1

    .line 241
    .line 242
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    invoke-static {v3, v15, v9, v7}, Lkotlin/text/StringsKt;->f(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/CharSequence;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v15

    .line 254
    :cond_4
    const/4 v9, 0x0

    .line 255
    :cond_5
    invoke-static {v15}, Lcom/maxmpz/utils/TUtils;->A(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-eqz v3, :cond_6

    .line 260
    .line 261
    invoke-virtual {v15}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    const/16 v7, 0x3f

    .line 266
    .line 267
    const/4 v8, 0x0

    .line 268
    invoke-static {v1, v3, v7, v0, v8}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual {v5, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :catchall_0
    move-exception v0

    .line 277
    goto :goto_5

    .line 278
    :cond_6
    invoke-virtual {v5, v15}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 279
    .line 280
    .line 281
    :goto_4
    const-string v3, "\n"

    .line 282
    .line 283
    invoke-virtual {v5, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 284
    .line 285
    .line 286
    add-int/lit8 v13, v13, 0x1

    .line 287
    .line 288
    const/4 v7, 0x0

    .line 289
    const/4 v8, 0x0

    .line 290
    goto :goto_3

    .line 291
    :cond_7
    move-object v7, v5

    .line 292
    goto :goto_7

    .line 293
    :goto_5
    const-string v2, "ChangelogActivity"

    .line 294
    .line 295
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 296
    .line 297
    .line 298
    const/4 v7, 0x0

    .line 299
    goto :goto_7

    .line 300
    :cond_8
    if-eqz v2, :cond_9

    .line 301
    .line 302
    invoke-virtual {v1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    goto :goto_6

    .line 307
    :cond_9
    move-object v2, v4

    .line 308
    :goto_6
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 309
    .line 310
    .line 311
    move-result v3

    .line 312
    if-eqz v3, :cond_a

    .line 313
    .line 314
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    const/16 v7, 0x3f

    .line 319
    .line 320
    const/4 v8, 0x0

    .line 321
    invoke-static {v1, v2, v7, v0, v8}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    goto :goto_7

    .line 326
    :cond_a
    move-object v7, v2

    .line 327
    :goto_7
    if-nez v7, :cond_b

    .line 328
    .line 329
    goto :goto_8

    .line 330
    :cond_b
    move-object v4, v7

    .line 331
    :goto_8
    invoke-virtual {v1, v12}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 332
    .line 333
    .line 334
    const/16 v0, 0x8

    .line 335
    .line 336
    invoke-virtual {v11, v0}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v10, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    const v2, 0x7f0d0234

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 350
    .line 351
    const/4 v3, 0x0

    .line 352
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 353
    .line 354
    .line 355
    const v3, 0x7f080001

    .line 356
    .line 357
    .line 358
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 362
    .line 363
    .line 364
    const v2, 0x7f0d0233

    .line 365
    .line 366
    .line 367
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 372
    .line 373
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 374
    .line 375
    .line 376
    const v2, 0x7f0d0232

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    check-cast v2, Lcom/maxmpz/widget/base/FastButton;

    .line 384
    .line 385
    iget-object v3, v1, Lcom/maxmpz/audioplayer/dialogs/ChangelogActivity;->f:Ljava/lang/String;

    .line 386
    .line 387
    if-eqz v3, :cond_d

    .line 388
    .line 389
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 390
    .line 391
    .line 392
    move-result v3

    .line 393
    if-nez v3, :cond_c

    .line 394
    .line 395
    goto :goto_9

    .line 396
    :cond_c
    const/4 v3, 0x0

    .line 397
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v2, v14}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 404
    .line 405
    .line 406
    goto :goto_a

    .line 407
    :cond_d
    :goto_9
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 408
    .line 409
    .line 410
    :goto_a
    return-void
.end method
