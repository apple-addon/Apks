.class public Lcom/auris/audioplayer/cast/CastOptionsProvider;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAdditionalSessionProviders(Landroid/content/Context;)Ljava/util/List;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getCastOptions(Landroid/content/Context;)Lcom/google/android/gms/cast/framework/CastOptions;
    .locals 50

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/google/android/gms/cast/LaunchOptions;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/google/android/gms/cast/LaunchOptions;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v13, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v4, Lcom/google/android/gms/cast/LaunchOptions;

    .line 17
    .line 18
    invoke-direct {v4}, Lcom/google/android/gms/cast/LaunchOptions;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, v4, Lcom/google/android/gms/cast/LaunchOptions;->X:Z

    .line 23
    .line 24
    sget-object v15, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->s:Lׅ/eo2;

    .line 25
    .line 26
    sget-object v16, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->t:[I

    .line 27
    .line 28
    const-string v0, "smallIconDrawableResId"

    .line 29
    .line 30
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v20

    .line 34
    const-string v0, "stopLiveStreamDrawableResId"

    .line 35
    .line 36
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v21

    .line 40
    const-string v0, "pauseDrawableResId"

    .line 41
    .line 42
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v22

    .line 46
    const-string v0, "playDrawableResId"

    .line 47
    .line 48
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v23

    .line 52
    const-string v0, "skipNextDrawableResId"

    .line 53
    .line 54
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v24

    .line 58
    const-string v0, "skipPrevDrawableResId"

    .line 59
    .line 60
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v25

    .line 64
    const-string v0, "forwardDrawableResId"

    .line 65
    .line 66
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    move-result v26

    .line 70
    const-string v0, "forward10DrawableResId"

    .line 71
    .line 72
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v27

    .line 76
    const-string v0, "forward30DrawableResId"

    .line 77
    .line 78
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v28

    .line 82
    const-string v0, "rewindDrawableResId"

    .line 83
    .line 84
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v29

    .line 88
    const-string v0, "rewind10DrawableResId"

    .line 89
    .line 90
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v30

    .line 94
    const-string v0, "rewind30DrawableResId"

    .line 95
    .line 96
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v31

    .line 100
    const-string v0, "disconnectDrawableResId"

    .line 101
    .line 102
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    move-result v32

    .line 106
    new-instance v14, Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 107
    .line 108
    const-string v0, "notificationImageSizeDimenResId"

    .line 109
    .line 110
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v33

    .line 114
    const-string v0, "castingToDeviceStringResId"

    .line 115
    .line 116
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v34

    .line 120
    const-string v0, "stopLiveStreamStringResId"

    .line 121
    .line 122
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result v35

    .line 126
    const-string v0, "pauseStringResId"

    .line 127
    .line 128
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v36

    .line 132
    const-string v0, "playStringResId"

    .line 133
    .line 134
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v37

    .line 138
    const-string v0, "skipNextStringResId"

    .line 139
    .line 140
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 141
    .line 142
    .line 143
    move-result v38

    .line 144
    const-string v0, "skipPrevStringResId"

    .line 145
    .line 146
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    move-result v39

    .line 150
    const-string v0, "forwardStringResId"

    .line 151
    .line 152
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 153
    .line 154
    .line 155
    move-result v40

    .line 156
    const-string v0, "forward10StringResId"

    .line 157
    .line 158
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 159
    .line 160
    .line 161
    move-result v41

    .line 162
    const-string v0, "forward30StringResId"

    .line 163
    .line 164
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v42

    .line 168
    const-string v0, "rewindStringResId"

    .line 169
    .line 170
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 171
    .line 172
    .line 173
    move-result v43

    .line 174
    const-string v0, "rewind10StringResId"

    .line 175
    .line 176
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 177
    .line 178
    .line 179
    move-result v44

    .line 180
    const-string v0, "rewind30StringResId"

    .line 181
    .line 182
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v45

    .line 186
    const-string v0, "disconnectStringResId"

    .line 187
    .line 188
    invoke-static {v0}, Lׅ/lp1;->l(Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    move-result v46

    .line 192
    const/16 v48, 0x0

    .line 193
    .line 194
    const/16 v49, 0x0

    .line 195
    .line 196
    const-wide/16 v17, 0x2710

    .line 197
    .line 198
    const/16 v19, 0x0

    .line 199
    .line 200
    const/16 v47, 0x0

    .line 201
    .line 202
    invoke-direct/range {v14 .. v49}, Lcom/google/android/gms/cast/framework/media/NotificationOptions;-><init>(Ljava/util/List;[IJLjava/lang/String;IIIIIIIIIIIIIIIIIIIIIIIIIIILandroid/os/IBinder;ZZ)V

    .line 203
    .line 204
    .line 205
    new-instance v5, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 206
    .line 207
    const/4 v7, 0x0

    .line 208
    const/4 v10, 0x0

    .line 209
    const-string v6, "com.google.android.gms.cast.framework.media.MediaIntentReceiver"

    .line 210
    .line 211
    const/4 v8, 0x0

    .line 212
    const/4 v9, 0x0

    .line 213
    const/4 v11, 0x0

    .line 214
    invoke-direct/range {v5 .. v11}, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;Lcom/google/android/gms/cast/framework/media/NotificationOptions;ZZ)V

    .line 215
    .line 216
    .line 217
    sget-object v0, Lcom/google/android/gms/cast/framework/CastOptions;->b:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 218
    .line 219
    const-string v1, "use Optional.orNull() instead of Optional.or(null)"

    .line 220
    .line 221
    invoke-static {v0, v1}, Lׅ/u12;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    sget-object v0, Lcom/google/android/gms/cast/framework/CastOptions;->с:Lcom/google/android/gms/cast/framework/zzj;

    .line 225
    .line 226
    invoke-static {v0, v1}, Lׅ/u12;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    sget-object v3, Lcom/google/android/gms/cast/framework/CastOptions;->a:Lcom/google/android/gms/cast/framework/zzl;

    .line 230
    .line 231
    invoke-static {v3, v1}, Lׅ/u12;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    move-object/from16 v16, v0

    .line 235
    .line 236
    new-instance v0, Lcom/google/android/gms/cast/framework/CastOptions;

    .line 237
    .line 238
    const/16 v18, 0x0

    .line 239
    .line 240
    const/16 v19, 0x0

    .line 241
    .line 242
    const-string v1, "312458B6"

    .line 243
    .line 244
    move-object/from16 v17, v3

    .line 245
    .line 246
    const/4 v3, 0x0

    .line 247
    move-object v6, v5

    .line 248
    const/4 v5, 0x1

    .line 249
    const-wide v8, 0x3fa99999a0000000L    # 0.05000000074505806

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    const/4 v12, 0x0

    .line 255
    const/4 v15, 0x0

    .line 256
    move v7, v5

    .line 257
    move v14, v5

    .line 258
    invoke-direct/range {v0 .. v19}, Lcom/google/android/gms/cast/framework/CastOptions;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ZLcom/google/android/gms/cast/LaunchOptions;ZLcom/google/android/gms/cast/framework/media/CastMediaOptions;ZDZZZLjava/util/ArrayList;ZZLcom/google/android/gms/cast/framework/zzj;Lcom/google/android/gms/cast/framework/zzl;ZZ)V

    .line 259
    .line 260
    .line 261
    return-object v0
.end method
