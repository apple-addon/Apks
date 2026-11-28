.class public Lcom/auraudio/music/ui/fragment/J0$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/J0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_7

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_6

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_5

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_4

    .line 14
    .line 15
    const/4 v2, 0x5

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eq p1, v2, :cond_3

    .line 18
    .line 19
    const/16 v0, 0x8

    .line 20
    .line 21
    if-eq p1, v0, :cond_2

    .line 22
    .line 23
    const/16 v0, 0x9

    .line 24
    .line 25
    if-eq p1, v0, :cond_0

    .line 26
    .line 27
    goto/16 :goto_0

    .line 28
    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->G1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/lyric/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->b2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/RelativeLayout;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/b;->K(Landroid/view/ViewGroup;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->T1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->U1(Lcom/auraudio/music/ui/fragment/J0;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_8

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->w1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 75
    .line 76
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/J0;->A1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/app/Activity;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v0, v2}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const v2, 0x7f13019f

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 95
    .line 96
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->w1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const/4 v0, -0x1

    .line 101
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 105
    .line 106
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->x1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string v0, ""

    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 122
    .line 123
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/J0;->Q1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 128
    .line 129
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/J0;->Q1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {p1, v2, v4}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 137
    .line 138
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1, v3}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->setProgress(I)V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->y1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/TextView;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 155
    .line 156
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->k2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    const v0, 0x7f08048d

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 164
    .line 165
    .line 166
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 167
    .line 168
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->u1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 172
    .line 173
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->T1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 183
    .line 184
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->S1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_0

    .line 188
    .line 189
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 190
    .line 191
    invoke-static {p1, v3}, Lcom/auraudio/music/ui/fragment/J0;->H1(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 195
    .line 196
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->M1(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 197
    .line 198
    .line 199
    move-result-wide v1

    .line 200
    const-wide/16 v3, -0x1

    .line 201
    .line 202
    cmp-long p1, v1, v3

    .line 203
    .line 204
    if-nez p1, :cond_8

    .line 205
    .line 206
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 207
    .line 208
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->E1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 209
    .line 210
    .line 211
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 212
    .line 213
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentAudioDuration()I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    int-to-long v1, v1

    .line 222
    invoke-static {p1, v1, v2}, Lcom/auraudio/music/ui/fragment/J0;->N1(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 223
    .line 224
    .line 225
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 226
    .line 227
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->M1(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 228
    .line 229
    .line 230
    move-result-wide v1

    .line 231
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/J0;->P1(Lcom/auraudio/music/ui/fragment/J0;Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 239
    .line 240
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 245
    .line 246
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->Q1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 251
    .line 252
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/J0;->O1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 260
    .line 261
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 266
    .line 267
    .line 268
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 269
    .line 270
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 275
    .line 276
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-virtual {v1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 285
    .line 286
    .line 287
    goto :goto_0

    .line 288
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 289
    .line 290
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->F1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 291
    .line 292
    .line 293
    goto :goto_0

    .line 294
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 295
    .line 296
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->E1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 297
    .line 298
    .line 299
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 300
    .line 301
    const-wide/16 v0, 0x0

    .line 302
    .line 303
    iput-wide v0, p1, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 304
    .line 305
    goto :goto_0

    .line 306
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 307
    .line 308
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->C1(Lcom/auraudio/music/ui/fragment/J0;)V

    .line 309
    .line 310
    .line 311
    goto :goto_0

    .line 312
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 313
    .line 314
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->j2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 315
    .line 316
    .line 317
    move-result-wide v0

    .line 318
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$b;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 319
    .line 320
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/J0;->B1(Lcom/auraudio/music/ui/fragment/J0;J)V

    .line 321
    .line 322
    .line 323
    :cond_8
    :goto_0
    return-void
.end method
