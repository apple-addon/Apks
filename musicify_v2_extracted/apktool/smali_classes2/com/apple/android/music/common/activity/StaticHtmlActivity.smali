.class public Lcom/apple/android/music/common/activity/StaticHtmlActivity;
.super Lcom/apple/android/music/commerce/activities/StoreBaseActivity;
.source "MusicApp"


# instance fields
.field public final o0:Ljava/lang/String;

.field public p0:Lk/a;

.field public q0:Landroid/webkit/WebView;

.field public r0:Ljava/lang/String;

.field public s0:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f140560

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->o0:Ljava/lang/String;

    .line 22
    .line 23
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->s0:Ljava/lang/Boolean;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f15001b

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lk/d;->setTheme(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const v0, 0x7f150012

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lk/d;->setTheme(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    const p1, 0x7f0d0721

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lk/d;->setContentView(I)V

    .line 27
    .line 28
    .line 29
    const p1, 0x7f0a09c5

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/webkit/WebView;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Landroid/webkit/WebSettings;->setUserAgentString(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 65
    .line 66
    new-instance v0, Lcom/apple/android/music/common/activity/StaticHtmlActivity$a;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity$a;-><init>(Lcom/apple/android/music/common/activity/StaticHtmlActivity;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    const v0, 0x7f140002

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    iput-object p1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->r0:Ljava/lang/String;

    .line 96
    .line 97
    :cond_1
    return-void
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->r0:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "detail_page_feedback"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lk/d;->getMenuInflater()Landroid/view/MenuInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0f0013

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreateOptionsMenu(Landroid/view/Menu;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x102002c

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const v0, 0x7f0a0870

    .line 19
    .line 20
    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    new-instance p1, Landroid/content/Intent;

    .line 24
    .line 25
    const-string v0, "android.intent.action.VIEW"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->o0:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final onStart()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->onStart()V

    .line 3
    .line 4
    .line 5
    const v1, 0x7f0a0af3

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 13
    .line 14
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lk/h;

    .line 19
    .line 20
    iget-object v3, v2, Lk/h;->k:Ljava/lang/Object;

    .line 21
    .line 22
    instance-of v4, v3, Landroid/app/Activity;

    .line 23
    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    invoke-virtual {v2}, Lk/h;->G()V

    .line 28
    .line 29
    .line 30
    iget-object v4, v2, Lk/h;->L:Lk/a;

    .line 31
    .line 32
    instance-of v5, v4, Lk/y;

    .line 33
    .line 34
    if-nez v5, :cond_f

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    iput-object v5, v2, Lk/h;->M:Lo/g;

    .line 38
    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4}, Lk/a;->h()V

    .line 42
    .line 43
    .line 44
    :cond_1
    iput-object v5, v2, Lk/h;->L:Lk/a;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    new-instance v4, Lk/v;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    check-cast v3, Landroid/app/Activity;

    .line 53
    .line 54
    invoke-virtual {v3}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object v3, v2, Lk/h;->Q:Ljava/lang/CharSequence;

    .line 60
    .line 61
    :goto_0
    iget-object v5, v2, Lk/h;->y:Lk/h$h;

    .line 62
    .line 63
    invoke-direct {v4, v1, v3, v5}, Lk/v;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V

    .line 64
    .line 65
    .line 66
    iput-object v4, v2, Lk/h;->L:Lk/a;

    .line 67
    .line 68
    iget-object v3, v2, Lk/h;->y:Lk/h$h;

    .line 69
    .line 70
    iget-object v4, v4, Lk/v;->c:Lk/v$e;

    .line 71
    .line 72
    iput-object v4, v3, Lk/h$h;->b:Lk/v$e;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/Toolbar;->setBackInvokedCallbackEnabled(Z)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    iget-object v1, v2, Lk/h;->y:Lk/h$h;

    .line 79
    .line 80
    iput-object v5, v1, Lk/h$h;->b:Lk/v$e;

    .line 81
    .line 82
    :goto_1
    invoke-virtual {v2}, Lk/h;->h()V

    .line 83
    .line 84
    .line 85
    :goto_2
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->p0:Lk/a;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Lk/a;->o(Z)V

    .line 92
    .line 93
    .line 94
    iget-object v1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->p0:Lk/a;

    .line 95
    .line 96
    invoke-virtual {v1, v0}, Lk/a;->m(Z)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->p0:Lk/a;

    .line 100
    .line 101
    invoke-virtual {v1}, Lk/a;->p()V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->s0:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_e

    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->r0:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    const v2, 0x7f14054e

    .line 118
    .line 119
    .line 120
    const v3, 0x7f14076b

    .line 121
    .line 122
    .line 123
    const/4 v4, -0x1

    .line 124
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    sparse-switch v5, :sswitch_data_0

    .line 129
    .line 130
    .line 131
    :goto_3
    move v0, v4

    .line 132
    goto :goto_4

    .line 133
    :sswitch_0
    const-string v0, "detail_page_privacy_apple_id"

    .line 134
    .line 135
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_4

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_4
    const/4 v0, 0x7

    .line 143
    goto :goto_4

    .line 144
    :sswitch_1
    const-string v0, "cancel_sub_info"

    .line 145
    .line 146
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-nez v0, :cond_5

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    const/4 v0, 0x6

    .line 154
    goto :goto_4

    .line 155
    :sswitch_2
    const-string v0, "detail_page_feedback"

    .line 156
    .line 157
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_6

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_6
    const/4 v0, 0x5

    .line 165
    goto :goto_4

    .line 166
    :sswitch_3
    const-string v0, "familyLearnMoreURL"

    .line 167
    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_7

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_7
    const/4 v0, 0x4

    .line 176
    goto :goto_4

    .line 177
    :sswitch_4
    const-string v0, "detail_page_acknowledgments"

    .line 178
    .line 179
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_8

    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_8
    const/4 v0, 0x3

    .line 187
    goto :goto_4

    .line 188
    :sswitch_5
    const-string v0, "transferChildLearnMoreURL"

    .line 189
    .line 190
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_9

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_9
    const/4 v0, 0x2

    .line 198
    goto :goto_4

    .line 199
    :sswitch_6
    const-string v5, "detail_page_privacy"

    .line 200
    .line 201
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-nez v1, :cond_b

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :sswitch_7
    const-string v0, "detail_page_tos"

    .line 209
    .line 210
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_a

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_a
    const/4 v0, 0x0

    .line 218
    :cond_b
    :goto_4
    packed-switch v0, :pswitch_data_0

    .line 219
    .line 220
    .line 221
    goto/16 :goto_6

    .line 222
    .line 223
    :pswitch_0
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    const v0, 0x7f140822

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 238
    .line 239
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_1
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 251
    .line 252
    const v1, 0x7f14029c

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {v0, p0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :pswitch_2
    const v0, 0x7f14055f

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 274
    .line 275
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->o0:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v0, p0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :pswitch_3
    const v0, 0x7f14015f

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 292
    .line 293
    const-string v0, "file:///android_asset/acknowledgements.html"

    .line 294
    .line 295
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    return-void

    .line 299
    :pswitch_4
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const-string v1, "key_webview_url"

    .line 315
    .line 316
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 321
    .line 322
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :pswitch_5
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    const v0, 0x7f140823

    .line 334
    .line 335
    .line 336
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 341
    .line 342
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :pswitch_6
    const v0, 0x7f140b1c

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->t0(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    new-instance v0, Ljava/lang/StringBuilder;

    .line 357
    .line 358
    const-string v1, "tcs_applemusic_"

    .line 359
    .line 360
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    const-string v2, "_"

    .line 375
    .line 376
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-virtual {v2}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    const-string v2, ".html"

    .line 391
    .line 392
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    new-instance v3, Ljava/lang/StringBuilder;

    .line 400
    .line 401
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    new-instance v3, Ljava/lang/StringBuilder;

    .line 423
    .line 424
    const-string v4, "file:///android_asset/tcs_applemusic_"

    .line 425
    .line 426
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    sget-object v4, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 430
    .line 431
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    const-string v4, ""

    .line 446
    .line 447
    invoke-virtual {v3, v4}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    invoke-interface {v3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 459
    const-string v5, "file:///android_asset/"

    .line 460
    .line 461
    if-eqz v4, :cond_c

    .line 462
    .line 463
    :try_start_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 464
    .line 465
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 475
    :try_start_2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 476
    .line 477
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 478
    .line 479
    .line 480
    goto :goto_6

    .line 481
    :catch_0
    move-exception v0

    .line 482
    goto :goto_5

    .line 483
    :cond_c
    :try_start_3
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-eqz v0, :cond_d

    .line 488
    .line 489
    new-instance v0, Ljava/lang/StringBuilder;

    .line 490
    .line 491
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 501
    :try_start_4
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 502
    .line 503
    invoke-virtual {p0, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    goto :goto_6

    .line 507
    :cond_d
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 508
    .line 509
    invoke-virtual {p0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 510
    .line 511
    .line 512
    goto :goto_6

    .line 513
    :goto_5
    :try_start_5
    iget-object p0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->q0:Landroid/webkit/WebView;

    .line 514
    .line 515
    invoke-virtual {p0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 516
    .line 517
    .line 518
    :catch_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 519
    .line 520
    .line 521
    :catch_2
    :cond_e
    :goto_6
    return-void

    .line 522
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 523
    .line 524
    const-string v0, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    .line 525
    .line 526
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    throw p0

    .line 530
    nop

    .line 531
    :sswitch_data_0
    .sparse-switch
        -0x72ada82a -> :sswitch_7
        -0x64b9b4fa -> :sswitch_6
        -0x5a2e3e79 -> :sswitch_5
        -0x567db0f6 -> :sswitch_4
        -0x44c3ff86 -> :sswitch_3
        0x735b3c7 -> :sswitch_2
        0x2185f372 -> :sswitch_1
        0x3d07e539 -> :sswitch_0
    .end sparse-switch

    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final t0(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->p0:Lk/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lk/a;->o(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/activity/StaticHtmlActivity;->p0:Lk/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lk/a;->v()V

    .line 10
    .line 11
    .line 12
    const v0, 0x7f0a0af3

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/appcompat/widget/Toolbar;

    .line 20
    .line 21
    const v0, 0x7f0a0749

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
