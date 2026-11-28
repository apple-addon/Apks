.class public final Lׅ/rc;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic B:Lcom/maxmpz/app/base/BaseApplication;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/app/base/BaseApplication;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/rc;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/rc;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 9

    .line 1
    iget p1, p0, Lׅ/rc;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "pak"

    .line 12
    .line 13
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    const-string v2, "com.maxmpz.audioplayer.ACTION_ASK_FOR_DATA_PERMISSION"

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const-string v3, "BaseApplication"

    .line 30
    .line 31
    iget-object v4, p0, Lׅ/rc;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    new-instance p1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string p2, "ACTION_ASK_FOR_DATA_PERMISSION for pak="

    .line 38
    .line 39
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    iget-object p1, v4, Lcom/maxmpz/app/base/BaseApplication;->С:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1, v1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->А(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const-string v2, "com.maxmpz.audioplayer.ACTION_RELOAD_DATA"

    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    const-string p1, "table"

    .line 69
    .line 70
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object p2, v4, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 75
    .line 76
    invoke-virtual {p2, p1}, Lׅ/bf1;->В(Ljava/lang/String;)Lׅ/ie;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const-string v2, " for pak="

    .line 81
    .line 82
    const-string v5, " entity="

    .line 83
    .line 84
    const-string v6, "ACTION_RELOAD_DATA table="

    .line 85
    .line 86
    invoke-static {v6, p1, v2, v1, v5}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    instance-of p1, p2, Lׅ/jh1;

    .line 101
    .line 102
    if-eqz p1, :cond_1

    .line 103
    .line 104
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const v1, 0x7f0d0034

    .line 109
    .line 110
    .line 111
    invoke-static {p1, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const v1, 0x7f0d00d1

    .line 116
    .line 117
    .line 118
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-interface {p1, v1, v0, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    iget-object p1, v4, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 124
    .line 125
    const v1, 0x7f0d0049

    .line 126
    .line 127
    .line 128
    invoke-interface {p1, v1, v0, v0, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_2
    :goto_0
    return-void

    .line 132
    :pswitch_0
    iget-object v3, p0, Lׅ/rc;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 133
    .line 134
    iget-object p1, v3, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 135
    .line 136
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    if-eqz v7, :cond_4

    .line 141
    .line 142
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    const/4 v2, 0x0

    .line 147
    const v4, 0x7f0d0307

    .line 148
    .line 149
    .line 150
    const/4 v8, 0x1

    .line 151
    sparse-switch v1, :sswitch_data_0

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :sswitch_0
    const-string p1, "com.glsx.boot.ACCOFF"

    .line 156
    .line 157
    :goto_1
    invoke-virtual {v7, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    goto :goto_2

    .line 162
    :sswitch_1
    const-string p1, "android.intent.action.ACTION_SHUTDOWN"

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :sswitch_2
    const-string p1, "android.intent.action.QUICKBOOT_POWEROFF"

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :sswitch_3
    const-string p2, "android.intent.action.SCREEN_ON"

    .line 169
    .line 170
    invoke-virtual {v7, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    if-eqz p2, :cond_3

    .line 175
    .line 176
    iput-boolean v8, v3, Lcom/maxmpz/app/base/BaseApplication;->о:Z

    .line 177
    .line 178
    invoke-interface {p1, v4, v8, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :sswitch_4
    const-string p1, "com.microntek.bootcheck"

    .line 183
    .line 184
    invoke-virtual {v7, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_3

    .line 189
    .line 190
    const-string p1, "class"

    .line 191
    .line 192
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    const-string p2, "poweroff"

    .line 197
    .line 198
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_4

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :sswitch_5
    const-string p2, "android.intent.action.SCREEN_OFF"

    .line 206
    .line 207
    invoke-virtual {v7, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result p2

    .line 211
    if-eqz p2, :cond_3

    .line 212
    .line 213
    iput-boolean v0, v3, Lcom/maxmpz/app/base/BaseApplication;->о:Z

    .line 214
    .line 215
    invoke-static {v3, v8}, Lׅ/oz1;->х(Landroid/content/Context;Z)V

    .line 216
    .line 217
    .line 218
    invoke-interface {p1, v4, v0, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_3
    :goto_2
    iput-boolean v8, v3, Lcom/maxmpz/app/base/BaseApplication;->o:Z

    .line 223
    .line 224
    iget-object v2, v3, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 225
    .line 226
    const/4 v5, 0x0

    .line 227
    const/4 v6, 0x0

    .line 228
    const v4, 0x7f0d03c4

    .line 229
    .line 230
    .line 231
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    iget-object p1, v3, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 235
    .line 236
    iget-object p1, p1, Lׅ/ex1;->y:Lׅ/bx1;

    .line 237
    .line 238
    check-cast p1, Lׅ/dx1;

    .line 239
    .line 240
    const p2, 0x7f0d0033

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, p2}, Lׅ/dx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    const p2, 0x7f0d00a1

    .line 248
    .line 249
    .line 250
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    if-nez p1, :cond_4

    .line 255
    .line 256
    invoke-static {v3, v8}, Lׅ/oz1;->х(Landroid/content/Context;Z)V

    .line 257
    .line 258
    .line 259
    :cond_4
    :goto_3
    return-void

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    :sswitch_data_0
    .sparse-switch
        -0x7ed8ea7f -> :sswitch_5
        -0x5fad1d55 -> :sswitch_4
        -0x56ac2893 -> :sswitch_3
        0x192e11cf -> :sswitch_2
        0x741706da -> :sswitch_1
        0x7c8546b3 -> :sswitch_0
    .end sparse-switch
.end method
