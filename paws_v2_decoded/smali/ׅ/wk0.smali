.class public final synthetic Lׅ/wk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wk0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/wk0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/wk0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x7f0d0208

    .line 5
    .line 6
    .line 7
    iget-object v3, p0, Lׅ/wk0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/wk0;->A:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v4, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;

    .line 15
    .line 16
    check-cast v3, Ljava/util/ArrayList;

    .line 17
    .line 18
    sget v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;->X:I

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-ge v0, p2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroid/widget/RadioButton;

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    if-eq v2, p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    instance-of p2, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 54
    .line 55
    iget-object p2, v4, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Lׅ/av1;->В(Lcom/maxmpz/audioplayer/plugin/SkinOption;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void

    .line 61
    :pswitch_0
    move-object v1, v4

    .line 62
    check-cast v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 63
    .line 64
    check-cast v3, Lׅ/kg1;

    .line 65
    .line 66
    sget p2, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    move-object p2, v3

    .line 79
    check-cast p2, Lׅ/ie;

    .line 80
    .line 81
    move-object v0, v3

    .line 82
    const/4 v3, 0x1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    sget-object p1, Lׅ/a20;->j:Lׅ/ci0;

    .line 86
    .line 87
    iget v4, p1, Lׅ/zf0;->А:I

    .line 88
    .line 89
    invoke-virtual {p2}, Lׅ/ie;->C()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    shl-int p2, v3, p2

    .line 94
    .line 95
    or-int/2addr p2, v4

    .line 96
    invoke-virtual {p1, p2}, Lׅ/zf0;->у(I)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    sget-object p1, Lׅ/a20;->j:Lׅ/ci0;

    .line 101
    .line 102
    iget v4, p1, Lׅ/zf0;->А:I

    .line 103
    .line 104
    invoke-virtual {p2}, Lׅ/ie;->C()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    shl-int p2, v3, p2

    .line 109
    .line 110
    not-int p2, p2

    .line 111
    and-int/2addr p2, v4

    .line 112
    invoke-virtual {p1, p2}, Lׅ/zf0;->у(I)V

    .line 113
    .line 114
    .line 115
    :goto_1
    invoke-interface {v0}, Lׅ/lg1;->C()I

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const v2, 0x7f0d0079

    .line 124
    .line 125
    .line 126
    const/4 v5, 0x0

    .line 127
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    return-void

    .line 131
    :pswitch_1
    move-object v7, v4

    .line 132
    check-cast v7, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 133
    .line 134
    check-cast v3, Lׅ/lg1;

    .line 135
    .line 136
    iget-boolean p2, v7, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->g:Z

    .line 137
    .line 138
    if-eqz p2, :cond_5

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Landroid/view/ViewGroup;

    .line 146
    .line 147
    invoke-virtual {v7, p2, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->H(Landroid/view/ViewParent;Landroid/widget/CompoundButton;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    check-cast p1, Ljava/lang/Integer;

    .line 155
    .line 156
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-interface {v3, p1}, Lׅ/lg1;->F(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v3}, Lׅ/lg1;->C()I

    .line 164
    .line 165
    .line 166
    move-result v10

    .line 167
    invoke-static {v7, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    const v8, 0x7f0d0079

    .line 172
    .line 173
    .line 174
    const/4 v11, 0x0

    .line 175
    const/4 v9, 0x0

    .line 176
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    instance-of p1, v3, Lׅ/kg1;

    .line 180
    .line 181
    if-eqz p1, :cond_6

    .line 182
    .line 183
    check-cast v3, Lׅ/kg1;

    .line 184
    .line 185
    const p1, 0x7f0d0699

    .line 186
    .line 187
    .line 188
    invoke-virtual {v7, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 193
    .line 194
    const p2, 0x7f0d069b

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    check-cast p1, Landroid/widget/CheckBox;

    .line 202
    .line 203
    invoke-interface {v3}, Lׅ/lg1;->p0()I

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    invoke-interface {v3, p2}, Lׅ/kg1;->X(I)Z

    .line 208
    .line 209
    .line 210
    move-result p2

    .line 211
    xor-int/lit8 p2, p2, 0x1

    .line 212
    .line 213
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 214
    .line 215
    .line 216
    :cond_6
    :goto_2
    return-void

    .line 217
    :pswitch_2
    check-cast v4, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 218
    .line 219
    check-cast v3, Lׅ/xf1;

    .line 220
    .line 221
    iget-boolean p2, v4, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->g:Z

    .line 222
    .line 223
    if-eqz p2, :cond_7

    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_7
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    check-cast p2, Landroid/view/ViewGroup;

    .line 231
    .line 232
    invoke-virtual {v4, p2, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->H(Landroid/view/ViewParent;Landroid/widget/CompoundButton;)V

    .line 233
    .line 234
    .line 235
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    check-cast p1, Ljava/lang/String;

    .line 240
    .line 241
    const/16 p2, 0xa

    .line 242
    .line 243
    invoke-static {p1, p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 244
    .line 245
    .line 246
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    invoke-interface {v3, p1}, Lׅ/xf1;->a0(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v4, v1, v3}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :catch_0
    :goto_3
    return-void

    .line 254
    :pswitch_3
    move-object v6, v4

    .line 255
    check-cast v6, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 256
    .line 257
    check-cast v3, Lׅ/mg1;

    .line 258
    .line 259
    sget p2, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 260
    .line 261
    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    .line 262
    .line 263
    .line 264
    move-result p2

    .line 265
    if-eqz p2, :cond_9

    .line 266
    .line 267
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    move-object p2, v3

    .line 272
    check-cast p2, Lׅ/ie;

    .line 273
    .line 274
    const/4 v8, 0x1

    .line 275
    if-eqz p1, :cond_8

    .line 276
    .line 277
    sget-object p1, Lׅ/a20;->k:Lׅ/ci0;

    .line 278
    .line 279
    iget v0, p1, Lׅ/zf0;->А:I

    .line 280
    .line 281
    invoke-virtual {p2}, Lׅ/ie;->C()I

    .line 282
    .line 283
    .line 284
    move-result p2

    .line 285
    shl-int p2, v8, p2

    .line 286
    .line 287
    or-int/2addr p2, v0

    .line 288
    invoke-virtual {p1, p2}, Lׅ/zf0;->у(I)V

    .line 289
    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_8
    sget-object p1, Lׅ/a20;->k:Lׅ/ci0;

    .line 293
    .line 294
    iget v0, p1, Lׅ/zf0;->А:I

    .line 295
    .line 296
    invoke-virtual {p2}, Lׅ/ie;->C()I

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    shl-int p2, v8, p2

    .line 301
    .line 302
    not-int p2, p2

    .line 303
    and-int/2addr p2, v0

    .line 304
    invoke-virtual {p1, p2}, Lׅ/zf0;->у(I)V

    .line 305
    .line 306
    .line 307
    :goto_4
    invoke-interface {v3}, Lׅ/lg1;->C()I

    .line 308
    .line 309
    .line 310
    move-result v9

    .line 311
    invoke-static {v6, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    const v7, 0x7f0d0079

    .line 316
    .line 317
    .line 318
    const/4 v10, 0x0

    .line 319
    invoke-interface/range {v5 .. v10}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    :cond_9
    return-void

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
