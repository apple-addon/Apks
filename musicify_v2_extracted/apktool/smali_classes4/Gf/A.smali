.class public final synthetic LGf/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ4/o1;LJ4/o1$c;)V
    .locals 0

    .line 1
    const/4 p2, 0x1

    iput p2, p0, LGf/A;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGf/A;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LGf/A;->a:I

    iput-object p1, p0, LGf/A;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LGf/A;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LGf/A;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/google/android/material/search/e;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/android/material/search/e;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    int-to-float v2, v2

    .line 19
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/google/android/material/search/e;->h(Z)Landroid/animation/AnimatorSet;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/google/android/material/search/c;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/google/android/material/search/c;-><init>(Lcom/google/android/material/search/e;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    iget-object p0, p0, LGf/A;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LJ4/k3;

    .line 41
    .line 42
    iget-object v2, p0, LJ4/k3;->b:Ljava/lang/Object;

    .line 43
    .line 44
    monitor-enter v2

    .line 45
    :try_start_0
    iget-object p0, p0, LJ4/k3;->h:Lcom/apple/android/music/player/MediaPlaybackService$a;

    .line 46
    .line 47
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    sget v2, Lcom/apple/android/music/player/MediaPlaybackService;->U:I

    .line 51
    .line 52
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/player/MediaPlaybackService$a;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 55
    .line 56
    const/16 v3, 0x24

    .line 57
    .line 58
    if-lt v2, v3, :cond_0

    .line 59
    .line 60
    const-string v2, "android.permission.POST_NOTIFICATIONS"

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_0

    .line 67
    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_0
    new-instance v2, Lk2/q;

    .line 71
    .line 72
    invoke-direct {v2, p0}, Lk2/q;-><init>(Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    iget-object v2, v2, Lk2/q;->a:Landroid/app/NotificationManager;

    .line 76
    .line 77
    const-string v3, "playback"

    .line 78
    .line 79
    invoke-virtual {v2, v3}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    if-eqz v4, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    new-instance v4, Landroid/app/NotificationChannel;

    .line 87
    .line 88
    const v5, 0x7f1407df

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const/4 v6, 0x3

    .line 96
    invoke-direct {v4, v3, v5, v6}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v4}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 100
    .line 101
    .line 102
    :goto_0
    new-instance v4, Lk2/m;

    .line 103
    .line 104
    invoke-direct {v4, p0, v3}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v3, v4, Lk2/m;->w:Landroid/app/Notification;

    .line 108
    .line 109
    const v5, 0x7f0806e5

    .line 110
    .line 111
    .line 112
    iput v5, v3, Landroid/app/Notification;->icon:I

    .line 113
    .line 114
    const-string v3, "medialibraryservice notification"

    .line 115
    .line 116
    invoke-static {v3}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    iput-object v3, v4, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 121
    .line 122
    iput v0, v4, Lk2/m;->j:I

    .line 123
    .line 124
    const/16 v3, 0x10

    .line 125
    .line 126
    invoke-virtual {v4, v3, v1}, Lk2/m;->d(IZ)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Lk2/m;->a()Landroid/app/Notification;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iget-object v3, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 134
    .line 135
    const v4, 0xa123

    .line 136
    .line 137
    .line 138
    const/4 v5, 0x0

    .line 139
    if-eqz v3, :cond_3

    .line 140
    .line 141
    const-string v6, "android.support.useSideChannel"

    .line 142
    .line 143
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-eqz v3, :cond_3

    .line 148
    .line 149
    new-instance v3, Lk2/q$a;

    .line 150
    .line 151
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-direct {v3, v6, v1}, Lk2/q$a;-><init>(Ljava/lang/String;Landroid/app/Notification;)V

    .line 156
    .line 157
    .line 158
    sget-object v6, Lk2/q;->e:Ljava/lang/Object;

    .line 159
    .line 160
    monitor-enter v6

    .line 161
    :try_start_1
    sget-object v1, Lk2/q;->f:Lk2/q$c;

    .line 162
    .line 163
    if-nez v1, :cond_2

    .line 164
    .line 165
    new-instance v1, Lk2/q$c;

    .line 166
    .line 167
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-direct {v1, p0}, Lk2/q$c;-><init>(Landroid/content/Context;)V

    .line 172
    .line 173
    .line 174
    sput-object v1, Lk2/q;->f:Lk2/q$c;

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :catchall_0
    move-exception p0

    .line 178
    goto :goto_2

    .line 179
    :cond_2
    :goto_1
    sget-object p0, Lk2/q;->f:Lk2/q$c;

    .line 180
    .line 181
    iget-object p0, p0, Lk2/q$c;->b:Landroid/os/Handler;

    .line 182
    .line 183
    invoke-virtual {p0, v0, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 188
    .line 189
    .line 190
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 191
    invoke-virtual {v2, v5, v4}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :goto_2
    :try_start_2
    monitor-exit v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 196
    throw p0

    .line 197
    :cond_3
    invoke-virtual {v2, v5, v4, v1}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 198
    .line 199
    .line 200
    :cond_4
    :goto_3
    return-void

    .line 201
    :catchall_1
    move-exception p0

    .line 202
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 203
    throw p0

    .line 204
    :pswitch_1
    iget-object p0, p0, LGf/A;->b:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast p0, LJ4/o1;

    .line 207
    .line 208
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    iget-object v3, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 220
    .line 221
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    if-ne v2, v3, :cond_5

    .line 226
    .line 227
    move v0, v1

    .line 228
    :cond_5
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 229
    .line 230
    .line 231
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-static {}, LJ4/B$a;->m()LZf/o;

    .line 237
    .line 238
    .line 239
    invoke-interface {p0}, LJ4/B$a;->j()V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_2
    iget-object p0, p0, LGf/A;->b:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast p0, Lcom/google/android/material/textfield/TextInputLayout;

    .line 246
    .line 247
    iget-object p0, p0, Lcom/google/android/material/textfield/TextInputLayout;->d:Landroid/widget/EditText;

    .line 248
    .line 249
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
