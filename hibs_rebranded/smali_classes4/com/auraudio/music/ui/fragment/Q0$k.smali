.class public Lcom/auraudio/music/ui/fragment/Q0$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/Q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->a:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->a:I

    .line 2
    .line 3
    const v1, 0x7f130246

    .line 4
    .line 5
    .line 6
    const-string v2, "\uff01"

    .line 7
    .line 8
    const/16 v3, 0x8

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :pswitch_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x7f130241

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :pswitch_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->b:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 63
    .line 64
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const v5, 0x7f130210

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_4

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 110
    .line 111
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_0

    .line 119
    .line 120
    :pswitch_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 121
    .line 122
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    new-instance v1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->b:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 137
    .line 138
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    const v5, 0x7f13021a

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 167
    .line 168
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 176
    .line 177
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-eqz v0, :cond_4

    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 184
    .line 185
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :pswitch_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 195
    .line 196
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-eqz v0, :cond_0

    .line 201
    .line 202
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 203
    .line 204
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 209
    .line 210
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->setData(Ljava/util/List;)V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 218
    .line 219
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->C1(Lcom/auraudio/music/ui/fragment/Q0;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/fragment/Q0;->U1(Ljava/util/List;)V

    .line 224
    .line 225
    .line 226
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 227
    .line 228
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->z1(Lcom/auraudio/music/ui/fragment/Q0;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_1

    .line 233
    .line 234
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 235
    .line 236
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 241
    .line 242
    .line 243
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 244
    .line 245
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->a:I

    .line 246
    .line 247
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/Q0;->t1(Lcom/auraudio/music/ui/fragment/Q0;I)V

    .line 248
    .line 249
    .line 250
    goto :goto_0

    .line 251
    :pswitch_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 252
    .line 253
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->z1(Lcom/auraudio/music/ui/fragment/Q0;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_2

    .line 258
    .line 259
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 260
    .line 261
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 266
    .line 267
    .line 268
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 269
    .line 270
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->a:I

    .line 271
    .line 272
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/Q0;->t1(Lcom/auraudio/music/ui/fragment/Q0;I)V

    .line 273
    .line 274
    .line 275
    goto :goto_0

    .line 276
    :pswitch_5
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 277
    .line 278
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->z1(Lcom/auraudio/music/ui/fragment/Q0;)Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    if-eqz v0, :cond_3

    .line 283
    .line 284
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 285
    .line 286
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    const v1, 0x7f13023f

    .line 291
    .line 292
    .line 293
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 294
    .line 295
    .line 296
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 297
    .line 298
    iget v1, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->a:I

    .line 299
    .line 300
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/Q0;->t1(Lcom/auraudio/music/ui/fragment/Q0;I)V

    .line 301
    .line 302
    .line 303
    goto :goto_0

    .line 304
    :pswitch_6
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0$k;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 305
    .line 306
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/fragment/Q0;->t1(Lcom/auraudio/music/ui/fragment/Q0;I)V

    .line 307
    .line 308
    .line 309
    :cond_4
    :goto_0
    return-void

    .line 310
    nop

    .line 311
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
