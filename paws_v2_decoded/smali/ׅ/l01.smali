.class public final Lׅ/l01;
.super Lׅ/es0;
.source "_"


# instance fields
.field public X:J

.field public final synthetic x:Lׅ/m01;

.field public final synthetic y:Lׅ/ls0;

.field public final Х:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lׅ/m01;Lׅ/ls0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/es0;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string p1, "PSMediaSessionHelper.Callback"

    .line 9
    .line 10
    iput-object p1, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Intent;)Z
    .locals 2

    .line 1
    const-string v0, "android.intent.extra.PACKAGE_NAME"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 10
    .line 11
    invoke-static {v1}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 19
    .line 20
    iget-object v0, v0, Lׅ/m01;->B:Lׅ/e01;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v1}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 31
    .line 32
    .line 33
    return v1
.end method

.method public final B(Ljava/lang/String;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_d

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 4
    .line 5
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "CUSTOM_ACTION="

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    iget-object v3, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v2, v3, v1, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lׅ/p20;->A0:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    sget-object v1, Lׅ/p20;->w2:Lׅ/mt1;

    .line 29
    .line 30
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x0

    .line 36
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v5, 0x0

    .line 41
    iget-object v6, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 42
    .line 43
    sparse-switch v1, :sswitch_data_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_1

    .line 47
    .line 48
    :sswitch_0
    const-string v0, "STOP_SERVICE"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_1

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_1
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 59
    .line 60
    const/16 v0, 0x64

    .line 61
    .line 62
    invoke-virtual {p1, v0, v5, v2, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :sswitch_1
    const-string v0, "LIKE"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_2

    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_2
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 77
    .line 78
    const/16 v0, 0x12

    .line 79
    .line 80
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :sswitch_2
    const-string v0, "TOGGLE_RATING"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_3

    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_3
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 95
    .line 96
    const/16 v0, 0x15

    .line 97
    .line 98
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :sswitch_3
    const-string v0, "PREV_CAT"

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-nez p1, :cond_4

    .line 109
    .line 110
    goto/16 :goto_1

    .line 111
    .line 112
    :cond_4
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 113
    .line 114
    const/4 v0, 0x7

    .line 115
    invoke-virtual {p1, v0, v5, v2, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :sswitch_4
    const-string v0, "SEEK_JUMP_FORWARD"

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-nez p1, :cond_5

    .line 126
    .line 127
    goto/16 :goto_1

    .line 128
    .line 129
    :cond_5
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 130
    .line 131
    const/16 v0, 0x16

    .line 132
    .line 133
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :sswitch_5
    const-string v0, "SEEK_JUMP_BACKWARD"

    .line 138
    .line 139
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-nez p1, :cond_6

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 147
    .line 148
    const/16 v0, 0x17

    .line 149
    .line 150
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :sswitch_6
    const-string v1, "SHUFFLE"

    .line 155
    .line 156
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_7

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_7
    invoke-static {v3, v0, p1}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_8

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_8
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 171
    .line 172
    const/16 v0, 0x9

    .line 173
    .line 174
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :sswitch_7
    const-string v0, "UNLIKE"

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-nez p1, :cond_9

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_9
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 188
    .line 189
    const/16 v0, 0x13

    .line 190
    .line 191
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :sswitch_8
    const-string v1, "REPEAT"

    .line 196
    .line 197
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-nez v1, :cond_a

    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_a
    invoke-static {v3, v0, p1}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-eqz p1, :cond_b

    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_b
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 212
    .line 213
    const/16 v0, 0x8

    .line 214
    .line 215
    invoke-virtual {p1, v0, v5, v4, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :sswitch_9
    const-string v0, "NEXT_CAT"

    .line 220
    .line 221
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    if-nez p1, :cond_c

    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_c
    iget-object p1, v6, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 229
    .line 230
    const/4 v0, 0x6

    .line 231
    invoke-virtual {p1, v0, v5, v2, v3}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_d
    :goto_1
    return-void

    .line 235
    :sswitch_data_0
    .sparse-switch
        -0x7c5ffb96 -> :sswitch_9
        -0x7020de65 -> :sswitch_8
        -0x6a854250 -> :sswitch_7
        -0x59af2d27 -> :sswitch_6
        -0x43e544b3 -> :sswitch_5
        -0x1e1d7605 -> :sswitch_4
        -0x1d3c8456 -> :sswitch_3
        -0x1c493318 -> :sswitch_2
        0x23a797 -> :sswitch_1
        0x3f4ed758 -> :sswitch_0
    .end sparse-switch
.end method

.method public final H(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 8
    .line 9
    const-string v2, "onSetShuffleMode"

    .line 10
    .line 11
    invoke-static {v1, v0, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v1, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 19
    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v4, "shuffleMode="

    .line 23
    .line 24
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v4, " "

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-static {v3, v1, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    if-ne p1, v0, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 50
    .line 51
    iget-object v1, v1, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 52
    .line 53
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 54
    .line 55
    iget-object v1, v1, Lׅ/o11;->К:Lׅ/m22;

    .line 56
    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    iget-boolean v1, v1, Lׅ/m22;->d:Z

    .line 60
    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    const/4 p1, 0x1

    .line 64
    :cond_1
    const/4 v1, -0x1

    .line 65
    const/4 v2, 0x0

    .line 66
    if-eq p1, v1, :cond_2

    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    if-eq p1, v3, :cond_4

    .line 71
    .line 72
    if-eq p1, v0, :cond_3

    .line 73
    .line 74
    :cond_2
    const/4 v3, 0x0

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 v3, 0x2

    .line 77
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 78
    const v0, 0x7f0d00d9

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0, v3, v2, p1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final K(Landroid/support/v4/media/RatingCompat;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v3, "rating="

    .line 12
    .line 13
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, " "

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x1

    .line 32
    const-string v3, "onSetRating"

    .line 33
    .line 34
    invoke-static {v2, v0, v3, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 38
    .line 39
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 40
    .line 41
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/o11;->К:Lׅ/m22;

    .line 44
    .line 45
    if-eqz v0, :cond_5

    .line 46
    .line 47
    invoke-virtual {v0}, Lׅ/m22;->p()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_5

    .line 52
    .line 53
    iget v1, p1, Landroid/support/v4/media/RatingCompat;->A:F

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    cmpl-float v5, v1, v3

    .line 58
    .line 59
    if-ltz v5, :cond_3

    .line 60
    .line 61
    iget v5, p1, Landroid/support/v4/media/RatingCompat;->B:I

    .line 62
    .line 63
    const/4 v6, 0x5

    .line 64
    const/high16 v7, 0x3f800000    # 1.0f

    .line 65
    .line 66
    packed-switch v5, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    goto :goto_4

    .line 70
    :pswitch_0
    const/4 p1, 0x6

    .line 71
    if-ne v5, p1, :cond_0

    .line 72
    .line 73
    cmpl-float p1, v1, v3

    .line 74
    .line 75
    if-ltz p1, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const/high16 v1, -0x40800000    # -1.0f

    .line 79
    .line 80
    :goto_0
    const/high16 p1, 0x42c80000    # 100.0f

    .line 81
    .line 82
    div-float/2addr v1, p1

    .line 83
    const/high16 p1, 0x40a00000    # 5.0f

    .line 84
    .line 85
    mul-float v1, v1, p1

    .line 86
    .line 87
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    goto :goto_3

    .line 92
    :pswitch_1
    invoke-virtual {p1}, Landroid/support/v4/media/RatingCompat;->В()F

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    float-to-int v2, p1

    .line 97
    goto :goto_3

    .line 98
    :pswitch_2
    invoke-virtual {p1}, Landroid/support/v4/media/RatingCompat;->В()F

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    const/high16 v1, 0x40800000    # 4.0f

    .line 103
    .line 104
    div-float/2addr p1, v1

    .line 105
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    goto :goto_3

    .line 110
    :pswitch_3
    invoke-virtual {p1}, Landroid/support/v4/media/RatingCompat;->В()F

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    const/high16 v1, 0x40400000    # 3.0f

    .line 115
    .line 116
    div-float/2addr p1, v1

    .line 117
    invoke-static {p1}, Lkotlin/math/MathKt;->А(F)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    goto :goto_3

    .line 122
    :pswitch_4
    const/4 p1, 0x2

    .line 123
    if-eq v5, p1, :cond_1

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_1
    cmpl-float p1, v1, v7

    .line 127
    .line 128
    if-nez p1, :cond_4

    .line 129
    .line 130
    :goto_1
    const/4 v2, 0x5

    .line 131
    goto :goto_3

    .line 132
    :pswitch_5
    if-eq v5, v2, :cond_2

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_2
    cmpl-float p1, v1, v7

    .line 136
    .line 137
    if-nez p1, :cond_3

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    :goto_2
    :pswitch_6
    const/4 v2, 0x0

    .line 141
    :cond_4
    :goto_3
    iget-object p1, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 142
    .line 143
    iget-object p1, p1, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 144
    .line 145
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 146
    .line 147
    const v1, 0x7f0d0037

    .line 148
    .line 149
    .line 150
    invoke-static {p1, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iget-wide v0, v0, Lׅ/m22;->В:J

    .line 155
    .line 156
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const v1, 0x7f0d0022

    .line 161
    .line 162
    .line 163
    invoke-interface {p1, v1, v2, v4, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_5
    :goto_4
    return-void

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final O(IIILandroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/m01;->А:Lׅ/uz0;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lׅ/bt;->handleMessage(Landroid/os/Message;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->recycle()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final P()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "onSkipToPrevious"

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 16
    .line 17
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 32
    .line 33
    const/4 v3, 0x5

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v0, v3, v4, v1, v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 6

    .line 1
    const-string v0, "shf"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, " "

    .line 10
    .line 11
    const-string v3, "mediaId="

    .line 12
    .line 13
    invoke-static {v3, p1, v2, v1}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x1

    .line 18
    iget-object v4, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 19
    .line 20
    const-string v5, "onPlay"

    .line 21
    .line 22
    invoke-static {v2, v4, v5, v1}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    invoke-static {p1}, Lׅ/fk1;->О(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    sget-object v2, Lׅ/y61;->В:Landroid/net/Uri;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-static {v1}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Lׅ/vp0;->С(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    :goto_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-eqz v2, :cond_1

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_2

    .line 77
    .line 78
    :cond_1
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v2, "0"

    .line 83
    .line 84
    invoke-virtual {v1, v0, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_2
    const v0, 0x7f0d00ca

    .line 93
    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    invoke-virtual {p0, v0, v2, v2, v1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {v4, p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final p()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "onStop"

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->x()Z

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    const/4 v1, 0x0

    .line 24
    const v2, 0x7f0d00cc

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {p0, v2, v3, v0, v1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 29
    .line 30
    .line 31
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
    iget-object p1, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 21
    .line 22
    iget-object p1, p1, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 25
    .line 26
    const p2, 0x7f0d0037

    .line 27
    .line 28
    .line 29
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const v3, 0x7f0d0083

    .line 36
    .line 37
    .line 38
    move-object v2, p0

    .line 39
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final y(Landroid/net/Uri;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "uri="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, " "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x1

    .line 30
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 31
    .line 32
    const-string v3, "onPlayFromUri"

    .line 33
    .line 34
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0d00ca

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p0, v0, v1, v1, p1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final А()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "onFastForward"

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/16 v0, 0x2710

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const v3, 0x7f0d0316

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v3, v1, v0, v2}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final К(J)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "pos="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, " "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x1

    .line 30
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 31
    .line 32
    const-string v3, "onSeekTo"

    .line 33
    .line 34
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    long-to-int p2, p1

    .line 38
    const/4 p1, 0x0

    .line 39
    const v0, 0x7f0d00d3

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0, p2, v1, p1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final Н(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 8
    .line 9
    const-string v2, "onSetRepeatMode"

    .line 10
    .line 11
    invoke-static {v1, v0, v2}, Lׅ/s21;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v4, "repeatMode="

    .line 21
    .line 22
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v3, 0x1

    .line 41
    invoke-static {v3, v1, v2, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, -0x1

    .line 45
    const/4 v1, 0x0

    .line 46
    if-eq p1, v0, :cond_1

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    if-eq p1, v3, :cond_3

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    if-eq p1, v2, :cond_2

    .line 55
    .line 56
    if-eq p1, v0, :cond_4

    .line 57
    .line 58
    :cond_1
    const/4 v3, 0x0

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    const/4 v3, 0x2

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    const/4 v3, 0x3

    .line 63
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 64
    const v0, 0x7f0d00d8

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v0, v3, v1, p1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final Р()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "onSkipToNext"

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 16
    .line 17
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    :goto_0
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 32
    .line 33
    const/4 v3, 0x4

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v0, v3, v4, v1, v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final Х()V
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lׅ/l01;->X:J

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 8
    .line 9
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x1

    .line 14
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 15
    .line 16
    const-string v3, "onPlay"

    .line 17
    .line 18
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lׅ/p20;->A0:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v0, Lׅ/p20;->w2:Lׅ/mt1;

    .line 28
    .line 29
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v1, 0x0

    .line 35
    :goto_0
    iget-object v0, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 36
    .line 37
    iget-object v0, v0, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v0, v3, v4, v1, v2}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final р(J)V
    .locals 5

    .line 1
    const-wide/32 v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-long/2addr v0, p1

    .line 5
    long-to-int v1, v0

    .line 6
    const/4 v0, 0x1

    .line 7
    sub-int/2addr v1, v0

    .line 8
    iget-object v2, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 9
    .line 10
    invoke-static {v2}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v4, "pos="

    .line 17
    .line 18
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v4, " "

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iget-object v3, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 37
    .line 38
    const-string v4, "onSkipToQueueItem"

    .line 39
    .line 40
    invoke-static {v0, v3, v4, v2}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    if-ltz v1, :cond_0

    .line 44
    .line 45
    const p1, 0x7f0d00cb

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-virtual {p0, p1, v1, v0, p2}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    const-string v2, "onSkipToQueueItem bad id="

    .line 56
    .line 57
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p1, " pos="

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final у()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 9
    .line 10
    const-string v3, "onRewind"

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/16 v0, 0x2710

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const v2, 0x7f0d0316

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-virtual {p0, v2, v3, v0, v1}, Lׅ/l01;->O(IIILandroid/net/Uri;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final х()V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/l01;->y:Lׅ/ls0;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/s21;->a(Lׅ/ls0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lׅ/l01;->X:J

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/l01;->Х:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const-wide/16 v5, 0x0

    .line 13
    .line 14
    cmp-long v7, v1, v5

    .line 15
    .line 16
    if-eqz v7, :cond_0

    .line 17
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    iget-wide v7, p0, Lׅ/l01;->X:J

    .line 23
    .line 24
    sub-long/2addr v1, v7

    .line 25
    const-wide/16 v7, 0x320

    .line 26
    .line 27
    cmp-long v9, v1, v7

    .line 28
    .line 29
    if-gtz v9, :cond_0

    .line 30
    .line 31
    const-string v1, "com.google.android.projection.gearhead"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const-string v1, "onPause AA IGNORE"

    .line 40
    .line 41
    invoke-static {v4, v3, v1, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iput-wide v5, p0, Lׅ/l01;->X:J

    .line 46
    .line 47
    const-string v1, "onPause"

    .line 48
    .line 49
    invoke-static {v4, v3, v1, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sget-object v1, Lׅ/p20;->A0:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    sget-object v1, Lׅ/p20;->w2:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v4, 0x0

    .line 66
    :goto_0
    iget-object v1, p0, Lׅ/l01;->x:Lׅ/m01;

    .line 67
    .line 68
    iget-object v1, v1, Lׅ/m01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 69
    .line 70
    const-string v2, " "

    .line 71
    .line 72
    invoke-static {v3, v2, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    const/4 v2, 0x2

    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-virtual {v1, v2, v3, v4, v0}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->О(ILandroid/content/Intent;ZLjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
