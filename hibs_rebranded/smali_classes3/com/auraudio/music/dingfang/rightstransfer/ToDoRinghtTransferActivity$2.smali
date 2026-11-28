.class Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->registerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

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
    .locals 0

    return-void
.end method

.method public onError(ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 8
    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 p1, -0x1

    .line 14
    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    .line 15
    .line 16
    const-string v0, "resultCode"

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p2

    .line 24
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    const/4 p2, -0x1

    .line 28
    :goto_0
    const/16 v0, -0x63

    .line 29
    .line 30
    const-string v1, "\'; User And Device Not Match ,resultCode : "

    .line 31
    .line 32
    if-eq p2, v0, :cond_8

    .line 33
    .line 34
    const/16 v0, -0x59

    .line 35
    .line 36
    if-eq p2, v0, :cond_7

    .line 37
    .line 38
    const/16 v0, -0x14

    .line 39
    .line 40
    if-eq p2, v0, :cond_6

    .line 41
    .line 42
    const/16 v0, -0x9

    .line 43
    .line 44
    if-eq p2, v0, :cond_5

    .line 45
    .line 46
    const/4 v0, -0x6

    .line 47
    if-eq p2, v0, :cond_4

    .line 48
    .line 49
    const/4 v0, -0x4

    .line 50
    if-eq p2, v0, :cond_3

    .line 51
    .line 52
    const/4 v0, -0x2

    .line 53
    if-eq p2, v0, :cond_2

    .line 54
    .line 55
    if-eq p2, p1, :cond_1

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 58
    .line 59
    const v0, 0x7f130738

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance p1, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v0, "; other Error ,resultCode : "

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 89
    .line 90
    const v0, 0x7f130281

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v0, "; parameter is invalid ,resultCode : "

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    goto/16 :goto_1

    .line 118
    .line 119
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 120
    .line 121
    const v0, 0x7f13028b

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    new-instance p1, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v0, "; Pwd Not Correct ,resultCode : "

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    goto/16 :goto_1

    .line 149
    .line 150
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 151
    .line 152
    const v0, 0x7f130292

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    new-instance p1, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    const-string v0, "; User Not Active ,resultCode : "

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 182
    .line 183
    const v0, 0x7f130293

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    new-instance p1, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 196
    .line 197
    .line 198
    const-string v0, "; User Not Exist ,resultCode : "

    .line 199
    .line 200
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    goto :goto_1

    .line 211
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 212
    .line 213
    const v0, 0x7f13028d

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    new-instance p1, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v0, "; Internal Server Error ,resultCode : "

    .line 229
    .line 230
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    goto :goto_1

    .line 241
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 242
    .line 243
    const v0, 0x7f13078c

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    new-instance p1, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    goto :goto_1

    .line 269
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 270
    .line 271
    const v0, 0x7f130774

    .line 272
    .line 273
    .line 274
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    new-instance p1, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    goto :goto_1

    .line 297
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 298
    .line 299
    const v0, 0x7f13077f

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    new-instance p1, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    :goto_1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 325
    .line 326
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    return-void
.end method

.method public sendEmailSuccess()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public successRightsTransfer()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;)LP6/s1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 13
    .line 14
    const-class v2, Lcom/auraudio/music/dingfang/rightstransfer/SuccessRinghtTransferActivity;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity$2;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
