.class public final Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;",
        "Lcom/apple/android/music/common/fragment/a;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic d:I


# instance fields
.field public a:Lq8/V4;

.field public b:Landroid/widget/LinearLayout;

.field public c:Lcom/apple/android/music/common/AppSettingsViewModel;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final f1(ZLcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lq8/V4;->v0(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 22
    .line 23
    sget-object v1, Lja/T0;->d:LO2/e$a;

    .line 24
    .line 25
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/4 v0, 0x1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 39
    .line 40
    .line 41
    invoke-static {}, LXa/c;->e()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-static {}, Lja/T0;->h()Z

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
    const/4 p1, 0x0

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    :goto_0
    move p1, v0

    .line 57
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    xor-int/2addr p1, v0

    .line 62
    invoke-virtual {v1, p1}, Lq8/V4;->w0(Z)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 66
    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Lq8/V4;->u0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 70
    .line 71
    .line 72
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 73
    .line 74
    if-eqz p1, :cond_5

    .line 75
    .line 76
    invoke-virtual {p1, p3}, Lq8/V4;->o0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 77
    .line 78
    .line 79
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 80
    .line 81
    if-eqz p0, :cond_6

    .line 82
    .line 83
    invoke-virtual {p0, p4}, Lq8/V4;->p0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 84
    .line 85
    .line 86
    :cond_6
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget p2, Lq8/V4;->x0:I

    .line 10
    .line 11
    sget-object p2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 12
    .line 13
    const p3, 0x7f0d024d

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-static {p1, p3, v0, v1, p2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lq8/V4;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    iget-object p2, p1, Lq8/V4;->Z:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object p2, v0

    .line 32
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->b:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_1
    return-object v0
.end method

.method public final onStart()V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 3
    .line 4
    .line 5
    invoke-static {}, LA/b;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_12

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "notification"

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v1, v2

    .line 26
    :goto_0
    check-cast v1, Landroid/app/NotificationManager;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    if-eqz v1, :cond_a

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_8

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    move v5, v0

    .line 46
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_9

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Landroid/app/NotificationChannel;

    .line 57
    .line 58
    if-eqz v6, :cond_1

    .line 59
    .line 60
    invoke-virtual {v6}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v6}, Landroid/app/NotificationChannel;->getName()Ljava/lang/CharSequence;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-nez v8, :cond_6

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    invoke-virtual {v8, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move-object v8, v2

    .line 86
    :goto_2
    instance-of v9, v8, Landroid/app/NotificationManager;

    .line 87
    .line 88
    if-eqz v9, :cond_3

    .line 89
    .line 90
    check-cast v8, Landroid/app/NotificationManager;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    move-object v8, v2

    .line 94
    :goto_3
    if-eqz v8, :cond_4

    .line 95
    .line 96
    invoke-virtual {v8, v7}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    goto :goto_4

    .line 101
    :cond_4
    move-object v7, v2

    .line 102
    :goto_4
    if-eqz v7, :cond_5

    .line 103
    .line 104
    invoke-virtual {v7}, Landroid/app/NotificationChannel;->getImportance()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-nez v7, :cond_5

    .line 109
    .line 110
    move v7, v0

    .line 111
    goto :goto_5

    .line 112
    :cond_5
    move v7, v4

    .line 113
    :goto_5
    xor-int/2addr v7, v0

    .line 114
    goto :goto_6

    .line 115
    :cond_6
    move v7, v4

    .line 116
    :goto_6
    if-eqz v5, :cond_7

    .line 117
    .line 118
    if-eqz v7, :cond_7

    .line 119
    .line 120
    move v5, v0

    .line 121
    goto :goto_7

    .line 122
    :cond_7
    move v5, v4

    .line 123
    :goto_7
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_8
    move v5, v4

    .line 128
    :cond_9
    if-eqz v5, :cond_a

    .line 129
    .line 130
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->b:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    if-eqz v1, :cond_a

    .line 133
    .line 134
    const/16 v3, 0x8

    .line 135
    .line 136
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 137
    .line 138
    .line 139
    :cond_a
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 150
    .line 151
    if-eqz v3, :cond_b

    .line 152
    .line 153
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    sget-boolean v6, Lja/t0;->m:Z

    .line 158
    .line 159
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    sget-object v7, Lja/t0;->l:LO2/e$a;

    .line 164
    .line 165
    invoke-virtual {v5, v7, v6}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    check-cast v5, Ljava/lang/Boolean;

    .line 170
    .line 171
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    invoke-virtual {v3, v5}, Lq8/V4;->t0(Z)V

    .line 176
    .line 177
    .line 178
    :cond_b
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 179
    .line 180
    if-eqz v3, :cond_c

    .line 181
    .line 182
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    sget-boolean v6, Lja/t0;->k:Z

    .line 187
    .line 188
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    sget-object v7, Lja/t0;->j:LO2/e$a;

    .line 193
    .line 194
    invoke-virtual {v5, v7, v6}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    check-cast v5, Ljava/lang/Boolean;

    .line 199
    .line 200
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    invoke-virtual {v3, v5}, Lq8/V4;->r0(Z)V

    .line 205
    .line 206
    .line 207
    :cond_c
    invoke-static {}, Lj8/w;->c()Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    if-eqz v3, :cond_d

    .line 212
    .line 213
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 214
    .line 215
    if-eqz v3, :cond_d

    .line 216
    .line 217
    sget-object v5, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 218
    .line 219
    invoke-virtual {v5}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    const-string v6, "getValue(...)"

    .line 224
    .line 225
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v5}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 233
    .line 234
    invoke-virtual {v1, v5, v6}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    check-cast v1, Ljava/lang/Boolean;

    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    invoke-virtual {v3, v1}, Lq8/V4;->s0(Z)V

    .line 245
    .line 246
    .line 247
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 248
    .line 249
    if-eqz v1, :cond_e

    .line 250
    .line 251
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    new-instance v5, Lcom/apple/android/music/settings/fragment/l;

    .line 256
    .line 257
    invoke-direct {v5, p0, v3}, Lcom/apple/android/music/settings/fragment/l;-><init>(Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;Landroid/content/Context;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v1, v5}, Lq8/V4;->q0(Lcom/apple/android/music/common/R0;)V

    .line 261
    .line 262
    .line 263
    :cond_e
    invoke-virtual {p0, v4, v2, v2, v2}, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->f1(ZLcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 264
    .line 265
    .line 266
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationSettingsFromServer()Lzh/m;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    new-instance v2, Lcom/apple/android/music/settings/fragment/m;

    .line 271
    .line 272
    invoke-direct {v2, p0}, Lcom/apple/android/music/settings/fragment/m;-><init>(Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;)V

    .line 273
    .line 274
    .line 275
    new-instance v3, LJ4/L;

    .line 276
    .line 277
    invoke-direct {v3, p0}, LJ4/L;-><init>(Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, v1, v2, v3}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 281
    .line 282
    .line 283
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->a:Lq8/V4;

    .line 284
    .line 285
    if-eqz v1, :cond_f

    .line 286
    .line 287
    iget-object v1, v1, Lq8/V4;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 288
    .line 289
    if-eqz v1, :cond_f

    .line 290
    .line 291
    new-instance v2, Lcom/apple/android/music/mli/b;

    .line 292
    .line 293
    const/4 v3, 0x2

    .line 294
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/mli/b;-><init>(Ljava/lang/Object;I)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 298
    .line 299
    .line 300
    :cond_f
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    const-string v4, "store"

    .line 313
    .line 314
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    const-string v4, "factory"

    .line 318
    .line 319
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    const-string v4, "defaultCreationExtras"

    .line 323
    .line 324
    invoke-static {v3, v4, v1, v2, v3}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    const-class v2, Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 329
    .line 330
    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    if-eqz v3, :cond_11

    .line 339
    .line 340
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 341
    .line 342
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-virtual {v1, v3, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    check-cast v1, Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 351
    .line 352
    iput-object v1, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->c:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 353
    .line 354
    invoke-virtual {v1}, Lcom/apple/android/music/common/AppSettingsViewModel;->getInvoiceSettingsObservable()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    if-eqz v1, :cond_10

    .line 359
    .line 360
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    new-instance v3, Lcom/apple/android/music/commerce/fragments/E;

    .line 365
    .line 366
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/commerce/fragments/E;-><init>(Landroidx/fragment/app/o;I)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 370
    .line 371
    .line 372
    :cond_10
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->c:Lcom/apple/android/music/common/AppSettingsViewModel;

    .line 373
    .line 374
    if-eqz p0, :cond_12

    .line 375
    .line 376
    invoke-virtual {p0}, Lcom/apple/android/music/common/AppSettingsViewModel;->getInvoiceSettings()V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 381
    .line 382
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 383
    .line 384
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p0

    .line 388
    :cond_12
    return-void
.end method
