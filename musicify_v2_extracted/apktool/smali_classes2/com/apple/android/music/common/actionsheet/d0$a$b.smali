.class public final Lcom/apple/android/music/common/actionsheet/d0$a$b;
.super Lcom/apple/android/music/common/actionsheet/d0$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/d0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# virtual methods
.method public final p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "EndOfSong"

    .line 2
    .line 3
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
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v1, v0

    .line 14
    :goto_0
    const v2, 0x7f140a2c

    .line 15
    .line 16
    .line 17
    const-string v3, "getString(...)"

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v5, 0x1

    .line 27
    if-ne v4, v5, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    :goto_1
    const v4, 0x7f140a29

    .line 42
    .line 43
    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    const/16 v6, 0x1b

    .line 52
    .line 53
    if-ne v5, v6, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    :goto_2
    if-nez v1, :cond_5

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    const/16 v6, 0x21

    .line 75
    .line 76
    if-ne v5, v6, :cond_6

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    const p1, 0x7f140a2b

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_6
    :goto_3
    if-nez v1, :cond_7

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    const/16 v5, 0x9

    .line 102
    .line 103
    if-ne v1, v5, :cond_10

    .line 104
    .line 105
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 106
    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    move-object v1, p1

    .line 110
    check-cast v1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_8
    move-object v1, v0

    .line 114
    :goto_4
    if-eqz v1, :cond_9

    .line 115
    .line 116
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    :cond_9
    if-eqz v0, :cond_e

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-eqz v1, :cond_a

    .line 127
    .line 128
    const-string v1, "EPISODE"

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_a

    .line 139
    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    return-object p0

    .line 152
    :cond_a
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-nez v0, :cond_b

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    const/4 v1, -0x1

    .line 164
    if-eq v0, v1, :cond_c

    .line 165
    .line 166
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-object p0

    .line 178
    :cond_c
    if-eqz p1, :cond_d

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 181
    .line 182
    .line 183
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    return-object p0

    .line 195
    :cond_e
    if-eqz p1, :cond_f

    .line 196
    .line 197
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 198
    .line 199
    .line 200
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    return-object p0

    .line 212
    :cond_10
    :goto_6
    if-eqz p1, :cond_11

    .line 213
    .line 214
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 215
    .line 216
    .line 217
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/d0$a;->a()Landroid/content/Context;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    return-object p0
.end method

.method public final s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 6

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
    const/4 p2, 0x0

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move-object v0, p2

    .line 27
    :goto_0
    const/16 v1, 0x1b

    .line 28
    .line 29
    const/16 v2, 0x21

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eq v4, v3, :cond_a

    .line 40
    .line 41
    :goto_1
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eq v4, v2, :cond_a

    .line 49
    .line 50
    :goto_2
    if-nez v0, :cond_5

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-ne v4, v1, :cond_6

    .line 58
    .line 59
    goto :goto_5

    .line 60
    :cond_6
    :goto_3
    if-nez v0, :cond_7

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/16 v4, 0x9

    .line 68
    .line 69
    if-ne v0, v4, :cond_8

    .line 70
    .line 71
    const-string v0, "EPISODE"

    .line 72
    .line 73
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_9

    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_8
    :goto_4
    if-eqz p1, :cond_9

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 83
    .line 84
    .line 85
    :cond_9
    sget-object p2, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 86
    .line 87
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 88
    .line 89
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/SleepTimer;->setTimerEndofEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 98
    .line 99
    .line 100
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p2, v0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 116
    .line 117
    sget-object v1, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/d0$a$b;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_a
    :goto_5
    if-eqz p1, :cond_b

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    :cond_b
    if-eqz p1, :cond_c

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_6

    .line 142
    :cond_c
    move-object v0, p2

    .line 143
    :goto_6
    sget-object v4, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 144
    .line 145
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 146
    .line 147
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-virtual {v5, p1}, Lcom/apple/android/music/playback/SleepTimer;->setTimerEndofEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v4, p0}, Lcom/apple/android/music/playback/SleepTimer;->setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 167
    .line 168
    .line 169
    if-nez v0, :cond_d

    .line 170
    .line 171
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 176
    .line 177
    sget-object p2, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 178
    .line 179
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    goto :goto_b

    .line 186
    :cond_d
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-eqz p1, :cond_e

    .line 191
    .line 192
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    :cond_e
    if-nez p2, :cond_f

    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_f
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-ne v4, v2, :cond_10

    .line 208
    .line 209
    sget-object p1, LW7/d$c;->SLEEPTIMER_END_OF_SHOW:LW7/d$c;

    .line 210
    .line 211
    goto :goto_a

    .line 212
    :cond_10
    :goto_7
    if-nez p2, :cond_11

    .line 213
    .line 214
    goto :goto_8

    .line 215
    :cond_11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-ne v2, v3, :cond_12

    .line 220
    .line 221
    sget-object p1, LW7/d$c;->SLEEPTIMER_END_OF_SONG:LW7/d$c;

    .line 222
    .line 223
    goto :goto_a

    .line 224
    :cond_12
    :goto_8
    if-nez p2, :cond_13

    .line 225
    .line 226
    goto :goto_9

    .line 227
    :cond_13
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 228
    .line 229
    .line 230
    move-result p2

    .line 231
    if-ne p2, v1, :cond_14

    .line 232
    .line 233
    sget-object p1, LW7/d$c;->SLEEPTIMER_END_OF_EPISODE:LW7/d$c;

    .line 234
    .line 235
    goto :goto_a

    .line 236
    :cond_14
    :goto_9
    if-eqz p1, :cond_15

    .line 237
    .line 238
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 239
    .line 240
    .line 241
    :cond_15
    sget-object p1, LW7/d$c;->SLEEPTIMER_END_OF_SONG:LW7/d$c;

    .line 242
    .line 243
    :goto_a
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :goto_b
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 251
    .line 252
    sget-object p2, LW7/d$c;->SLEEPTIMER_CONTAINER_SET:LW7/d$c;

    .line 253
    .line 254
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    return-void
.end method
