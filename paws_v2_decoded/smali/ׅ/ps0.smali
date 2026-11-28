.class public final Lׅ/ps0;
.super Lׅ/es0;
.source "_"


# instance fields
.field public final synthetic Х:Lׅ/qs0;


# direct methods
.method public constructor <init>(Lׅ/qs0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 2
    .line 3
    invoke-direct {p0}, Lׅ/es0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 4
    .line 5
    if-eqz p1, :cond_b

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "CUSTOM_ACTION="

    .line 12
    .line 13
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x1

    .line 18
    const-string v4, "MediaSessionWrapper"

    .line 19
    .line 20
    invoke-static {v3, v4, v2, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, -0x1

    .line 29
    sparse-switch v2, :sswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :sswitch_0
    const-string v2, "STOP_SERVICE"

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v6, 0x7

    .line 44
    goto :goto_0

    .line 45
    :sswitch_1
    const-string v2, "LIKE"

    .line 46
    .line 47
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v6, 0x6

    .line 55
    goto :goto_0

    .line 56
    :sswitch_2
    const-string v2, "TOGGLE_RATING"

    .line 57
    .line 58
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 v6, 0x5

    .line 66
    goto :goto_0

    .line 67
    :sswitch_3
    const-string v2, "SEEK_JUMP_FORWARD"

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_3

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 v6, 0x4

    .line 77
    goto :goto_0

    .line 78
    :sswitch_4
    const-string v2, "SEEK_JUMP_BACKWARD"

    .line 79
    .line 80
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-nez p1, :cond_4

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    const/4 v6, 0x3

    .line 88
    goto :goto_0

    .line 89
    :sswitch_5
    const-string v2, "SHUFFLE"

    .line 90
    .line 91
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_5

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    const/4 v6, 0x2

    .line 99
    goto :goto_0

    .line 100
    :sswitch_6
    const-string v2, "UNLIKE"

    .line 101
    .line 102
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_6

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_6
    const/4 v6, 0x1

    .line 110
    goto :goto_0

    .line 111
    :sswitch_7
    const-string v2, "REPEAT"

    .line 112
    .line 113
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_7

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_7
    const/4 v6, 0x0

    .line 121
    :goto_0
    const/4 p1, 0x0

    .line 122
    const-string v2, "onSetRepeatMode"

    .line 123
    .line 124
    packed-switch v6, :pswitch_data_0

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :pswitch_0
    sget-object v1, Lׅ/p20;->A0:Lׅ/mt1;

    .line 129
    .line 130
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 131
    .line 132
    if-eqz v1, :cond_8

    .line 133
    .line 134
    sget-object v1, Lׅ/p20;->w2:Lׅ/mt1;

    .line 135
    .line 136
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 137
    .line 138
    if-eqz v1, :cond_8

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_8
    const/4 v3, 0x0

    .line 142
    :goto_1
    const/16 v1, 0x64

    .line 143
    .line 144
    invoke-static {v0, v1, v3, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :pswitch_1
    const/16 v1, 0x12

    .line 149
    .line 150
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :pswitch_2
    const/16 v1, 0x15

    .line 155
    .line 156
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :pswitch_3
    const/16 v1, 0x16

    .line 161
    .line 162
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_4
    const/16 v1, 0x17

    .line 167
    .line 168
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :pswitch_5
    invoke-static {v4, v1, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_9

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_9
    const/16 v1, 0x9

    .line 180
    .line 181
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_6
    const/16 v1, 0x13

    .line 186
    .line 187
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :pswitch_7
    invoke-static {v4, v1, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_a

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_a
    const/16 v1, 0x8

    .line 199
    .line 200
    invoke-static {v0, v1, v5, p1}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 201
    .line 202
    .line 203
    :cond_b
    :goto_2
    return-void

    .line 204
    nop

    .line 205
    :sswitch_data_0
    .sparse-switch
        -0x7020de65 -> :sswitch_7
        -0x6a854250 -> :sswitch_6
        -0x59af2d27 -> :sswitch_5
        -0x43e544b3 -> :sswitch_4
        -0x1e1d7605 -> :sswitch_3
        -0x1c493318 -> :sswitch_2
        0x23a797 -> :sswitch_1
        0x3f4ed758 -> :sswitch_0
    .end sparse-switch

    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final H(I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "MediaSessionWrapper"

    .line 6
    .line 7
    const-string v2, "onSetShuffleMode"

    .line 8
    .line 9
    invoke-static {v1, v0, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v4, "shuffleMode="

    .line 19
    .line 20
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v4, " "

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-static {v3, v1, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroid/os/Bundle;

    .line 43
    .line 44
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v1, -0x1

    .line 48
    const/4 v2, 0x0

    .line 49
    if-eq p1, v1, :cond_1

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    if-eq p1, v3, :cond_2

    .line 54
    .line 55
    const/4 v3, 0x2

    .line 56
    if-eq p1, v3, :cond_2

    .line 57
    .line 58
    :cond_1
    const/4 v3, 0x0

    .line 59
    :cond_2
    const-string p1, "shuffle"

    .line 60
    .line 61
    invoke-virtual {v0, p1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 65
    .line 66
    iget-object p1, p1, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 67
    .line 68
    const/16 v1, 0x9

    .line 69
    .line 70
    invoke-static {p1, v1, v2, v0}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final O()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/qs0;->В:Lׅ/ls0;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final P()V
    .locals 4

    .line 1
    const-string v0, "onSkipToPrevious"

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "MediaSessionWrapper"

    .line 9
    .line 10
    invoke-static {v2, v3, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 29
    .line 30
    iget-object v0, v0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x3

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x5

    .line 37
    invoke-static {v0, v3, v1, v2}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final x(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/os/BaseBundle;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "query"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    move-object v6, p2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v6, p1

    .line 20
    :goto_0
    iget-object p1, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 21
    .line 22
    iget-object p1, p1, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 23
    .line 24
    const p2, 0x7f0d0037

    .line 25
    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    const v3, 0x7f0d0083

    .line 34
    .line 35
    .line 36
    move-object v2, p0

    .line 37
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final Н(I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "MediaSessionWrapper"

    .line 6
    .line 7
    const-string v2, "onSetRepeatMode"

    .line 8
    .line 9
    invoke-static {v1, v0, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v4, "repeatMode="

    .line 19
    .line 20
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v4, " "

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-static {v3, v1, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroid/os/Bundle;

    .line 43
    .line 44
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 45
    .line 46
    .line 47
    const/4 v1, -0x1

    .line 48
    const/4 v2, 0x0

    .line 49
    if-eq p1, v1, :cond_1

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    const/4 v1, 0x3

    .line 54
    if-eq p1, v3, :cond_3

    .line 55
    .line 56
    const/4 v4, 0x2

    .line 57
    if-eq p1, v4, :cond_2

    .line 58
    .line 59
    if-eq p1, v1, :cond_4

    .line 60
    .line 61
    :cond_1
    const/4 v3, 0x0

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v3, 0x2

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/4 v3, 0x3

    .line 66
    :cond_4
    :goto_0
    const-string p1, "repeat"

    .line 67
    .line 68
    invoke-virtual {v0, p1, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 72
    .line 73
    iget-object p1, p1, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 74
    .line 75
    const/16 v1, 0x8

    .line 76
    .line 77
    invoke-static {p1, v1, v2, v0}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final Р()V
    .locals 4

    .line 1
    const-string v0, "onSkipToNext"

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "MediaSessionWrapper"

    .line 9
    .line 10
    invoke-static {v2, v3, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 29
    .line 30
    iget-object v0, v0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x4

    .line 37
    invoke-static {v0, v3, v1, v2}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final Х()V
    .locals 4

    .line 1
    const-string v0, "onPlay"

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "MediaSessionWrapper"

    .line 9
    .line 10
    invoke-static {v2, v3, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 30
    .line 31
    const/4 v1, 0x3

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {v0, v1, v2, v3}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final х()V
    .locals 4

    .line 1
    const-string v0, "onPause"

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ps0;->O()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v3, "MediaSessionWrapper"

    .line 9
    .line 10
    invoke-static {v2, v3, v0, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 20
    .line 21
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    iget-object v0, p0, Lׅ/ps0;->Х:Lׅ/qs0;

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/qs0;->B:Lcom/maxmpz/audioplayer/Application;

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {v0, v1, v2, v3}, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В(Landroid/content/Context;IILandroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
