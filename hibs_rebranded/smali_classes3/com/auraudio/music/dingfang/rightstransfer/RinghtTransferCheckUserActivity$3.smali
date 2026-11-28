.class Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->registerListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 9
    .line 10
    const-class v2, Lcom/auraudio/music/dingfang/rightstransfer/ToDoRinghtTransferActivity;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "token"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    :try_start_0
    check-cast p2, Lorg/json/JSONObject;

    .line 8
    .line 9
    const-string v0, "resultCode"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p2

    .line 17
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    const/4 p2, -0x1

    .line 21
    :goto_0
    const/16 v0, -0x56

    .line 22
    .line 23
    if-eq p2, v0, :cond_5

    .line 24
    .line 25
    const/16 v0, -0x18

    .line 26
    .line 27
    if-eq p2, v0, :cond_4

    .line 28
    .line 29
    const/16 v0, -0xb

    .line 30
    .line 31
    if-eq p2, v0, :cond_3

    .line 32
    .line 33
    const/16 v0, -0x9

    .line 34
    .line 35
    if-eq p2, v0, :cond_2

    .line 36
    .line 37
    const/4 v0, -0x3

    .line 38
    if-eq p2, v0, :cond_1

    .line 39
    .line 40
    if-eq p2, p1, :cond_0

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 43
    .line 44
    const v0, 0x7f130738

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v0, "; other Error ,resultCode : "

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    goto/16 :goto_1

    .line 72
    .line 73
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 74
    .line 75
    const v0, 0x7f130281

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v0, "; parameter is invalid ,resultCode : "

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    goto/16 :goto_1

    .line 103
    .line 104
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 105
    .line 106
    const v0, 0x7f130293

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v0, "; User Not Exist ,resultCode : "

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    goto/16 :goto_1

    .line 134
    .line 135
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 136
    .line 137
    const v0, 0x7f13028d

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance p1, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    const-string v0, "; Internal Server Error ,resultCode : "

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    goto :goto_1

    .line 165
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 166
    .line 167
    const v0, 0x7f13028b

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    new-instance p1, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .line 181
    .line 182
    const-string v0, "; Pwd Not Correct ,resultCode : "

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    goto :goto_1

    .line 195
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 196
    .line 197
    const v0, 0x7f130292

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    new-instance p1, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string v0, "; User Not Active ,resultCode : "

    .line 213
    .line 214
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    goto :goto_1

    .line 225
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity$3;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/RinghtTransferCheckUserActivity;

    .line 226
    .line 227
    const v0, 0x7f13077f

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    new-instance p1, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v0, "\'; User And Device Not Match ,resultCode : "

    .line 243
    .line 244
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    :goto_1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 255
    .line 256
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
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
