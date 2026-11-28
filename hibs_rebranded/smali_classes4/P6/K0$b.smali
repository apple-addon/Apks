.class public LP6/K0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/K0;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field public final synthetic f:LP6/K0;


# direct methods
.method public constructor <init>(LP6/K0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/K0$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LP6/K0$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LP6/K0$b;->c:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LP6/K0$b;->d:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LP6/K0$b;->e:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic a(LP6/K0$b;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LP6/K0$b;->c(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/K0$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/K0$b;->d()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic c(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, LP6/K0$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const v1, 0x7f13061e

    .line 10
    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :pswitch_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 22
    .line 23
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    const-string p3, "type_smb_plugin_jcifs_ng"

    .line 28
    .line 29
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->savePluginTypeInSP(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, p6, p5, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->checkSambaLogin(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$LoginCallback;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :pswitch_1
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 42
    .line 43
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 48
    .line 49
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const p3, 0x7f13056b

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_0

    .line 64
    .line 65
    :pswitch_2
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 66
    .line 67
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 72
    .line 73
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_0

    .line 85
    .line 86
    :pswitch_3
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 87
    .line 88
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    new-instance p3, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string p4, "UnknownHost:"

    .line 98
    .line 99
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;->getEx()Ljava/lang/Exception;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :pswitch_4
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 123
    .line 124
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 129
    .line 130
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_0

    .line 142
    .line 143
    :pswitch_5
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 144
    .line 145
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object p6, p0, LP6/K0$b;->f:LP6/K0;

    .line 150
    .line 151
    invoke-static {p6}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 152
    .line 153
    .line 154
    move-result-object p6

    .line 155
    const v0, 0x7f13003f

    .line 156
    .line 157
    .line 158
    invoke-static {p6, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p6

    .line 162
    invoke-static {p1, p6}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :pswitch_6
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 166
    .line 167
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    instance-of p1, p1, Landroid/app/Activity;

    .line 172
    .line 173
    if-eqz p1, :cond_0

    .line 174
    .line 175
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 176
    .line 177
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Landroid/app/Activity;

    .line 182
    .line 183
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-nez p1, :cond_0

    .line 188
    .line 189
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 190
    .line 191
    invoke-virtual {p1, p2, p3, p4, p5}, LP6/K0;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :pswitch_7
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 196
    .line 197
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 202
    .line 203
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const p3, 0x7f130738

    .line 208
    .line 209
    .line 210
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_0

    .line 218
    :pswitch_8
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 219
    .line 220
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 225
    .line 226
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    const p3, 0x7f1301aa

    .line 231
    .line 232
    .line 233
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    goto :goto_0

    .line 241
    :pswitch_9
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 242
    .line 243
    invoke-static {p1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    iget-object p2, p0, LP6/K0$b;->f:LP6/K0;

    .line 248
    .line 249
    invoke-static {p2}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    const p3, 0x7f13047b

    .line 254
    .line 255
    .line 256
    invoke-static {p2, p3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    :cond_0
    :goto_0
    iget-object p1, p0, LP6/K0$b;->f:LP6/K0;

    .line 264
    .line 265
    invoke-static {p1}, LP6/K0;->o(LP6/K0;)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_5
        :pswitch_5
        :pswitch_6
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic d()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LP6/K0$b;->f:LP6/K0;

    .line 4
    .line 5
    invoke-static {v1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SmbActivity;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LP6/K0$b;->f:LP6/K0;

    .line 15
    .line 16
    invoke-static {v1}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/K0$b;->f:LP6/K0;

    .line 24
    .line 25
    invoke-static {v0}, LP6/K0;->o(LP6/K0;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onFail(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;)V
    .locals 10

    .line 1
    iget-object v0, p0, LP6/K0$b;->f:LP6/K0;

    .line 2
    .line 3
    invoke-static {v0}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    iget-object v4, p0, LP6/K0$b;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, LP6/K0$b;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, LP6/K0$b;->d:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, LP6/K0$b;->e:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 16
    .line 17
    iget-object v8, p0, LP6/K0$b;->b:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v9, LP6/L0;

    .line 20
    .line 21
    move-object v1, v9

    .line 22
    move-object v2, p0

    .line 23
    move-object v3, p1

    .line 24
    invoke-direct/range {v1 .. v8}, LP6/L0;-><init>(LP6/K0$b;Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager$SmbMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v9}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/K0$b;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, LP6/K0$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->createRootPath(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LP6/K0$b;->f:LP6/K0;

    .line 13
    .line 14
    invoke-static {v0}, LP6/K0;->n(LP6/K0;)Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/app/Activity;

    .line 19
    .line 20
    new-instance v1, LP6/M0;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LP6/M0;-><init>(LP6/K0$b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
