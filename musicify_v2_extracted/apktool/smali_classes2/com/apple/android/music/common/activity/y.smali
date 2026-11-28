.class public Lcom/apple/android/music/common/activity/y;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"

# interfaces
.implements Lt6/b;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic X0:I


# instance fields
.field public S0:Landroid/net/Uri;

.field public T0:Z

.field public U0:Z

.field public V0:Z

.field public W0:Lt6/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    .line 1
    return-void
.end method

.method public final Y0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    or-int/lit16 v0, v0, 0x1402

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final e0()Z
    .locals 9

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->f()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 14
    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 18
    .line 19
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 20
    .line 21
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->BACK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v2, p0

    .line 33
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    invoke-virtual {v2, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0(Landroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    return v1
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->Entry:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getRefApp()Ljava/lang/String;
    .locals 3

    .line 1
    sget-boolean p0, Lja/c;->V:Z

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    move p0, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p0, Lja/c;->a:Lja/c;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v1, Lja/c;->e:LO2/e$a;

    .line 18
    .line 19
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {p0, v1, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/lang/Boolean;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    :goto_0
    const/4 v1, 0x0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    sput-boolean v0, Lja/c;->V:Z

    .line 36
    .line 37
    sget-object p0, Lja/c;->a:Lja/c;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object v0, Lja/c;->e:LO2/e$a;

    .line 47
    .line 48
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {p0, v0, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 54
    .line 55
    sget-object p0, LXj/b;->b:LXj/b;

    .line 56
    .line 57
    new-instance v0, Lja/i;

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    invoke-direct {v0, v2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Lja/c$b;

    .line 68
    .line 69
    iget-boolean v0, p0, Lja/c$b;->a:Z

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    iget-boolean p0, p0, Lja/c$b;->b:Z

    .line 74
    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    const-string p0, "music_shell_manual_update"

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_2
    iget-boolean p0, p0, Lja/c$b;->c:Z

    .line 81
    .line 82
    if-nez p0, :cond_3

    .line 83
    .line 84
    const-string p0, "music_shell_auto_update"

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_3
    :goto_1
    return-object v1
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final isPageReadyForMetric()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 14

    .line 1
    move/from16 v2, p2

    .line 2
    .line 3
    move-object/from16 v3, p3

    .line 4
    .line 5
    invoke-static {}, Lja/a1;->m()V

    .line 6
    .line 7
    .line 8
    const/16 v6, 0x3e9

    .line 9
    .line 10
    if-ne p1, v6, :cond_12

    .line 11
    .line 12
    const/4 v7, 0x1

    .line 13
    const v4, 0x7f0a0b02

    .line 14
    .line 15
    .line 16
    const-string v5, "intent_destination_id"

    .line 17
    .line 18
    const-class v8, Lcom/apple/android/music/common/MainContentActivity;

    .line 19
    .line 20
    const/4 v9, -0x1

    .line 21
    const/4 v10, 0x0

    .line 22
    const/4 v11, 0x0

    .line 23
    if-eq v2, v9, :cond_1

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 30
    .line 31
    invoke-direct {v1, p0, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    :goto_0
    move v6, v11

    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    if-eqz v3, :cond_b

    .line 41
    .line 42
    const-string v12, "key_needs_family_setup"

    .line 43
    .line 44
    invoke-virtual {v3, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v12

    .line 48
    if-eqz v12, :cond_2

    .line 49
    .line 50
    new-instance v1, Landroid/content/Intent;

    .line 51
    .line 52
    invoke-direct {v1, p0, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 53
    .line 54
    .line 55
    const-string v2, "intent_start_navigation_tab"

    .line 56
    .line 57
    const v4, 0x7f0a03cc

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    const-string v2, "username"

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v1, v2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string v2, "password"

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const-string v12, "key_needs_subscription_management"

    .line 83
    .line 84
    invoke-virtual {v3, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v12

    .line 88
    if-eqz v12, :cond_3

    .line 89
    .line 90
    new-instance v1, Landroid/content/Intent;

    .line 91
    .line 92
    const-class v2, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 93
    .line 94
    invoke-direct {v1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_2

    .line 98
    .line 99
    :cond_3
    const-string v12, "key_cancel_url"

    .line 100
    .line 101
    invoke-virtual {v3, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v13

    .line 105
    if-eqz v13, :cond_4

    .line 106
    .line 107
    new-instance v1, LG7/a;

    .line 108
    .line 109
    invoke-virtual {v3, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-direct {v1, v2, v7}, LG7/a;-><init>(Ljava/lang/String;Z)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->i0(LG7/a;)V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :cond_4
    const-string v12, "key_close_goto_url"

    .line 121
    .line 122
    invoke-virtual {v3, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_8

    .line 127
    .line 128
    invoke-virtual {v3, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    const-string v4, "key_close_goto_url_internal"

    .line 137
    .line 138
    invoke-virtual {v3, v4, v7}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_5

    .line 143
    .line 144
    invoke-static {p0, v2, v7}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    move-object v6, v10

    .line 149
    move-object v10, v1

    .line 150
    move-object v1, v6

    .line 151
    goto :goto_0

    .line 152
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->isTaskRoot()Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-nez v3, :cond_7

    .line 157
    .line 158
    new-instance v1, Landroid/content/Intent;

    .line 159
    .line 160
    const-string v3, "android.intent.action.VIEW"

    .line 161
    .line 162
    invoke-direct {v1, v3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v1, v2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    if-eqz v2, :cond_6

    .line 174
    .line 175
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 176
    .line 177
    .line 178
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_7
    new-instance v2, Landroid/content/Intent;

    .line 183
    .line 184
    invoke-direct {v2, p0, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 185
    .line 186
    .line 187
    const v3, 0x7f0a0b04

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2, v5, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v12, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 194
    .line 195
    .line 196
    move-object v1, v2

    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_8
    const-string v12, "page_context"

    .line 200
    .line 201
    invoke-virtual {v3, v12}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    if-eqz v13, :cond_a

    .line 206
    .line 207
    invoke-virtual {v3, v12}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const-string v2, "key_carrier_status"

    .line 212
    .line 213
    invoke-virtual {v3, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    if-eqz v1, :cond_b

    .line 218
    .line 219
    const-string v3, "carrier"

    .line 220
    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_b

    .line 226
    .line 227
    if-eqz v2, :cond_b

    .line 228
    .line 229
    sget-object v1, Lcom/apple/android/music/utils/y$c;->STATUS_CANCEL:Lcom/apple/android/music/utils/y$c;

    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_b

    .line 240
    .line 241
    sget-object v1, Lcom/apple/android/music/utils/J0;->a:Ljava/lang/String;

    .line 242
    .line 243
    new-instance v5, Ljava/util/HashMap;

    .line 244
    .line 245
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 246
    .line 247
    .line 248
    const-string v1, "splash"

    .line 249
    .line 250
    const-string v2, "splash"

    .line 251
    .line 252
    if-ne v2, v1, :cond_9

    .line 253
    .line 254
    const-string v1, "reason"

    .line 255
    .line 256
    const-string v3, "welcomeAppLaunch"

    .line 257
    .line 258
    invoke-virtual {v5, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    :cond_9
    const-string v4, "welcome"

    .line 262
    .line 263
    const-string v1, "subscribe"

    .line 264
    .line 265
    const/4 v3, 0x0

    .line 266
    move-object v0, p0

    .line 267
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    goto :goto_2

    .line 272
    :cond_a
    const-string v6, "key_terms_result"

    .line 273
    .line 274
    invoke-virtual {v3, v6}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    if-eqz v6, :cond_b

    .line 279
    .line 280
    const-string v4, "key_terms_result_details"

    .line 281
    .line 282
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    invoke-super/range {p0 .. p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 286
    .line 287
    .line 288
    move-object v1, v10

    .line 289
    goto/16 :goto_0

    .line 290
    .line 291
    :cond_b
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->isTaskRoot()Z

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    if-nez v1, :cond_c

    .line 296
    .line 297
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_c
    new-instance v1, Landroid/content/Intent;

    .line 302
    .line 303
    invoke-direct {v1, p0, v8}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 307
    .line 308
    .line 309
    goto/16 :goto_0

    .line 310
    .line 311
    :goto_2
    invoke-static {p0, v10}, LM9/s;->a(Landroid/content/Context;LM9/s$a;)Z

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    if-eqz v2, :cond_e

    .line 316
    .line 317
    if-lez v6, :cond_d

    .line 318
    .line 319
    iput-boolean v7, p0, Lcom/apple/android/music/common/activity/y;->V0:Z

    .line 320
    .line 321
    return-void

    .line 322
    :cond_d
    iput-boolean v7, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 323
    .line 324
    return-void

    .line 325
    :cond_e
    if-eqz v10, :cond_f

    .line 326
    .line 327
    iget-object v1, v10, LM9/s$a;->b:Landroid/content/Intent;

    .line 328
    .line 329
    :cond_f
    if-eqz v1, :cond_11

    .line 330
    .line 331
    const-string v2, "startEnterTransition"

    .line 332
    .line 333
    invoke-virtual {v1, v2, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 334
    .line 335
    .line 336
    const-string v2, "startExitTransition"

    .line 337
    .line 338
    invoke-virtual {v1, v2, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 339
    .line 340
    .line 341
    const-string v2, "finishEnterTransition"

    .line 342
    .line 343
    invoke-virtual {v1, v2, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 344
    .line 345
    .line 346
    const-string v2, "finishExitTransition"

    .line 347
    .line 348
    invoke-virtual {v1, v2, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v1}, Landroid/content/Intent;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0, v1, v6}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 355
    .line 356
    .line 357
    if-lez v6, :cond_10

    .line 358
    .line 359
    iput-boolean v7, p0, Lcom/apple/android/music/common/activity/y;->V0:Z

    .line 360
    .line 361
    return-void

    .line 362
    :cond_10
    iput-boolean v7, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 363
    .line 364
    :cond_11
    return-void

    .line 365
    :cond_12
    const/16 v4, 0x15

    .line 366
    .line 367
    if-ne p1, v4, :cond_13

    .line 368
    .line 369
    new-instance v1, LY9/i;

    .line 370
    .line 371
    const/4 v2, 0x5

    .line 372
    invoke-direct {v1, p0, v2}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {p0, p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :cond_13
    invoke-super/range {p0 .. p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 380
    .line 381
    .line 382
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const-string v0, "childActivityStarted"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->f()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->h()Z

    .line 39
    .line 40
    .line 41
    const p1, 0x7f0d021f

    .line 42
    .line 43
    .line 44
    invoke-static {p0, p1}, Landroidx/databinding/g;->e(Lk/d;I)Landroidx/databinding/ViewDataBinding;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 49
    .line 50
    const/4 v1, -0x1

    .line 51
    invoke-direct {v0, v1, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/y;->Y0()V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication;->h()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    new-instance v1, Lcom/apple/android/music/common/activity/z;

    .line 70
    .line 71
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/common/activity/z;-><init>(Lcom/apple/android/music/common/activity/y;Z)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 75
    .line 76
    const/16 v0, 0x184

    .line 77
    .line 78
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    const/16 p0, 0x5c

    .line 82
    .line 83
    invoke-virtual {p1, p0, v1}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 87
    .line 88
    const/16 v0, 0x17d

    .line 89
    .line 90
    invoke-virtual {p1, v0, p0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_1
    const p1, 0x7f0d0032

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p1}, Lk/d;->setContentView(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const/4 v0, 0x1

    .line 105
    if-eqz p1, :cond_2

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    if-eqz v1, :cond_2

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v1, "key_logout"

    .line 118
    .line 119
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_2

    .line 124
    .line 125
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/y;->T0:Z

    .line 126
    .line 127
    :cond_2
    sget-object p1, Lja/c;->a:Lja/c;

    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 137
    .line 138
    sget-object v2, Lja/c;->d:LO2/e$a;

    .line 139
    .line 140
    invoke-virtual {p1, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-nez p1, :cond_3

    .line 151
    .line 152
    new-instance p1, Lt6/a;

    .line 153
    .line 154
    invoke-direct {p1, p0}, Lt6/a;-><init>(Landroid/content/Context;)V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, Lcom/apple/android/music/common/activity/y;->W0:Lt6/a;

    .line 158
    .line 159
    invoke-virtual {p1, p0}, Lt6/a;->i1(Lt6/b;)V

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    :goto_0
    sget-object p0, LQb/a;->a:LQb/a;

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {}, LQb/a;->j()Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-nez p0, :cond_4

    .line 176
    .line 177
    new-instance p0, Lcom/apple/android/music/common/activity/y$a;

    .line 178
    .line 179
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-static {v0, p0}, LQb/a;->g(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    :cond_4
    return-void
.end method

.method public final onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/y;->Y0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/t;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final onRestart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onRestart()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "On Restart "

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/apple/android/music/common/activity/y;->V0:Z

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, " / "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-boolean v1, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "this = "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "y"

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {v1, v0, v2}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 42
    .line 43
    .line 44
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/y;->V0:Z

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    iput-boolean v2, p0, Lcom/apple/android/music/common/activity/y;->V0:Z

    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "childActivityStarted"

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/y;->U0:Z

    .line 4
    .line 5
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/y;->Y0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final u(I)V
    .locals 11

    .line 1
    const-string v0, "apple_link_success"

    .line 2
    .line 3
    const-string v1, "utm_source"

    .line 4
    .line 5
    const-string v2, "&"

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    if-eq p1, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    goto/16 :goto_7

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    goto/16 :goto_7

    .line 29
    .line 30
    :cond_2
    :try_start_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/y;->W0:Lt6/a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lt6/a;->h1()LMf/c;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    iget-object p1, p1, LMf/c;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Landroid/os/Bundle;

    .line 39
    .line 40
    :try_start_1
    const-string v4, "install_referrer"

    .line 41
    .line 42
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-string v5, "referrer_click_timestamp_seconds"

    .line 47
    .line 48
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 49
    .line 50
    .line 51
    const-string v5, "install_begin_timestamp_seconds"

    .line 52
    .line 53
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 54
    .line 55
    .line 56
    const-string v5, "google_play_instant"

    .line 57
    .line 58
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    iget-boolean p1, p0, Lcom/apple/android/music/common/activity/y;->T0:Z

    .line 62
    .line 63
    if-nez p1, :cond_b

    .line 64
    .line 65
    if-eqz v4, :cond_b

    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_b

    .line 72
    .line 73
    sget-object p1, Lja/c;->a:Lja/c;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 83
    .line 84
    sget-object v6, Lja/c;->m:LO2/e$a;

    .line 85
    .line 86
    invoke-virtual {p1, v6, v5}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    .line 88
    .line 89
    :try_start_2
    const-string p1, "UTF-8"

    .line 90
    .line 91
    invoke-static {v4, p1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4
    :try_end_2
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 95
    goto :goto_0

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    goto/16 :goto_6

    .line 98
    .line 99
    :catch_0
    :goto_0
    :try_start_3
    invoke-virtual {v4, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {v4, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v5
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    const/4 v6, 0x0

    .line 108
    const-string v7, ""

    .line 109
    .line 110
    if-eqz v5, :cond_7

    .line 111
    .line 112
    move v5, v6

    .line 113
    move-object v8, v7

    .line 114
    :goto_1
    :try_start_4
    array-length v9, p1

    .line 115
    if-ge v5, v9, :cond_6

    .line 116
    .line 117
    aget-object v9, p1, v5

    .line 118
    .line 119
    invoke-virtual {v9, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    if-eqz v10, :cond_3

    .line 124
    .line 125
    new-instance v10, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v8, "utm_source="

    .line 134
    .line 135
    invoke-virtual {v9, v8, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    goto :goto_2

    .line 147
    :cond_3
    const-string v10, "utm"

    .line 148
    .line 149
    invoke-virtual {v9, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    if-nez v10, :cond_5

    .line 154
    .line 155
    new-instance v10, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v8, "="

    .line 164
    .line 165
    invoke-virtual {v9, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    if-eqz v8, :cond_4

    .line 170
    .line 171
    new-instance v8, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    :cond_4
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    :cond_5
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-nez v1, :cond_8

    .line 201
    .line 202
    invoke-static {v8}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    iput-object v1, p0, Lcom/apple/android/music/common/activity/y;->S0:Landroid/net/Uri;

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    iput-object v1, p0, Lcom/apple/android/music/common/activity/y;->S0:Landroid/net/Uri;

    .line 214
    .line 215
    :cond_8
    :goto_3
    invoke-virtual {v4, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_a

    .line 220
    .line 221
    array-length v1, p1

    .line 222
    :goto_4
    if-ge v6, v1, :cond_a

    .line 223
    .line 224
    aget-object v2, p1, v6

    .line 225
    .line 226
    invoke-virtual {v2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    if-eqz v4, :cond_9

    .line 231
    .line 232
    const-string p1, "apple_link_success="

    .line 233
    .line 234
    invoke-virtual {v2, p1, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    const-string v0, "true"

    .line 239
    .line 240
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_a

    .line 245
    .line 246
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 247
    .line 248
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 256
    .line 257
    sget-object v1, Lja/a1;->j:LO2/e$a;

    .line 258
    .line 259
    invoke-virtual {p1, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    goto :goto_5

    .line 263
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_a
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/common/activity/y;->S0:Landroid/net/Uri;

    .line 267
    .line 268
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 269
    .line 270
    .line 271
    :catch_1
    :cond_b
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    goto :goto_7

    .line 275
    :goto_6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    throw p1

    .line 279
    :goto_7
    iget-object p0, p0, Lcom/apple/android/music/common/activity/y;->W0:Lt6/a;

    .line 280
    .line 281
    if-eqz p0, :cond_d

    .line 282
    .line 283
    const/4 p1, 0x3

    .line 284
    iput p1, p0, Lt6/a;->b:I

    .line 285
    .line 286
    iget-object p1, p0, Lt6/a;->e:Lt6/a$a;

    .line 287
    .line 288
    const/4 v0, 0x0

    .line 289
    if-eqz p1, :cond_c

    .line 290
    .line 291
    const-string p1, "InstallReferrerClient"

    .line 292
    .line 293
    invoke-static {p1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 294
    .line 295
    .line 296
    iget-object p1, p0, Lt6/a;->c:Landroid/content/Context;

    .line 297
    .line 298
    iget-object v1, p0, Lt6/a;->e:Lt6/a$a;

    .line 299
    .line 300
    invoke-virtual {p1, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 301
    .line 302
    .line 303
    iput-object v0, p0, Lt6/a;->e:Lt6/a$a;

    .line 304
    .line 305
    :cond_c
    iput-object v0, p0, Lt6/a;->d:LTd/a;

    .line 306
    .line 307
    :cond_d
    return-void
.end method
