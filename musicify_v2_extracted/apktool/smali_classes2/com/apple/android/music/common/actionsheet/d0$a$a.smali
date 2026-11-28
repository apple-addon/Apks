.class public final Lcom/apple/android/music/common/actionsheet/d0$a$a;
.super Lcom/apple/android/music/common/actionsheet/d0$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/d0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-nez p0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 v0, 0x4

    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    const-string p0, "EndOfPlaylist"

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    :goto_1
    if-nez p0, :cond_3

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/4 p1, 0x3

    .line 34
    if-ne p0, p1, :cond_4

    .line 35
    .line 36
    const-string p0, "EndOfAlbum"

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_4
    :goto_2
    const-string p0, "EndOfContainer"

    .line 40
    .line 41
    return-object p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object p0

    .line 11
    :cond_1
    :goto_0
    const-string p0, ""

    .line 12
    .line 13
    return-object p0
.end method

.method public final r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const-string v1, "getString(...)"

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x4

    .line 23
    if-ne v2, v3, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const p1, 0x7f140a2a

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_2
    :goto_1
    if-nez v0, :cond_3

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v2, 0x3

    .line 48
    if-ne v0, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const p1, 0x7f140a27

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_4
    :goto_2
    if-eqz p1, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 68
    .line 69
    .line 70
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const p1, 0x7f140a2c

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 9
    .line 10
    .line 11
    :cond_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move-object v1, v0

    .line 27
    :goto_0
    const/4 v2, 0x4

    .line 28
    const/4 v3, 0x3

    .line 29
    if-nez v1, :cond_3

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eq v4, v2, :cond_7

    .line 37
    .line 38
    :goto_1
    if-nez v1, :cond_4

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-ne v1, v3, :cond_5

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_5
    :goto_2
    if-eqz p2, :cond_6

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 51
    .line 52
    .line 53
    :cond_6
    sget-object p2, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 54
    .line 55
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/SleepTimer;->setTimerEndofEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p2, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 84
    .line 85
    sget-object v1, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/d0$a$a;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_7
    :goto_3
    if-eqz p2, :cond_8

    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    :cond_8
    if-eqz p2, :cond_9

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-nez v1, :cond_c

    .line 110
    .line 111
    :cond_9
    if-eqz p2, :cond_b

    .line 112
    .line 113
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-ne v1, v3, :cond_b

    .line 118
    .line 119
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 120
    .line 121
    if-eqz v1, :cond_a

    .line 122
    .line 123
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_a
    move-object p1, v0

    .line 127
    :goto_4
    if-eqz p1, :cond_b

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-eqz p1, :cond_b

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    goto :goto_5

    .line 140
    :cond_b
    move-object v1, v0

    .line 141
    :cond_c
    :goto_5
    sget-object p1, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 142
    .line 143
    sget-object v4, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 144
    .line 145
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {p1, v4}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-virtual {v4, p2}, Lcom/apple/android/music/playback/SleepTimer;->setTimerEndofEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 154
    .line 155
    .line 156
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {p1, v4}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 165
    .line 166
    .line 167
    if-nez v1, :cond_13

    .line 168
    .line 169
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 174
    .line 175
    if-eqz p2, :cond_d

    .line 176
    .line 177
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :cond_d
    if-nez v0, :cond_e

    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_e
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-ne v1, v2, :cond_f

    .line 193
    .line 194
    sget-object p2, LW7/d$c;->SLEEPTIMER_END_OF_PLAYLIST:LW7/d$c;

    .line 195
    .line 196
    goto :goto_8

    .line 197
    :cond_f
    :goto_6
    if-nez v0, :cond_10

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_10
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-ne v0, v3, :cond_11

    .line 205
    .line 206
    sget-object p2, LW7/d$c;->SLEEPTIMER_END_OF_ALBUM:LW7/d$c;

    .line 207
    .line 208
    goto :goto_8

    .line 209
    :cond_11
    :goto_7
    if-eqz p2, :cond_12

    .line 210
    .line 211
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 212
    .line 213
    .line 214
    :cond_12
    sget-object p2, LW7/d$c;->SLEEPTIMER_END_OF_SONG:LW7/d$c;

    .line 215
    .line 216
    :goto_8
    invoke-direct {p1, p2}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :cond_13
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 228
    .line 229
    sget-object p2, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 230
    .line 231
    invoke-direct {p1, p2, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method
