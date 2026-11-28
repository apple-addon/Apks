.class public LG4/a$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG4/a$b;->a:LG4/a;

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
    .locals 1

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :pswitch_0
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 9
    .line 10
    invoke-static {p1}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const v0, 0x7f1300f1

    .line 15
    .line 16
    .line 17
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :pswitch_1
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 23
    .line 24
    invoke-static {p1}, LG4/a;->f(LG4/a;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {p1, v0}, LG4/a;->e(LG4/a;I)I

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 32
    .line 33
    invoke-static {p1}, LG4/a;->v(LG4/a;)Landroid/widget/ProgressBar;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 40
    .line 41
    invoke-static {p1}, LG4/a;->v(LG4/a;)Landroid/widget/ProgressBar;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 46
    .line 47
    invoke-static {v0}, LG4/a;->c(LG4/a;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 52
    .line 53
    .line 54
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v0, "Progress------>"

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 65
    .line 66
    invoke-static {v0}, LG4/a;->c(LG4/a;)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const-string v0, "FolderDirectoryFragment"

    .line 78
    .line 79
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :pswitch_2
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 85
    .line 86
    invoke-static {p1}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const v0, 0x7f1306bb

    .line 91
    .line 92
    .line 93
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :pswitch_3
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 99
    .line 100
    invoke-static {p1}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const v0, 0x7f1306ba

    .line 105
    .line 106
    .line 107
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :pswitch_4
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 113
    .line 114
    invoke-static {p1}, LG4/a;->v(LG4/a;)Landroid/widget/ProgressBar;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const/16 v0, 0x3e8

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :pswitch_5
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 126
    .line 127
    invoke-static {p1}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    const v0, 0x7f1302d2

    .line 132
    .line 133
    .line 134
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :pswitch_6
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 140
    .line 141
    invoke-static {p1}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const v0, 0x7f1302bb

    .line 146
    .line 147
    .line 148
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :pswitch_7
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 154
    .line 155
    invoke-static {p1}, LG4/a;->z(LG4/a;)Landroid/widget/TextView;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_4

    .line 160
    .line 161
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 162
    .line 163
    invoke-static {p1}, LG4/a;->z(LG4/a;)Landroid/widget/TextView;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 168
    .line 169
    invoke-static {v0}, LG4/a;->A(LG4/a;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :pswitch_8
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast p1, Ljava/lang/String;

    .line 180
    .line 181
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 182
    .line 183
    invoke-static {v0}, LG4/a;->w(LG4/a;)Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    instance-of v0, v0, Landroid/app/Activity;

    .line 188
    .line 189
    if-eqz v0, :cond_1

    .line 190
    .line 191
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 192
    .line 193
    invoke-static {v0, p1}, LG4/a;->x(LG4/a;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    goto :goto_0

    .line 197
    :cond_1
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 198
    .line 199
    invoke-static {v0, p1}, LG4/a;->y(LG4/a;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    goto :goto_0

    .line 203
    :pswitch_9
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 204
    .line 205
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    if-eqz p1, :cond_2

    .line 210
    .line 211
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 212
    .line 213
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-interface {p1}, LG4/a$l;->updateDatas()V

    .line 218
    .line 219
    .line 220
    :cond_2
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 221
    .line 222
    invoke-static {p1}, LG4/a;->b(LG4/a;)Landroid/app/AlertDialog;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-eqz p1, :cond_3

    .line 227
    .line 228
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 229
    .line 230
    invoke-static {p1}, LG4/a;->b(LG4/a;)Landroid/app/AlertDialog;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    if-eqz p1, :cond_3

    .line 239
    .line 240
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 241
    .line 242
    invoke-static {p1}, LG4/a;->b(LG4/a;)Landroid/app/AlertDialog;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 247
    .line 248
    .line 249
    :cond_3
    :try_start_0
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 250
    .line 251
    invoke-static {p1}, LG4/a;->q(LG4/a;)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    if-eqz p1, :cond_4

    .line 256
    .line 257
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 258
    .line 259
    invoke-static {p1}, LG4/a;->u(LG4/a;)Landroid/view/WindowManager;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    iget-object v0, p0, LG4/a$b;->a:LG4/a;

    .line 264
    .line 265
    invoke-static {v0}, LG4/a;->q(LG4/a;)Landroid/view/View;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-interface {p1, v0}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    .line 270
    .line 271
    .line 272
    iget-object p1, p0, LG4/a$b;->a:LG4/a;

    .line 273
    .line 274
    const/4 v0, 0x0

    .line 275
    invoke-static {p1, v0}, LG4/a;->t(LG4/a;Landroid/view/View;)Landroid/view/View;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 276
    .line 277
    .line 278
    goto :goto_0

    .line 279
    :catch_0
    move-exception p1

    .line 280
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 281
    .line 282
    .line 283
    :cond_4
    :goto_0
    return-void

    .line 284
    nop

    .line 285
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
