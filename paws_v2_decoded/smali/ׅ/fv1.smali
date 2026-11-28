.class public final Lׅ/fv1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:J

.field public final B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

.field public final X:Lkotlin/jvm/functions/Function0;

.field public final А:Lׅ/nv1;

.field public final В:Lׅ/m81;

.field public final Х:Ljava/lang/CharSequence;

.field public final х:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lׅ/m81;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lׅ/nv1;JLjava/lang/String;Ljava/lang/String;Lׅ/qe1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/fv1;->В:Lׅ/m81;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/fv1;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/fv1;->А:Lׅ/nv1;

    .line 9
    .line 10
    iput-wide p4, p0, Lׅ/fv1;->A:J

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/fv1;->х:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/fv1;->Х:Ljava/lang/CharSequence;

    .line 15
    .line 16
    iput-object p8, p0, Lׅ/fv1;->X:Lkotlin/jvm/functions/Function0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/fv1;->В:Lׅ/m81;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    new-instance v3, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v4, 0x3

    .line 14
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iget-object v4, p0, Lׅ/fv1;->А:Lׅ/nv1;

    .line 18
    .line 19
    iget-object v5, v4, Lׅ/nv1;->С:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v6, v4, Lׅ/nv1;->c:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v7, 0x2

    .line 24
    const/4 v8, 0x1

    .line 25
    const/4 v9, 0x0

    .line 26
    if-eqz v5, :cond_5

    .line 27
    .line 28
    iget-object v10, p0, Lׅ/fv1;->х:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v10, :cond_5

    .line 31
    .line 32
    invoke-virtual {v5, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v11

    .line 36
    if-nez v11, :cond_5

    .line 37
    .line 38
    iget-object v11, p0, Lׅ/fv1;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 39
    .line 40
    if-eqz v6, :cond_2

    .line 41
    .line 42
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v12

    .line 46
    if-nez v12, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v12, v11, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v6, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v12

    .line 55
    if-eqz v12, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v12, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    :goto_0
    const/4 v12, 0x1

    .line 61
    :goto_1
    if-eqz v12, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    move-object v5, v6

    .line 65
    :goto_2
    if-eqz v12, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    iget-object v10, v11, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 69
    .line 70
    :goto_3
    new-array v6, v7, [Ljava/lang/Object;

    .line 71
    .line 72
    aput-object v5, v6, v9

    .line 73
    .line 74
    aput-object v10, v6, v8

    .line 75
    .line 76
    const v5, 0x7f0809b6

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-wide v4, v4, Lׅ/nv1;->C:J

    .line 87
    .line 88
    iget-wide v10, p0, Lׅ/fv1;->A:J

    .line 89
    .line 90
    cmp-long v6, v4, v10

    .line 91
    .line 92
    if-eqz v6, :cond_6

    .line 93
    .line 94
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    new-array v6, v7, [Ljava/lang/Object;

    .line 103
    .line 104
    aput-object v4, v6, v9

    .line 105
    .line 106
    aput-object v5, v6, v8

    .line 107
    .line 108
    const v4, 0x7f0809b0

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v4, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_6
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    iget-object v4, p0, Lׅ/fv1;->Х:Ljava/lang/CharSequence;

    .line 123
    .line 124
    if-nez v2, :cond_a

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_7

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_8

    .line 138
    .line 139
    if-nez v4, :cond_8

    .line 140
    .line 141
    new-instance v0, Lׅ/yb0;

    .line 142
    .line 143
    const/16 v2, 0x8

    .line 144
    .line 145
    invoke-direct {v0, v1, v2, p0}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lׅ/fv1;->В()V

    .line 149
    .line 150
    .line 151
    sget-object v1, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 152
    .line 153
    new-instance v2, Lׅ/tq1;

    .line 154
    .line 155
    const/16 v3, 0xe

    .line 156
    .line 157
    invoke-direct {v2, p0, v3, v0}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v2}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_8
    if-eqz v4, :cond_9

    .line 165
    .line 166
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    :cond_9
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 170
    .line 171
    invoke-direct {v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 172
    .line 173
    .line 174
    const v0, 0x7f080707

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    const/4 v7, 0x0

    .line 182
    const/16 v8, 0x3e

    .line 183
    .line 184
    const-string v4, "\n\n"

    .line 185
    .line 186
    const/4 v5, 0x0

    .line 187
    const/4 v6, 0x0

    .line 188
    invoke-static/range {v3 .. v8}, Lkotlin/collections/CollectionsKt;->р(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v0, v9}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    new-instance v1, Lׅ/yf;

    .line 201
    .line 202
    const/16 v2, 0x13

    .line 203
    .line 204
    invoke-direct {v1, v2, p0}, Lׅ/yf;-><init>(ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    const v2, 0x7f0801dd

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    const v1, 0x7f080169

    .line 215
    .line 216
    .line 217
    const/4 v2, 0x0

    .line 218
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :cond_a
    :goto_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    const-string v2, "SkinSettingsImportFlow"

    .line 231
    .line 232
    if-eqz v0, :cond_b

    .line 233
    .line 234
    if-nez v4, :cond_b

    .line 235
    .line 236
    new-instance v0, Ljava/lang/StringBuilder;

    .line 237
    .line 238
    const-string v3, "start activity is gone, applying w/o the toast act="

    .line 239
    .line 240
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Lׅ/fv1;->В()V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    const-string v3, "start activity is gone, nothing imported act="

    .line 260
    .line 261
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 272
    .line 273
    .line 274
    return-void
.end method

.method public final В()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/fv1;->В:Lׅ/m81;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "__ThemeManager"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v1, v0, Lׅ/sv1;

    .line 18
    .line 19
    if-eqz v1, :cond_4

    .line 20
    .line 21
    check-cast v0, Lׅ/sv1;

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/fv1;->А:Lׅ/nv1;

    .line 24
    .line 25
    iget-object v1, v1, Lׅ/nv1;->о:Ljava/util/HashMap;

    .line 26
    .line 27
    sget-object v2, Lׅ/zu1;->B:Lׅ/zu1;

    .line 28
    .line 29
    iget-object v3, p0, Lׅ/fv1;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v4, Lׅ/d20;

    .line 36
    .line 37
    invoke-direct {v4, v2}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v3, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-static {v2, v4}, Lׅ/sv1;->о(Ljava/util/List;Lׅ/d20;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Ljava/util/Map$Entry;

    .line 64
    .line 65
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    instance-of v6, v2, Ljava/lang/Boolean;

    .line 76
    .line 77
    if-eqz v6, :cond_1

    .line 78
    .line 79
    check-cast v2, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {v4, v5, v2}, Lׅ/d20;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    instance-of v6, v2, Ljava/lang/Integer;

    .line 90
    .line 91
    if-eqz v6, :cond_2

    .line 92
    .line 93
    check-cast v2, Ljava/lang/Integer;

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    invoke-virtual {v4, v5, v2}, Lׅ/d20;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    instance-of v6, v2, Ljava/lang/Float;

    .line 104
    .line 105
    if-eqz v6, :cond_0

    .line 106
    .line 107
    check-cast v2, Ljava/lang/Float;

    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-virtual {v4, v5, v2}, Lׅ/d20;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    invoke-virtual {v4}, Lׅ/d20;->apply()V

    .line 118
    .line 119
    .line 120
    iget-object v1, v3, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 121
    .line 122
    iget v2, v3, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 123
    .line 124
    invoke-virtual {v0, v2, v1}, Lׅ/sv1;->p(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    return-void
.end method
