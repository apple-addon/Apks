.class public Lcom/auraudio/music/widget/Q$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/Q;->h0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/Q;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getTokenSuccess(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/widget/Q;->q(Lcom/auraudio/music/widget/Q;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 11
    .line 12
    const-class v2, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "token"

    .line 18
    .line 19
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onError(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/Q;->q(Lcom/auraudio/music/widget/Q;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    .line 7
    .line 8
    const-string p1, "resultCode"

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    goto :goto_3

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :catch_1
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    goto :goto_2

    .line 23
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :goto_2
    const/16 p1, -0x194

    .line 27
    .line 28
    :goto_3
    const/16 p2, -0x14

    .line 29
    .line 30
    if-eq p1, p2, :cond_5

    .line 31
    .line 32
    const/16 p2, -0xb

    .line 33
    .line 34
    if-eq p1, p2, :cond_4

    .line 35
    .line 36
    const/16 p2, -0x9

    .line 37
    .line 38
    if-eq p1, p2, :cond_3

    .line 39
    .line 40
    const/4 p2, -0x1

    .line 41
    if-eq p1, p2, :cond_2

    .line 42
    .line 43
    const/4 p2, -0x4

    .line 44
    if-eq p1, p2, :cond_1

    .line 45
    .line 46
    const/4 p2, -0x3

    .line 47
    if-eq p1, p2, :cond_0

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 50
    .line 51
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 52
    .line 53
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const v1, 0x7f130738

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance p2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v0, "; other Error ,resultCode : "

    .line 75
    .line 76
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto/16 :goto_4

    .line 87
    .line 88
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 89
    .line 90
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 91
    .line 92
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const v1, 0x7f130293

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    new-instance p2, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v0, "; User Not Exist ,resultCode : "

    .line 114
    .line 115
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    goto/16 :goto_4

    .line 126
    .line 127
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 128
    .line 129
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 130
    .line 131
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    const v1, 0x7f130292

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance p2, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v0, "; User Not Active ,resultCode : "

    .line 153
    .line 154
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 167
    .line 168
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 169
    .line 170
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 171
    .line 172
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    const v1, 0x7f130281

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    new-instance p2, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 189
    .line 190
    .line 191
    const-string v0, "; parameter is invalid ,resultCode : "

    .line 192
    .line 193
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    goto :goto_4

    .line 204
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 205
    .line 206
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 207
    .line 208
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 209
    .line 210
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    const v1, 0x7f13028d

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance p2, Ljava/lang/StringBuilder;

    .line 225
    .line 226
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 227
    .line 228
    .line 229
    const-string v0, "; Internal Server Error ,resultCode : "

    .line 230
    .line 231
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    goto :goto_4

    .line 242
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 243
    .line 244
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 245
    .line 246
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 247
    .line 248
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    const v1, 0x7f13028b

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    new-instance p2, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    const-string v0, "; Pwd Not Correct ,resultCode : "

    .line 268
    .line 269
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    goto :goto_4

    .line 280
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/widget/Q$d;->a:Lcom/auraudio/music/widget/Q;

    .line 281
    .line 282
    iget-object v0, p2, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 283
    .line 284
    iget-object p2, p2, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 285
    .line 286
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    const v1, 0x7f13077f

    .line 291
    .line 292
    .line 293
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    invoke-static {v0, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    new-instance p2, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    const-string v0, "\'; User And Device Not Match ,resultCode : "

    .line 306
    .line 307
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    :goto_4
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 318
    .line 319
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    return-void
.end method

.method public sendEmailSuccess()V
    .locals 0

    return-void
.end method

.method public successRightsTransfer()V
    .locals 0

    return-void
.end method
