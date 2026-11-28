.class public final synthetic Lׅ/wc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/sc0;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;Lׅ/sc0;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/wc0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/wc0;->X:Lׅ/sc0;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/wc0;->B:I

    .line 2
    .line 3
    const v1, 0x7f0d0233

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0d0234

    .line 7
    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/wc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 15
    .line 16
    iget-object v5, p0, Lׅ/wc0;->X:Lׅ/sc0;

    .line 17
    .line 18
    sget-object v6, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-nez v6, :cond_3

    .line 25
    .line 26
    iget v6, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 27
    .line 28
    if-eq v6, v4, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-boolean v6, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->j:Z

    .line 32
    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->H()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v6, 0x2

    .line 40
    iput v6, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 41
    .line 42
    iput-object v5, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->h:Lׅ/sc0;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    invoke-virtual {v7, v3}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 49
    .line 50
    .line 51
    new-instance v7, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    iget-wide v8, v5, Lׅ/sc0;->B:J

    .line 54
    .line 55
    invoke-static {v0, v8, v9}, Landroid/text/format/Formatter;->formatShortFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    new-array v9, v4, [Ljava/lang/Object;

    .line 60
    .line 61
    aput-object v8, v9, v3

    .line 62
    .line 63
    const v3, 0x7f080312

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v3, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-direct {v7, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-boolean v3, v5, Lׅ/sc0;->Х:Z

    .line 74
    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    const-string v3, "\n\n"

    .line 78
    .line 79
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const v3, 0x7f080311

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    const v3, 0x7f0d0020

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v2, v3}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->у(II)V

    .line 103
    .line 104
    .line 105
    new-instance v3, Lׅ/uc0;

    .line 106
    .line 107
    invoke-direct {v3, v0, v4}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 108
    .line 109
    .line 110
    const v4, 0x7f080320

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v2, v4, v3}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 114
    .line 115
    .line 116
    new-instance v2, Lׅ/uc0;

    .line 117
    .line 118
    invoke-direct {v2, v0, v6}, Lׅ/uc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;I)V

    .line 119
    .line 120
    .line 121
    const v3, 0x7f080169

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1, v3, v2}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->K(IILkotlin/jvm/functions/Function0;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    :goto_0
    return-void

    .line 128
    :pswitch_0
    iget-object v0, p0, Lׅ/wc0;->A:Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 129
    .line 130
    iget-object v5, p0, Lׅ/wc0;->X:Lׅ/sc0;

    .line 131
    .line 132
    sget-object v6, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 133
    .line 134
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-nez v6, :cond_4

    .line 139
    .line 140
    iget v6, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 141
    .line 142
    const/4 v7, 0x4

    .line 143
    if-ne v6, v7, :cond_4

    .line 144
    .line 145
    const/4 v6, 0x5

    .line 146
    iput v6, v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->f:I

    .line 147
    .line 148
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    invoke-virtual {v6, v4}, Lcom/maxmpz/widget/base/DialogBehavior;->O(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->О()Landroid/widget/TextView;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    const v6, 0x7f080324

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 177
    .line 178
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastButton;->setEnabled(Z)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    const v2, 0x7f0d0034

    .line 186
    .line 187
    .line 188
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    const v4, 0x7f0d00cc

    .line 193
    .line 194
    .line 195
    const-string v6, "HuaweiMigrationActivity"

    .line 196
    .line 197
    invoke-interface {v2, v4, v3, v3, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    const v2, 0x7f0d015c

    .line 201
    .line 202
    .line 203
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const v4, 0x7f0d03c4

    .line 208
    .line 209
    .line 210
    invoke-interface {v2, v4, v3, v3, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :try_start_0
    new-instance v2, Landroid/content/Intent;

    .line 214
    .line 215
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 216
    .line 217
    .line 218
    const-string v3, "com.maxmpz.audioplayer.huawei"

    .line 219
    .line 220
    const-string v4, "com.maxmpz.audioplayer.huaweimigration.MigrationActivity"

    .line 221
    .line 222
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    const/high16 v3, 0x10000000

    .line 227
    .line 228
    invoke-virtual {v2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :catchall_0
    move-exception v2

    .line 237
    const-string v3, ""

    .line 238
    .line 239
    invoke-static {v6, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 240
    .line 241
    .line 242
    :goto_1
    iget-object v0, v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 243
    .line 244
    new-instance v2, Lׅ/ka;

    .line 245
    .line 246
    const/16 v3, 0xc

    .line 247
    .line 248
    invoke-direct {v2, v1, v3, v5}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    const-wide/16 v3, 0xbb8

    .line 252
    .line 253
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 254
    .line 255
    .line 256
    :cond_4
    return-void

    .line 257
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
