.class public Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"


# static fields
.field public static final synthetic g:I


# instance fields
.field public f:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;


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


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const-string v2, "obj"

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    instance-of v3, v0, Landroid/os/Bundle;

    .line 29
    .line 30
    if-eqz v3, :cond_2

    .line 31
    .line 32
    check-cast v0, Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v0, v1

    .line 40
    :cond_2
    :goto_0
    instance-of v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    const-string v4, "dialog_edit_label"

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    check-cast v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 49
    .line 50
    iget-object p1, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 51
    .line 52
    iget-object v2, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const-string v0, "__debug"

    .line 56
    .line 57
    invoke-virtual {p1, v0, v5}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    new-instance v2, Landroid/content/ContentValues;

    .line 64
    .line 65
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance p1, Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v0, "Debug Label"

    .line 74
    .line 75
    invoke-virtual {p1, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const-string v7, "RestLibrary"

    .line 85
    .line 86
    invoke-virtual {v6, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    check-cast v6, Lׅ/bf1;

    .line 91
    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    invoke-virtual {v6}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-virtual {v6}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    new-array v7, v3, [J

    .line 103
    .line 104
    const-wide/16 v8, -0x1

    .line 105
    .line 106
    aput-wide v8, v7, v5

    .line 107
    .line 108
    invoke-direct {v0, v6, v7, v2, p1}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 113
    .line 114
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_5
    move-object p1, v1

    .line 119
    move-object v0, p1

    .line 120
    move-object v2, v0

    .line 121
    :goto_1
    if-eqz v0, :cond_8

    .line 122
    .line 123
    iget-object v6, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 124
    .line 125
    if-eqz p1, :cond_8

    .line 126
    .line 127
    if-eqz v2, :cond_8

    .line 128
    .line 129
    array-length v2, v6

    .line 130
    if-eq v2, v3, :cond_6

    .line 131
    .line 132
    goto/16 :goto_2

    .line 133
    .line 134
    :cond_6
    new-instance v2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 135
    .line 136
    iget-object v7, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 137
    .line 138
    invoke-virtual {v7}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    aget-wide v8, v6, v5

    .line 143
    .line 144
    invoke-static {v8, v9}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-virtual {v7, v8}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    new-instance v8, Landroid/content/ContentValues;

    .line 157
    .line 158
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 159
    .line 160
    .line 161
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 162
    .line 163
    invoke-direct {v2, v7, v6, v8, v0}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 164
    .line 165
    .line 166
    iput-object v2, p0, Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;->f:Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 167
    .line 168
    const v0, 0x7f0d0234

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 176
    .line 177
    const v2, 0x7f080001

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 181
    .line 182
    .line 183
    new-instance v2, Lׅ/wz;

    .line 184
    .line 185
    invoke-direct {v2, p0, v5}, Lׅ/wz;-><init>(Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 189
    .line 190
    .line 191
    const v0, 0x7f0d0233

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 199
    .line 200
    const v2, 0x7f080169

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 207
    .line 208
    .line 209
    new-instance v2, Lׅ/wz;

    .line 210
    .line 211
    invoke-direct {v2, p0, v3}, Lׅ/wz;-><init>(Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 215
    .line 216
    .line 217
    const v0, 0x7f0d0232

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 225
    .line 226
    const v2, 0x7f080a50

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 233
    .line 234
    .line 235
    new-instance v2, Lׅ/wz;

    .line 236
    .line 237
    const/4 v6, 0x2

    .line 238
    invoke-direct {v2, p0, v6}, Lׅ/wz;-><init>(Lcom/maxmpz/audioplayer/dialogs/EqPresetAssignActivity;I)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 242
    .line 243
    .line 244
    const v0, 0x7f0d0277

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 252
    .line 253
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    if-eqz v2, :cond_7

    .line 262
    .line 263
    const-string v2, "<u><b>"

    .line 264
    .line 265
    const-string v4, "</b></u>"

    .line 266
    .line 267
    invoke-static {v2, p1, v4}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    new-array v2, v3, [Ljava/lang/Object;

    .line 272
    .line 273
    aput-object p1, v2, v5

    .line 274
    .line 275
    const p1, 0x7f0800d4

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0, p1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-static {p0, p1, v5, v1, v1}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    :cond_7
    const p1, 0x7f0800e0

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 296
    .line 297
    .line 298
    return-void

    .line 299
    :cond_8
    :goto_2
    invoke-virtual {p0, v5}, Landroid/app/Activity;->setResult(I)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 303
    .line 304
    .line 305
    return-void
.end method
