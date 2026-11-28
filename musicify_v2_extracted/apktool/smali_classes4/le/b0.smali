.class public final Lle/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Lle/a0;

.field public final synthetic b:Lle/c0;


# direct methods
.method public constructor <init>(Lle/c0;Lle/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lle/b0;->b:Lle/c0;

    .line 8
    .line 9
    iput-object p2, p0, Lle/b0;->a:Lle/a0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lle/b0;->b:Lle/c0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lle/c0;->b:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    iget-object v1, p0, Lle/b0;->a:Lle/a0;

    .line 10
    .line 11
    iget-object v2, v1, Lle/a0;->b:Lje/b;

    .line 12
    .line 13
    iget v3, v2, Lje/b;->b:I

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x1

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    iget-object v3, v2, Lje/b;->c:Landroid/app/PendingIntent;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    move v3, v5

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v3, v4

    .line 26
    :goto_0
    if-eqz v3, :cond_2

    .line 27
    .line 28
    iget-object p0, v0, Lle/f;->a:Ljava/lang/Object;

    .line 29
    .line 30
    invoke-virtual {v0}, Lle/f;->a()Landroid/app/Activity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, v2, Lje/b;->c:Landroid/app/PendingIntent;

    .line 35
    .line 36
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget v1, v1, Lle/a0;->a:I

    .line 40
    .line 41
    sget v3, Lcom/google/android/gms/common/api/GoogleApiActivity;->b:I

    .line 42
    .line 43
    new-instance v3, Landroid/content/Intent;

    .line 44
    .line 45
    const-class v6, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 46
    .line 47
    invoke-direct {v3, v0, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "pending_intent"

    .line 51
    .line 52
    invoke-virtual {v3, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    const-string v0, "failing_client_id"

    .line 56
    .line 57
    invoke-virtual {v3, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    const-string v0, "notify_manager"

    .line 61
    .line 62
    invoke-virtual {v3, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, v3, v5}, Lle/g;->startActivityForResult(Landroid/content/Intent;I)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    invoke-virtual {v0}, Lle/f;->a()Landroid/app/Activity;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget v6, v2, Lje/b;->b:I

    .line 74
    .line 75
    iget-object v7, v0, Lle/c0;->e:Lje/e;

    .line 76
    .line 77
    const/4 v8, 0x0

    .line 78
    invoke-virtual {v7, v6, v3, v8}, Lje/f;->a(ILandroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    if-eqz v3, :cond_3

    .line 83
    .line 84
    invoke-virtual {v0}, Lle/f;->a()Landroid/app/Activity;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iget-object v1, v0, Lle/f;->a:Ljava/lang/Object;

    .line 89
    .line 90
    iget v2, v2, Lje/b;->b:I

    .line 91
    .line 92
    invoke-virtual {v7, p0, v1, v2, v0}, Lje/e;->e(Landroid/app/Activity;Lle/g;ILandroid/content/DialogInterface$OnCancelListener;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    iget v3, v2, Lje/b;->b:I

    .line 97
    .line 98
    const/16 v6, 0x12

    .line 99
    .line 100
    if-ne v3, v6, :cond_7

    .line 101
    .line 102
    invoke-virtual {v0}, Lle/f;->a()Landroid/app/Activity;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    new-instance v2, Landroid/widget/ProgressBar;

    .line 107
    .line 108
    const v3, 0x101007a

    .line 109
    .line 110
    .line 111
    invoke-direct {v2, v1, v8, v3}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v5}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    new-instance v3, Landroid/app/AlertDialog$Builder;

    .line 121
    .line 122
    invoke-direct {v3, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3, v2}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 126
    .line 127
    .line 128
    invoke-static {v1, v6}, Lne/u;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v3, v2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 133
    .line 134
    .line 135
    const-string v2, ""

    .line 136
    .line 137
    invoke-virtual {v3, v2, v8}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    const-string v3, "GooglePlayServicesUpdatingDialog"

    .line 145
    .line 146
    invoke-static {v1, v2, v3, v0}, Lje/e;->g(Landroid/app/Activity;Landroid/app/AlertDialog;Ljava/lang/String;Landroid/content/DialogInterface$OnCancelListener;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0}, Lle/f;->a()Landroid/app/Activity;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    new-instance v1, LA0/g;

    .line 158
    .line 159
    invoke-direct {v1, p0, v2}, LA0/g;-><init>(Lle/b0;Landroid/app/AlertDialog;)V

    .line 160
    .line 161
    .line 162
    new-instance v3, Landroid/content/IntentFilter;

    .line 163
    .line 164
    const-string v4, "android.intent.action.PACKAGE_ADDED"

    .line 165
    .line 166
    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string v4, "package"

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    new-instance v4, Lle/E;

    .line 175
    .line 176
    invoke-direct {v4, v1}, Lle/E;-><init>(LA0/g;)V

    .line 177
    .line 178
    .line 179
    const/4 v1, 0x2

    .line 180
    invoke-static {v0, v4, v3, v8, v1}, Ll2/a;->c(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;I)Landroid/content/Intent;

    .line 181
    .line 182
    .line 183
    iput-object v0, v4, Lle/E;->a:Landroid/content/Context;

    .line 184
    .line 185
    invoke-static {v0}, Lje/i;->b(Landroid/content/Context;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_6

    .line 190
    .line 191
    iget-object p0, p0, Lle/b0;->b:Lle/c0;

    .line 192
    .line 193
    iget-object v0, p0, Lle/c0;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 194
    .line 195
    invoke-virtual {v0, v8}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    check-cast p0, Lle/s;

    .line 199
    .line 200
    iget-object p0, p0, Lle/s;->g:Lle/e;

    .line 201
    .line 202
    iget-object p0, p0, Lle/e;->H:LGe/f;

    .line 203
    .line 204
    const/4 v0, 0x3

    .line 205
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 210
    .line 211
    .line 212
    invoke-virtual {v2}, Landroid/app/Dialog;->isShowing()Z

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    if-eqz p0, :cond_4

    .line 217
    .line 218
    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 219
    .line 220
    .line 221
    :cond_4
    monitor-enter v4

    .line 222
    :try_start_0
    iget-object p0, v4, Lle/E;->a:Landroid/content/Context;

    .line 223
    .line 224
    if-eqz p0, :cond_5

    .line 225
    .line 226
    invoke-virtual {p0, v4}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 227
    .line 228
    .line 229
    goto :goto_1

    .line 230
    :catchall_0
    move-exception p0

    .line 231
    goto :goto_2

    .line 232
    :cond_5
    :goto_1
    iput-object v8, v4, Lle/E;->a:Landroid/content/Context;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 233
    .line 234
    monitor-exit v4

    .line 235
    return-void

    .line 236
    :goto_2
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 237
    throw p0

    .line 238
    :cond_6
    :goto_3
    return-void

    .line 239
    :cond_7
    iget p0, v1, Lle/a0;->a:I

    .line 240
    .line 241
    invoke-virtual {v0, v2, p0}, Lle/c0;->h(Lje/b;I)V

    .line 242
    .line 243
    .line 244
    return-void
.end method
