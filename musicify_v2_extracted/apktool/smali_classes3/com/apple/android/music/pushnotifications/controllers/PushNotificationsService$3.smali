.class synthetic Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

.field static final synthetic $SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType:[I

.field static final synthetic $SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType:[I

.field static final synthetic $SwitchMap$com$apple$android$music$model$notifications$PushType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->values()[Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    :try_start_0
    sget-object v2, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->TAP:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    aput v1, v0, v2
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    :catch_0
    const/4 v0, 0x2

    .line 20
    :try_start_1
    sget-object v2, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

    .line 21
    .line 22
    sget-object v3, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->BUTTON:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    aput v0, v2, v3
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 29
    .line 30
    :catch_1
    const/4 v2, 0x3

    .line 31
    :try_start_2
    sget-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Button$NotificationClicksTypes:[I

    .line 32
    .line 33
    sget-object v4, Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;->OTHER:Lcom/apple/android/music/model/notifications/Button$NotificationClicksTypes;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    aput v2, v3, v4
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    :catch_2
    invoke-static {}, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->values()[Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    array-length v3, v3

    .line 46
    new-array v3, v3, [I

    .line 47
    .line 48
    sput-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType:[I

    .line 49
    .line 50
    :try_start_3
    sget-object v4, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->SOCIAL:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 51
    .line 52
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    aput v1, v3, v4
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 57
    .line 58
    :catch_3
    :try_start_4
    sget-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType:[I

    .line 59
    .line 60
    sget-object v4, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->CONTENT:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    aput v0, v3, v4
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 67
    .line 68
    :catch_4
    :try_start_5
    sget-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$NotificationType:[I

    .line 69
    .line 70
    sget-object v4, Lcom/apple/android/music/model/notifications/Payload$NotificationType;->OTHER:Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    aput v2, v3, v4
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 77
    .line 78
    :catch_5
    invoke-static {}, Lcom/apple/android/music/model/notifications/PushType;->values()[Lcom/apple/android/music/model/notifications/PushType;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    array-length v3, v3

    .line 83
    new-array v3, v3, [I

    .line 84
    .line 85
    sput-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 86
    .line 87
    :try_start_6
    sget-object v4, Lcom/apple/android/music/model/notifications/PushType;->LoudNotification:Lcom/apple/android/music/model/notifications/PushType;

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    aput v1, v3, v4
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 94
    .line 95
    :catch_6
    :try_start_7
    sget-object v3, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 96
    .line 97
    sget-object v4, Lcom/apple/android/music/model/notifications/PushType;->FuseSlotEvictionAlertCustomMessage:Lcom/apple/android/music/model/notifications/PushType;

    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    aput v0, v3, v4
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 104
    .line 105
    :catch_7
    :try_start_8
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 106
    .line 107
    sget-object v3, Lcom/apple/android/music/model/notifications/PushType;->FuseSlotEvictionAlert:Lcom/apple/android/music/model/notifications/PushType;

    .line 108
    .line 109
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    aput v2, v0, v3
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 114
    .line 115
    :catch_8
    :try_start_9
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 116
    .line 117
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->SagaUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/4 v3, 0x4

    .line 124
    aput v3, v0, v2
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 125
    .line 126
    :catch_9
    :try_start_a
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 127
    .line 128
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->SubscribedPlaylistUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 129
    .line 130
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    const/4 v3, 0x5

    .line 135
    aput v3, v0, v2
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 136
    .line 137
    :catch_a
    :try_start_b
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 138
    .line 139
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->FuseStatusUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 140
    .line 141
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    const/4 v3, 0x6

    .line 146
    aput v3, v0, v2
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 147
    .line 148
    :catch_b
    :try_start_c
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 149
    .line 150
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->BookkeeperUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    const/4 v3, 0x7

    .line 157
    aput v3, v0, v2
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 158
    .line 159
    :catch_c
    :try_start_d
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 160
    .line 161
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->ForYouUpdated:Lcom/apple/android/music/model/notifications/PushType;

    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    const/16 v3, 0x8

    .line 168
    .line 169
    aput v3, v0, v2
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 170
    .line 171
    :catch_d
    :try_start_e
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 172
    .line 173
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->RadioRecentlyPlayedUpdated:Lcom/apple/android/music/model/notifications/PushType;

    .line 174
    .line 175
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    const/16 v3, 0x9

    .line 180
    .line 181
    aput v3, v0, v2
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 182
    .line 183
    :catch_e
    :try_start_f
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 184
    .line 185
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->FamilyPermissionRequested:Lcom/apple/android/music/model/notifications/PushType;

    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    const/16 v3, 0xa

    .line 192
    .line 193
    aput v3, v0, v2
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 194
    .line 195
    :catch_f
    :try_start_10
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 196
    .line 197
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->FamilyPermissionUpdated:Lcom/apple/android/music/model/notifications/PushType;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    const/16 v3, 0xb

    .line 204
    .line 205
    aput v3, v0, v2
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 206
    .line 207
    :catch_10
    :try_start_11
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 208
    .line 209
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->FamilyLeaveEvent:Lcom/apple/android/music/model/notifications/PushType;

    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    const/16 v3, 0xc

    .line 216
    .line 217
    aput v3, v0, v2
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 218
    .line 219
    :catch_11
    :try_start_12
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 220
    .line 221
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->StoreCreditUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 222
    .line 223
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    const/16 v3, 0xd

    .line 228
    .line 229
    aput v3, v0, v2
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 230
    .line 231
    :catch_12
    :try_start_13
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 232
    .line 233
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->GoToStoreUrl:Lcom/apple/android/music/model/notifications/PushType;

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    const/16 v3, 0xe

    .line 240
    .line 241
    aput v3, v0, v2
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 242
    .line 243
    :catch_13
    :try_start_14
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 244
    .line 245
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->GoToNonStoreUrl:Lcom/apple/android/music/model/notifications/PushType;

    .line 246
    .line 247
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    const/16 v3, 0xf

    .line 252
    .line 253
    aput v3, v0, v2
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 254
    .line 255
    :catch_14
    :try_start_15
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 256
    .line 257
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->ContentAvailable:Lcom/apple/android/music/model/notifications/PushType;

    .line 258
    .line 259
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    const/16 v3, 0x10

    .line 264
    .line 265
    aput v3, v0, v2
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 266
    .line 267
    :catch_15
    :try_start_16
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 268
    .line 269
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->DelayedGotoCompleteEvent:Lcom/apple/android/music/model/notifications/PushType;

    .line 270
    .line 271
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    const/16 v3, 0x11

    .line 276
    .line 277
    aput v3, v0, v2
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 278
    .line 279
    :catch_16
    :try_start_17
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 280
    .line 281
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->RefreshFusePreferences:Lcom/apple/android/music/model/notifications/PushType;

    .line 282
    .line 283
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    const/16 v3, 0x12

    .line 288
    .line 289
    aput v3, v0, v2
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 290
    .line 291
    :catch_17
    :try_start_18
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 292
    .line 293
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->OttStatusUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 294
    .line 295
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    const/16 v3, 0x13

    .line 300
    .line 301
    aput v3, v0, v2
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 302
    .line 303
    :catch_18
    :try_start_19
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 304
    .line 305
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->NewInAppSubscriptionPurchase:Lcom/apple/android/music/model/notifications/PushType;

    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    const/16 v3, 0x14

    .line 312
    .line 313
    aput v3, v0, v2
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 314
    .line 315
    :catch_19
    :try_start_1a
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 316
    .line 317
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->IgnoreSubPriceIncrease:Lcom/apple/android/music/model/notifications/PushType;

    .line 318
    .line 319
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    const/16 v3, 0x15

    .line 324
    .line 325
    aput v3, v0, v2
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 326
    .line 327
    :catch_1a
    :try_start_1b
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 328
    .line 329
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->SubscriptionPriceIncrease:Lcom/apple/android/music/model/notifications/PushType;

    .line 330
    .line 331
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    const/16 v3, 0x16

    .line 336
    .line 337
    aput v3, v0, v2
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 338
    .line 339
    :catch_1b
    :try_start_1c
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 340
    .line 341
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->WatchListUpdated:Lcom/apple/android/music/model/notifications/PushType;

    .line 342
    .line 343
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    const/16 v3, 0x17

    .line 348
    .line 349
    aput v3, v0, v2
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 350
    .line 351
    :catch_1c
    :try_start_1d
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 352
    .line 353
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->RichNotificationWithResponse:Lcom/apple/android/music/model/notifications/PushType;

    .line 354
    .line 355
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    const/16 v3, 0x18

    .line 360
    .line 361
    aput v3, v0, v2
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_1d} :catch_1d

    .line 362
    .line 363
    :catch_1d
    :try_start_1e
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 364
    .line 365
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->InAppLockerUpdated:Lcom/apple/android/music/model/notifications/PushType;

    .line 366
    .line 367
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    const/16 v3, 0x19

    .line 372
    .line 373
    aput v3, v0, v2
    :try_end_1e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1e .. :try_end_1e} :catch_1e

    .line 374
    .line 375
    :catch_1e
    :try_start_1f
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 376
    .line 377
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->PanamaPIC:Lcom/apple/android/music/model/notifications/PushType;

    .line 378
    .line 379
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    const/16 v3, 0x1a

    .line 384
    .line 385
    aput v3, v0, v2
    :try_end_1f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1f .. :try_end_1f} :catch_1f

    .line 386
    .line 387
    :catch_1f
    :try_start_20
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 388
    .line 389
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->FuseCancelSub:Lcom/apple/android/music/model/notifications/PushType;

    .line 390
    .line 391
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    const/16 v3, 0x1b

    .line 396
    .line 397
    aput v3, v0, v2
    :try_end_20
    .catch Ljava/lang/NoSuchFieldError; {:try_start_20 .. :try_end_20} :catch_20

    .line 398
    .line 399
    :catch_20
    :try_start_21
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 400
    .line 401
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->InappMessage:Lcom/apple/android/music/model/notifications/PushType;

    .line 402
    .line 403
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    const/16 v3, 0x1c

    .line 408
    .line 409
    aput v3, v0, v2
    :try_end_21
    .catch Ljava/lang/NoSuchFieldError; {:try_start_21 .. :try_end_21} :catch_21

    .line 410
    .line 411
    :catch_21
    :try_start_22
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 412
    .line 413
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->UpdateExplicitVerificationPreference:Lcom/apple/android/music/model/notifications/PushType;

    .line 414
    .line 415
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    const/16 v3, 0x1d

    .line 420
    .line 421
    aput v3, v0, v2
    :try_end_22
    .catch Ljava/lang/NoSuchFieldError; {:try_start_22 .. :try_end_22} :catch_22

    .line 422
    .line 423
    :catch_22
    :try_start_23
    sget-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$PushType:[I

    .line 424
    .line 425
    sget-object v2, Lcom/apple/android/music/model/notifications/PushType;->MusicConcertsUpdate:Lcom/apple/android/music/model/notifications/PushType;

    .line 426
    .line 427
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    const/16 v3, 0x1e

    .line 432
    .line 433
    aput v3, v0, v2
    :try_end_23
    .catch Ljava/lang/NoSuchFieldError; {:try_start_23 .. :try_end_23} :catch_23

    .line 434
    .line 435
    :catch_23
    invoke-static {}, Lcom/apple/android/music/model/notifications/Payload$PayloadType;->values()[Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    array-length v0, v0

    .line 440
    new-array v0, v0, [I

    .line 441
    .line 442
    sput-object v0, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService$3;->$SwitchMap$com$apple$android$music$model$notifications$Payload$PayloadType:[I

    .line 443
    .line 444
    :try_start_24
    sget-object v2, Lcom/apple/android/music/model/notifications/Payload$PayloadType;->ProfileStatusChange:Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    .line 445
    .line 446
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 447
    .line 448
    .line 449
    move-result v2

    .line 450
    aput v1, v0, v2
    :try_end_24
    .catch Ljava/lang/NoSuchFieldError; {:try_start_24 .. :try_end_24} :catch_24

    .line 451
    .line 452
    :catch_24
    return-void
.end method
