.class public final Lׅ/sc;
.super Landroid/content/BroadcastReceiver;
.source "_"


# instance fields
.field public final synthetic B:Lcom/auris/app/base/BaseApplication;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/app/base/BaseApplication;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/sc;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/sc;->B:Lcom/auris/app/base/BaseApplication;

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
    .locals 8

    .line 1
    iget p1, p0, Lׅ/sc;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "pak"

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    const-string v1, "com.auris.audioplayer.ACTION_ASK_FOR_DATA_PERMISSION"

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const-string v2, "BaseApplication"

    .line 29
    .line 30
    iget-object v3, p0, Lׅ/sc;->B:Lcom/auris/app/base/BaseApplication;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string p2, "ACTION_ASK_FOR_DATA_PERMISSION for pak="

    .line 37
    .line 38
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    iget-object p1, v3, Lcom/auris/app/base/BaseApplication;->С:Lcom/auris/audioplayer/rest/RestProvider;

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Lcom/auris/audioplayer/rest/RestProvider;->А(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const-string v1, "com.auris.audioplayer.ACTION_RELOAD_DATA"

    .line 60
    .line 61
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    const-string p1, "table"

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object p2, v3, Lcom/auris/app/base/BaseApplication;->p:Lׅ/mg1;

    .line 74
    .line 75
    invoke-virtual {p2, p1}, Lׅ/mg1;->В(Ljava/lang/String;)Lׅ/ie;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v1, " for pak="

    .line 80
    .line 81
    const-string v4, " entity="

    .line 82
    .line 83
    const-string v5, "ACTION_RELOAD_DATA table="

    .line 84
    .line 85
    invoke-static {v5, p1, v1, v0, v4}, Lׅ/su0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    instance-of p1, p2, Lׅ/ui1;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    if-eqz p1, :cond_1

    .line 103
    .line 104
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const v1, 0x7f0d0034

    .line 109
    .line 110
    .line 111
    invoke-static {p1, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface {p1, v1, v0, v0, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    iget-object p1, v3, Lcom/auris/widget/app/BasePowerWidgetApplication;->X:Lcom/auris/widget/MsgBus;

    .line 124
    .line 125
    const v1, 0x7f0d0049

    .line 126
    .line 127
    .line 128
    invoke-interface {p1, v1, v0, v0, p2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_2
    :goto_0
    return-void

    .line 132
    :pswitch_0
    iget-object v3, p0, Lׅ/sc;->B:Lcom/auris/app/base/BaseApplication;

    .line 133
    .line 134
    iget-object p1, v3, Lcom/auris/widget/app/BasePowerWidgetApplication;->X:Lcom/auris/widget/MsgBus;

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
    move-result v0

    .line 146
    const/4 v1, 0x0

    .line 147
    const v2, 0x7f0d0307

    .line 148
    .line 149
    .line 150
    const/4 v4, 0x1

    .line 151
    const/4 v5, 0x0

    .line 152
    sparse-switch v0, :sswitch_data_0

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :sswitch_0
    const-string p1, "com.glsx.boot.ACCOFF"

    .line 157
    .line 158
    :goto_1
    invoke-virtual {v7, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    goto :goto_2

    .line 163
    :sswitch_1
    const-string p1, "android.intent.action.ACTION_SHUTDOWN"

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :sswitch_2
    const-string p1, "android.intent.action.QUICKBOOT_POWEROFF"

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :sswitch_3
    const-string p2, "android.intent.action.SCREEN_ON"

    .line 170
    .line 171
    invoke-virtual {v7, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    if-eqz p2, :cond_3

    .line 176
    .line 177
    iput-boolean v4, v3, Lcom/auris/app/base/BaseApplication;->о:Z

    .line 178
    .line 179
    invoke-interface {p1, v2, v4, v5, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :sswitch_4
    const-string p1, "com.microntek.bootcheck"

    .line 184
    .line 185
    invoke-virtual {v7, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_3

    .line 190
    .line 191
    const-string p1, "class"

    .line 192
    .line 193
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    const-string p2, "poweroff"

    .line 198
    .line 199
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    if-eqz p1, :cond_4

    .line 204
    .line 205
    goto :goto_2

    .line 206
    :sswitch_5
    const-string p2, "android.intent.action.SCREEN_OFF"

    .line 207
    .line 208
    invoke-virtual {v7, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result p2

    .line 212
    if-eqz p2, :cond_3

    .line 213
    .line 214
    iput-boolean v5, v3, Lcom/auris/app/base/BaseApplication;->о:Z

    .line 215
    .line 216
    invoke-interface {p1, v2, v5, v5, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_3
    :goto_2
    iput-boolean v4, v3, Lcom/auris/app/base/BaseApplication;->o:Z

    .line 221
    .line 222
    iget-object v2, v3, Lcom/auris/widget/app/BasePowerWidgetApplication;->X:Lcom/auris/widget/MsgBus;

    .line 223
    .line 224
    const/4 v5, 0x0

    .line 225
    const/4 v6, 0x0

    .line 226
    const v4, 0x7f0d03c4

    .line 227
    .line 228
    .line 229
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_4
    :goto_3
    return-void

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 234
    .line 235
    .line 236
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
