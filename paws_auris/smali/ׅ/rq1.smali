.class public abstract Lׅ/rq1;
.super Lׅ/bq1;
.source "_"


# instance fields
.field public final u:Lcom/auris/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/bq1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    const p2, 0x7f0d04a6

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lׅ/rq1;->u:Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final T(Lׅ/lw1;Lׅ/q20;)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Lׅ/r20;

    .line 3
    .line 4
    invoke-interface {v0}, Lׅ/r20;->В()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-interface {p2, v0}, Lׅ/q20;->B(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "\n"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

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
    invoke-virtual {p1, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "  "

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const v0, 0x7f0808ca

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
    const v0, 0x7f0808cb

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_2
    invoke-interface {p2}, Lׅ/q20;->getName()Ljava/lang/String;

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
    iget v2, p0, Lׅ/js1;->A:I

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
    new-instance v1, Lׅ/hm;

    .line 77
    .line 78
    invoke-direct {v1, p2}, Lׅ/g1;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final U(Lׅ/lw1;Lcom/auris/audioplayer/plugin/NativePluginManager;ILjava/lang/String;IILjava/lang/String;Lkotlin/jvm/functions/Function2;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-static {v0, p3}, Lׅ/i21;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    const-string v1, " \u2192 "

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v2, p3, v1}, Lׅ/l30;->f(Ljava/lang/String;IZ)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_d

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :cond_0
    invoke-static {v1, p4, v2}, Lׅ/l30;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/j30;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v3, v1, Lׅ/j30;->K:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    invoke-static {v3, v4}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {p2, v5}, Lcom/auris/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    move-object v5, v2

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget v5, v5, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 51
    .line 52
    invoke-virtual {p2, v5}, Lcom/auris/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/e61;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    :goto_0
    invoke-static {v3, v4}, Lׅ/u01;->K(Ljava/lang/String;Z)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {p2, v3}, Lcom/auris/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz v5, :cond_c

    .line 65
    .line 66
    if-eqz p2, :cond_c

    .line 67
    .line 68
    iget p2, p2, Lcom/auris/audioplayer/plugin/NativePluginInfo;->id:I

    .line 69
    .line 70
    invoke-static {p2, p3, v2}, Lcom/auris/audioplayer/plugin/OutputInternalHelper;->А(II[B)J

    .line 71
    .line 72
    .line 73
    move-result-wide p2

    .line 74
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-interface {p8, p2, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Lׅ/k01;

    .line 83
    .line 84
    sget-object p3, Lׅ/k01;->B:Lׅ/k01;

    .line 85
    .line 86
    if-ne p2, p3, :cond_2

    .line 87
    .line 88
    const-string p7, "output_api"

    .line 89
    .line 90
    :cond_2
    invoke-virtual {v5, v0}, Lׅ/e61;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    new-instance p8, Lׅ/hm;

    .line 95
    .line 96
    const-string v1, "settings/audio_output_device_opts?device="

    .line 97
    .line 98
    const-string v2, "&no_backstack=1#"

    .line 99
    .line 100
    invoke-static {v1, p4, v2, p7}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    invoke-direct {p8, p4}, Lׅ/g1;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p3, p8}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const-string p3, "  "

    .line 111
    .line 112
    invoke-virtual {p1, p3}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_b

    .line 120
    .line 121
    const-string p3, "\u2714"

    .line 122
    .line 123
    const p4, 0x3f8ccccd    # 1.1f

    .line 124
    .line 125
    .line 126
    if-eq p2, v4, :cond_9

    .line 127
    .line 128
    const/4 p5, 0x2

    .line 129
    if-eq p2, p5, :cond_8

    .line 130
    .line 131
    const/4 p3, 0x3

    .line 132
    const/high16 p5, 0x3f800000    # 1.0f

    .line 133
    .line 134
    const-string p7, "\u2716\ufe0f"

    .line 135
    .line 136
    const-string p8, "\u26cc"

    .line 137
    .line 138
    const/16 v1, 0x17

    .line 139
    .line 140
    if-eq p2, p3, :cond_6

    .line 141
    .line 142
    const/4 p3, 0x4

    .line 143
    if-ne p2, p3, :cond_5

    .line 144
    .line 145
    if-eqz p6, :cond_3

    .line 146
    .line 147
    invoke-virtual {v0, p6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-static {v0}, Lׅ/hg0;->х(Landroid/content/Context;)Lׅ/iz1;

    .line 152
    .line 153
    .line 154
    move-result-object p3

    .line 155
    invoke-virtual {p1, p2, p3}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_3
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 160
    .line 161
    if-lt p2, v1, :cond_4

    .line 162
    .line 163
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 164
    .line 165
    invoke-direct {p2, p4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, p8, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_4
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 173
    .line 174
    invoke-direct {p2, p5}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, p7, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_5
    new-instance p1, Lׅ/qn;

    .line 182
    .line 183
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 184
    .line 185
    .line 186
    throw p1

    .line 187
    :cond_6
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 188
    .line 189
    if-lt p2, v1, :cond_7

    .line 190
    .line 191
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 192
    .line 193
    invoke-direct {p2, p4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, p8, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_7
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 201
    .line 202
    invoke-direct {p2, p5}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, p7, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_8
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 210
    .line 211
    invoke-direct {p2, p4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, p3, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_9
    if-eqz p5, :cond_a

    .line 219
    .line 220
    invoke-virtual {v0, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-static {v0}, Lׅ/hg0;->х(Landroid/content/Context;)Lׅ/iz1;

    .line 225
    .line 226
    .line 227
    move-result-object p3

    .line 228
    invoke-virtual {p1, p2, p3}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_a
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 233
    .line 234
    invoke-direct {p2, p4}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, p3, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_b
    new-instance p2, Landroid/text/style/RelativeSizeSpan;

    .line 242
    .line 243
    const/high16 p3, 0x3f400000    # 0.75f

    .line 244
    .line 245
    invoke-direct {p2, p3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 246
    .line 247
    .line 248
    const-string p3, "\u274c"

    .line 249
    .line 250
    invoke-virtual {p1, p3, p2}, Lׅ/lw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :cond_c
    const-string p2, "??"

    .line 255
    .line 256
    invoke-virtual {p1, p2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_d
    :goto_1
    const-string p2, "?"

    .line 261
    .line 262
    invoke-virtual {p1, p2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    return-void
.end method

.method public final V(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V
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
    iput v0, p0, Lׅ/bq1;->m:I

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    new-instance p1, Lׅ/p01;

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
    invoke-direct/range {p1 .. p6}, Lׅ/p01;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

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
    invoke-static {p2, p3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface {p2, p3, p4, p7, p1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/js1;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/rq1;->u:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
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
    iget v0, p0, Lׅ/js1;->A:I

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
    instance-of v0, p0, Lׅ/r20;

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
    check-cast v0, Lׅ/r20;

    .line 48
    .line 49
    invoke-interface {v0, v1}, Lׅ/r20;->А(Ljava/lang/String;)Lׅ/q20;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v2, p0

    .line 54
    check-cast v2, Lׅ/r20;

    .line 55
    .line 56
    invoke-interface {v2}, Lׅ/r20;->В()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {v0}, Lׅ/q20;->А()I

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
    check-cast v2, Lׅ/r20;

    .line 72
    .line 73
    move-object v3, p0

    .line 74
    check-cast v3, Lׅ/r20;

    .line 75
    .line 76
    invoke-interface {v3}, Lׅ/r20;->В()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-interface {v0}, Lׅ/q20;->В()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    not-int v0, v0

    .line 85
    and-int/2addr v0, v3

    .line 86
    invoke-interface {v2, v0}, Lׅ/r20;->B(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 96
    .line 97
    new-instance v2, Lׅ/fg1;

    .line 98
    .line 99
    const/4 v3, 0x7

    .line 100
    invoke-direct {v2, v3, p0}, Lׅ/fg1;-><init>(ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/RawTextPreference;->animateResizeToInitialHeight(Lkotlin/jvm/functions/Function0;)V

    .line 104
    .line 105
    .line 106
    goto :goto_4

    .line 107
    :catch_0
    move-exception v0

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    move-object v2, p0

    .line 110
    check-cast v2, Lׅ/r20;

    .line 111
    .line 112
    move-object v3, p0

    .line 113
    check-cast v3, Lׅ/r20;

    .line 114
    .line 115
    invoke-interface {v3}, Lׅ/r20;->В()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    invoke-interface {v0}, Lׅ/q20;->В()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    or-int/2addr v0, v3

    .line 124
    invoke-interface {v2, v0}, Lׅ/r20;->B(I)V

    .line 125
    .line 126
    .line 127
    const/4 v0, 0x7

    .line 128
    invoke-static {p0, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :goto_2
    const-string v2, "SettingsHelperAudioOutputBase"

    .line 133
    .line 134
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_5
    :goto_3
    const/4 v0, 0x2

    .line 139
    invoke-static {p0, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_4
    invoke-super/range {p0 .. p5}, Lׅ/js1;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public с()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rq1;->u:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/bq1;->с()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
