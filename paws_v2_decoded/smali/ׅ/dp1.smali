.class public abstract Lׅ/dp1;
.super Lׅ/no1;
.source "_"


# instance fields
.field public final w:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/no1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    const p2, 0x7f0d04a6

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lׅ/dp1;->w:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    return-void
.end method

.method public static Z(Lׅ/dp1;Lׅ/dw1;ILjava/lang/String;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const/4 v5, 0x1

    .line 4
    const v2, 0x1010038

    .line 5
    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move v3, p2

    .line 9
    move-object v4, p3

    .line 10
    invoke-static/range {v0 .. v5}, Lׅ/h0;->В(Lׅ/dw1;Landroid/content/Context;IILjava/lang/String;Z)Lׅ/dw1;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final Y(Lׅ/dw1;Lׅ/f10;)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lׅ/g10;

    .line 3
    .line 4
    invoke-interface {v0}, Lׅ/g10;->В()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-interface {p2, v0}, Lׅ/f10;->B(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "\n"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v1, "\u25b2"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string v1, "\u25bc"

    .line 23
    .line 24
    :goto_0
    invoke-virtual {p1, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "  "

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const v0, 0x7f08097e

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    const v0, 0x7f08097f

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-interface {p2}, Lׅ/f10;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v2, "msg/bus_settings/msg_settings_toggle?arg1="

    .line 55
    .line 56
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget v2, p0, Lׅ/yq1;->A:I

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "&obj="

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance v1, Lׅ/sl;

    .line 77
    .line 78
    invoke-direct {v1, p2}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final a0(Lׅ/dw1;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-static {v0, p3}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    const-string v1, " \u2192 "

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v2, p3, v1}, Lׅ/z10;->g(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    :cond_0
    move-object p3, p1

    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    invoke-static {v1, p4, v2}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v3, v1, Lׅ/x10;->Н:Ljava/lang/String;

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-static {v3, v4}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {p2, v5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    move-object v5, v2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget v5, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 52
    .line 53
    invoke-virtual {p2, v5}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    :goto_0
    invoke-static {v3, v4}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {p2, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-eqz v5, :cond_c

    .line 66
    .line 67
    if-eqz p2, :cond_c

    .line 68
    .line 69
    iget p2, p2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 70
    .line 71
    invoke-static {p2, p3, v2}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 72
    .line 73
    .line 74
    move-result-wide p2

    .line 75
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-interface {p8, p2, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Lׅ/fz0;

    .line 84
    .line 85
    sget-object p3, Lׅ/fz0;->B:Lׅ/fz0;

    .line 86
    .line 87
    if-ne p2, p3, :cond_3

    .line 88
    .line 89
    const-string p7, "output_api"

    .line 90
    .line 91
    :cond_3
    invoke-virtual {v5, v0}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    new-instance p8, Lׅ/sl;

    .line 96
    .line 97
    const-string v1, "settings/audio_output_device_opts?device="

    .line 98
    .line 99
    const-string v2, "&no_backstack=1#"

    .line 100
    .line 101
    invoke-static {v1, p4, v2, p7}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    invoke-direct {p8, p4}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, p3, p8}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    const-string p3, "  "

    .line 112
    .line 113
    invoke-virtual {p1, p3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_a

    .line 121
    .line 122
    const-string p3, "\u2714"

    .line 123
    .line 124
    const p4, 0x7f0205cb

    .line 125
    .line 126
    .line 127
    if-eq p2, v4, :cond_8

    .line 128
    .line 129
    const/4 p5, 0x2

    .line 130
    if-eq p2, p5, :cond_7

    .line 131
    .line 132
    const/4 p3, 0x3

    .line 133
    const-string p4, "\u2715"

    .line 134
    .line 135
    const p5, 0x7f0205c9

    .line 136
    .line 137
    .line 138
    if-eq p2, p3, :cond_6

    .line 139
    .line 140
    const/4 p3, 0x4

    .line 141
    if-ne p2, p3, :cond_5

    .line 142
    .line 143
    if-eqz p6, :cond_4

    .line 144
    .line 145
    invoke-virtual {v0, p6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-static {v0}, Lׅ/qf0;->х(Landroid/content/Context;)Lׅ/jz1;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    invoke-virtual {p1, p2, p3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_4
    invoke-static {p0, p1, p5, p4}, Lׅ/dp1;->Z(Lׅ/dp1;Lׅ/dw1;ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_5
    new-instance p1, Lׅ/zm;

    .line 162
    .line 163
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 164
    .line 165
    .line 166
    throw p1

    .line 167
    :cond_6
    invoke-static {p0, p1, p5, p4}, Lׅ/dp1;->Z(Lׅ/dp1;Lׅ/dw1;ILjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_7
    invoke-static {p0, p1, p4, p3}, Lׅ/dp1;->Z(Lׅ/dp1;Lׅ/dw1;ILjava/lang/String;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_8
    if-eqz p5, :cond_9

    .line 176
    .line 177
    invoke-virtual {v0, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-static {v0}, Lׅ/qf0;->х(Landroid/content/Context;)Lׅ/jz1;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    invoke-virtual {p1, p2, p3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :cond_9
    invoke-static {p0, p1, p4, p3}, Lׅ/dp1;->Z(Lׅ/dp1;Lׅ/dw1;ILjava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :cond_a
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 194
    .line 195
    const/16 p3, 0x1a

    .line 196
    .line 197
    if-lt p2, p3, :cond_b

    .line 198
    .line 199
    const p2, 0x1010543

    .line 200
    .line 201
    .line 202
    const p5, 0x1010543

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_b
    const p2, 0x1010435

    .line 207
    .line 208
    .line 209
    const p5, 0x1010435

    .line 210
    .line 211
    .line 212
    :goto_1
    iget-object p4, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 213
    .line 214
    const/4 p8, 0x1

    .line 215
    const p6, 0x7f0205cd

    .line 216
    .line 217
    .line 218
    const-string p7, "\ud83d\udeab"

    .line 219
    .line 220
    move-object p3, p1

    .line 221
    invoke-static/range {p3 .. p8}, Lׅ/h0;->В(Lׅ/dw1;Landroid/content/Context;IILjava/lang/String;Z)Lׅ/dw1;

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_c
    move-object p3, p1

    .line 226
    const-string p1, "??"

    .line 227
    .line 228
    invoke-virtual {p3, p1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :goto_2
    const-string p1, "?"

    .line 233
    .line 234
    invoke-virtual {p3, p1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/yq1;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/dp1;->w:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V
    .locals 2

    .line 1
    if-eqz p6, :cond_0

    .line 2
    .line 3
    invoke-virtual {p6}, Landroid/preference/Preference;->getOrder()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iput v0, p0, Lׅ/no1;->q:I

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    new-instance p1, Lׅ/lz0;

    .line 13
    .line 14
    if-eqz p6, :cond_2

    .line 15
    .line 16
    invoke-virtual {p6}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p6

    .line 20
    if-nez p6, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v1, p4

    .line 24
    move-object p4, p2

    .line 25
    move p2, p3

    .line 26
    move-object p3, p6

    .line 27
    move p6, p5

    .line 28
    move-object p5, v1

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    :goto_1
    move p6, p5

    .line 31
    move-object p5, p4

    .line 32
    move-object p4, p2

    .line 33
    move p2, p3

    .line 34
    move-object p3, v0

    .line 35
    :goto_2
    invoke-direct/range {p1 .. p6}, Lׅ/lz0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const p3, 0x7f0d0034

    .line 45
    .line 46
    .line 47
    invoke-static {p2, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const p3, 0x7f0d00d2

    .line 52
    .line 53
    .line 54
    const/16 p4, 0x1001

    .line 55
    .line 56
    invoke-interface {p2, p3, p4, p7, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/dp1;->w:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/no1;->d()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 5

    .line 1
    const v0, 0x7f0d0092

    .line 2
    .line 3
    .line 4
    if-eq p2, v0, :cond_5

    .line 5
    .line 6
    const v0, 0x7f0d02c8

    .line 7
    .line 8
    .line 9
    if-eq p2, v0, :cond_5

    .line 10
    .line 11
    const v0, 0x7f0d04f1

    .line 12
    .line 13
    .line 14
    if-ne p2, v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    const v0, 0x7f0d0678

    .line 19
    .line 20
    .line 21
    if-ne p2, v0, :cond_6

    .line 22
    .line 23
    iget v0, p0, Lׅ/yq1;->A:I

    .line 24
    .line 25
    if-ne p3, v0, :cond_6

    .line 26
    .line 27
    instance-of v0, p5, Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    move-object v0, p5

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    :goto_0
    move-object v1, v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    goto :goto_0

    .line 38
    :goto_1
    instance-of v0, p0, Lׅ/g10;

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_4

    .line 43
    :cond_2
    if-nez v1, :cond_3

    .line 44
    .line 45
    goto :goto_4

    .line 46
    :cond_3
    :try_start_0
    move-object v0, p0

    .line 47
    check-cast v0, Lׅ/g10;

    .line 48
    .line 49
    invoke-interface {v0, v1}, Lׅ/g10;->А(Ljava/lang/String;)Lׅ/f10;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v2, p0

    .line 54
    check-cast v2, Lׅ/g10;

    .line 55
    .line 56
    invoke-interface {v2}, Lׅ/g10;->В()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {v0}, Lׅ/f10;->А()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x1

    .line 65
    shl-int v3, v4, v3

    .line 66
    .line 67
    and-int/2addr v2, v3

    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    move-object v2, p0

    .line 71
    check-cast v2, Lׅ/g10;

    .line 72
    .line 73
    move-object v3, p0

    .line 74
    check-cast v3, Lׅ/g10;

    .line 75
    .line 76
    invoke-interface {v3}, Lׅ/g10;->В()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-interface {v0}, Lׅ/f10;->В()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    not-int v0, v0

    .line 85
    and-int/2addr v0, v3

    .line 86
    invoke-interface {v2, v0}, Lׅ/g10;->B(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 96
    .line 97
    new-instance v2, Lׅ/qe1;

    .line 98
    .line 99
    const/16 v3, 0x9

    .line 100
    .line 101
    invoke-direct {v2, v3, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateResizeToInitialHeight(Lkotlin/jvm/functions/Function0;)V

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :catch_0
    move-exception v0

    .line 109
    goto :goto_2

    .line 110
    :cond_4
    move-object v2, p0

    .line 111
    check-cast v2, Lׅ/g10;

    .line 112
    .line 113
    move-object v3, p0

    .line 114
    check-cast v3, Lׅ/g10;

    .line 115
    .line 116
    invoke-interface {v3}, Lׅ/g10;->В()I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    invoke-interface {v0}, Lׅ/f10;->В()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    or-int/2addr v0, v3

    .line 125
    invoke-interface {v2, v0}, Lׅ/g10;->B(I)V

    .line 126
    .line 127
    .line 128
    const/4 v0, 0x7

    .line 129
    invoke-static {p0, v0}, Lׅ/no1;->U(Lׅ/no1;I)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :goto_2
    const-string v2, "SettingsHelperAudioOutputBase"

    .line 134
    .line 135
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_5
    :goto_3
    const/4 v0, 0x2

    .line 140
    invoke-static {p0, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 141
    .line 142
    .line 143
    :cond_6
    :goto_4
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method
