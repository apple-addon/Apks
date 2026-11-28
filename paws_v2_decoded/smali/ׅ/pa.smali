.class public final synthetic Lׅ/pa;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:I

.field public final synthetic X:I

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;IZ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lׅ/pa;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/pa;->x:Ljava/lang/Object;

    iput p2, p0, Lׅ/pa;->X:I

    iput-boolean p3, p0, Lׅ/pa;->A:Z

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/ju;ZI)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/pa;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/pa;->x:Ljava/lang/Object;

    iput-boolean p2, p0, Lׅ/pa;->A:Z

    iput p3, p0, Lׅ/pa;->X:I

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/y42;IZZ)V
    .locals 0

    .line 3
    const/4 p4, 0x2

    iput p4, p0, Lׅ/pa;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/pa;->x:Ljava/lang/Object;

    iput p2, p0, Lׅ/pa;->X:I

    iput-boolean p3, p0, Lׅ/pa;->A:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/pa;->B:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lׅ/pa;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/y42;

    .line 13
    .line 14
    iget v4, v0, Lׅ/pa;->X:I

    .line 15
    .line 16
    iget-boolean v5, v0, Lׅ/pa;->A:Z

    .line 17
    .line 18
    iget-object v1, v1, Lׅ/y42;->x:Lׅ/z42;

    .line 19
    .line 20
    iget-object v6, v1, Lׅ/z42;->B:Landroid/content/Context;

    .line 21
    .line 22
    iget-boolean v7, v1, Lׅ/z42;->В:Z

    .line 23
    .line 24
    if-nez v7, :cond_0

    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :cond_0
    iput-boolean v3, v1, Lׅ/z42;->В:Z

    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    sget-object v1, Lׅ/p20;->y1:Lׅ/fn0;

    .line 35
    .line 36
    invoke-virtual {v1, v7, v8}, Lׅ/gn0;->у(J)V

    .line 37
    .line 38
    .line 39
    sget-object v1, Lׅ/p20;->Н:Lׅ/p20;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lׅ/m30;->c(Z)V

    .line 42
    .line 43
    .line 44
    const v1, 0x7f0d015b

    .line 45
    .line 46
    .line 47
    invoke-static {v6, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const v7, 0x7f0d03e4

    .line 52
    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    invoke-interface {v1, v7, v3, v4, v8}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v6}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-gt v4, v1, :cond_1

    .line 63
    .line 64
    goto/16 :goto_1

    .line 65
    .line 66
    :cond_1
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Lcom/maxmpz/widget/StateBus;

    .line 71
    .line 72
    const v7, 0x7f0d030b

    .line 73
    .line 74
    .line 75
    invoke-interface {v1, v7}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Landroid/app/Activity;

    .line 80
    .line 81
    if-eqz v1, :cond_3

    .line 82
    .line 83
    invoke-static {v1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    instance-of v9, v7, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 88
    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    check-cast v7, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;

    .line 92
    .line 93
    invoke-interface {v7}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;->getAlertDialogBuilder()Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    move-object v7, v8

    .line 99
    :goto_0
    if-eqz v7, :cond_3

    .line 100
    .line 101
    const v9, 0x7f080a5a

    .line 102
    .line 103
    .line 104
    invoke-interface {v7, v9}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setTitle(I)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    new-instance v9, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    new-array v10, v2, [Ljava/lang/Object;

    .line 118
    .line 119
    aput-object v4, v10, v3

    .line 120
    .line 121
    const v3, 0x7f080222

    .line 122
    .line 123
    .line 124
    invoke-virtual {v6, v3, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v3, "\n"

    .line 132
    .line 133
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-interface {v7, v3}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    new-instance v4, Lׅ/me;

    .line 145
    .line 146
    invoke-direct {v4, v1, v5}, Lׅ/me;-><init>(Landroid/app/Activity;Z)V

    .line 147
    .line 148
    .line 149
    const v5, 0x7f080221

    .line 150
    .line 151
    .line 152
    invoke-interface {v3, v5, v4}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    new-instance v4, Lׅ/sn;

    .line 157
    .line 158
    const/4 v5, 0x3

    .line 159
    invoke-direct {v4, v1, v5}, Lׅ/sn;-><init>(Landroid/app/Activity;I)V

    .line 160
    .line 161
    .line 162
    const v1, 0x7f080a89

    .line 163
    .line 164
    .line 165
    invoke-interface {v3, v1, v4}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    const v3, 0x7f080205

    .line 170
    .line 171
    .line 172
    invoke-interface {v1, v3, v8}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    new-instance v3, Lׅ/qe;

    .line 177
    .line 178
    invoke-direct {v3, v5}, Lׅ/qe;-><init>(I)V

    .line 179
    .line 180
    .line 181
    const v4, 0x7f08021f

    .line 182
    .line 183
    .line 184
    invoke-interface {v1, v4, v3}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setCheckbox(ILandroid/content/DialogInterface$OnMultiChoiceClickListener;)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->setPreferVerticalButtons(Z)Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-interface {v1}, Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;->show()Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 193
    .line 194
    .line 195
    :cond_3
    :goto_1
    return-void

    .line 196
    :pswitch_0
    iget-object v1, v0, Lׅ/pa;->x:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v1, Lׅ/ju;

    .line 199
    .line 200
    iget-boolean v2, v0, Lׅ/pa;->A:Z

    .line 201
    .line 202
    iget v3, v0, Lׅ/pa;->X:I

    .line 203
    .line 204
    iget-object v1, v1, Lׅ/ju;->С:Lׅ/u82;

    .line 205
    .line 206
    invoke-interface {v1, v3, v2}, Lׅ/u82;->х(IZ)I

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :pswitch_1
    iget-object v1, v0, Lׅ/pa;->x:Ljava/lang/Object;

    .line 211
    .line 212
    move-object v4, v1

    .line 213
    check-cast v4, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;

    .line 214
    .line 215
    iget v1, v0, Lׅ/pa;->X:I

    .line 216
    .line 217
    iget-boolean v11, v0, Lׅ/pa;->A:Z

    .line 218
    .line 219
    sget v5, Lcom/maxmpz/audioplayer/dialogs/AutoFindDialogActivity;->f:I

    .line 220
    .line 221
    const v5, 0x7f0806f0

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    new-array v2, v2, [Ljava/lang/Object;

    .line 233
    .line 234
    aput-object v5, v2, v3

    .line 235
    .line 236
    const v3, 0x7f08046b

    .line 237
    .line 238
    .line 239
    invoke-virtual {v4, v3, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    if-lez v1, :cond_4

    .line 244
    .line 245
    sget-boolean v1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 246
    .line 247
    const/4 v6, 0x0

    .line 248
    const-string v5, "autofind"

    .line 249
    .line 250
    const/4 v7, 0x0

    .line 251
    const/4 v8, 0x0

    .line 252
    const/4 v9, 0x0

    .line 253
    const/4 v10, 0x0

    .line 254
    const/4 v12, 0x0

    .line 255
    const/4 v13, 0x0

    .line 256
    invoke-static/range {v4 .. v13}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 257
    .line 258
    .line 259
    :cond_4
    invoke-static {v4}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    const/4 v13, 0x0

    .line 264
    const/16 v17, 0x3e8

    .line 265
    .line 266
    const/16 v16, 0x1

    .line 267
    .line 268
    invoke-virtual/range {v12 .. v17}, Lcom/maxmpz/widget/base/DialogBehavior;->c(ILjava/lang/CharSequence;Ljava/lang/CharSequence;ZI)V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    nop

    .line 273
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
