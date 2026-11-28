.class public Lcom/apple/android/music/download/controller/DownloadService;
.super Landroid/app/Service;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/download/controller/DownloadService$e;,
        Lcom/apple/android/music/download/controller/DownloadService$f;,
        Lcom/apple/android/music/download/controller/DownloadService$d;
    }
.end annotation


# static fields
.field public static final synthetic M:I


# instance fields
.field public final H:Lcom/apple/android/music/download/controller/DownloadService$e;

.field public final L:Lcom/apple/android/music/download/controller/DownloadService$b;

.field public a:Ls8/g;

.field public b:Ls8/a;

.field public c:LE8/e;

.field public d:Landroid/app/NotificationManager;

.field public e:Lk2/m;

.field public f:Z

.field public g:Z

.field public h:Landroid/app/PendingIntent;

.field public j:Z

.field public k:Lk2/j;

.field public l:Ljava/lang/Thread$UncaughtExceptionHandler;

.field public final x:Lcom/apple/android/music/download/controller/DownloadService$a;

.field public final y:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/download/controller/DownloadService$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/download/controller/DownloadService$a;-><init>(Lcom/apple/android/music/download/controller/DownloadService;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->x:Lcom/apple/android/music/download/controller/DownloadService$a;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/download/controller/DownloadService$e;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/apple/android/music/download/controller/DownloadService$e;-><init>(Lcom/apple/android/music/download/controller/DownloadService;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->H:Lcom/apple/android/music/download/controller/DownloadService$e;

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/download/controller/DownloadService$b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/apple/android/music/download/controller/DownloadService$b;-><init>(Lcom/apple/android/music/download/controller/DownloadService;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->L:Lcom/apple/android/music/download/controller/DownloadService$b;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->h:Landroid/app/PendingIntent;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-class v1, Lcom/apple/android/music/common/MainActivity;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "intent_key_show_downloads"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    const/high16 v1, 0x30000000

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 32
    .line 33
    new-instance v0, Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    new-array v3, v2, [Landroid/content/Intent;

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, [Landroid/content/Intent;

    .line 52
    .line 53
    new-instance v3, Landroid/content/Intent;

    .line 54
    .line 55
    aget-object v4, v1, v2

    .line 56
    .line 57
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 58
    .line 59
    .line 60
    const v4, 0x1000c000

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    aput-object v3, v1, v2

    .line 68
    .line 69
    const/high16 v3, 0xc000000

    .line 70
    .line 71
    invoke-static {p0, v2, v1, v3, v0}, Landroid/app/PendingIntent;->getActivities(Landroid/content/Context;I[Landroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->h:Landroid/app/PendingIntent;

    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 78
    .line 79
    iput-object v0, p0, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 80
    .line 81
    return-void

    .line 82
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v0, "No intents added to TaskStackBuilder; cannot getPendingIntent"

    .line 85
    .line 86
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 16
    .line 17
    const/16 v1, 0xc

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 23
    .line 24
    iget-object p0, p0, LE8/e;->f:LG8/x;

    .line 25
    .line 26
    invoke-virtual {p0}, LG8/x;->a()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lk2/m;

    .line 7
    .line 8
    const-string v1, "downloads"

    .line 9
    .line 10
    invoke-direct {v0, p0, v1}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, v0, Lk2/m;->w:Landroid/app/Notification;

    .line 14
    .line 15
    const v2, 0x7f080767

    .line 16
    .line 17
    .line 18
    iput v2, v1, Landroid/app/Notification;->icon:I

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/high16 v2, 0x7f100000

    .line 25
    .line 26
    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lk2/m;->e(Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v0, v1, v2}, Lk2/m;->d(IZ)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    iput-boolean v1, v0, Lk2/m;->p:Z

    .line 40
    .line 41
    iput v1, v0, Lk2/m;->s:I

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const v2, 0x7f060081

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iput v1, v0, Lk2/m;->r:I

    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 57
    .line 58
    return-void
.end method

.method public final d(Lcom/apple/android/music/download/controller/DownloadService$f;)V
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->g:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->c()V

    .line 14
    .line 15
    .line 16
    :cond_1
    sget-object v0, Lcom/apple/android/music/download/controller/DownloadService$c;->b:[I

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    aget p1, v0, p1

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    const/4 v1, 0x1

    .line 26
    const v2, 0x7f140482

    .line 27
    .line 28
    .line 29
    if-eq p1, v1, :cond_7

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    if-eq p1, v3, :cond_6

    .line 33
    .line 34
    const/4 v3, 0x3

    .line 35
    if-eq p1, v3, :cond_4

    .line 36
    .line 37
    const/4 v0, 0x4

    .line 38
    if-eq p1, v0, :cond_2

    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const v2, 0x7f140486

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p1, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 63
    .line 64
    :try_start_0
    invoke-static {}, Lja/J;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    goto :goto_0

    .line 69
    :catch_0
    const-string p1, ""

    .line 70
    .line 71
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const v2, 0x7f03000f

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    aget-object v0, v0, v1

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    const p1, 0x7f140485

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const p1, 0x7f140484

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Lk2/m;->c(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->a()V

    .line 111
    .line 112
    .line 113
    goto/16 :goto_2

    .line 114
    .line 115
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 116
    .line 117
    invoke-virtual {p1}, Ls8/g;->b()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    invoke-static {v2}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    iput-object v2, v1, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 139
    .line 140
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 141
    .line 142
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    const v4, 0x7f120011

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v4, p1, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {v1, p1}, Lk2/m;->c(Ljava/lang/CharSequence;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->k:Lk2/j;

    .line 165
    .line 166
    if-nez p1, :cond_5

    .line 167
    .line 168
    new-instance p1, Landroid/content/Intent;

    .line 169
    .line 170
    const-class v1, Lcom/apple/android/music/pushnotifications/NotificationBroadcastReceiver;

    .line 171
    .line 172
    const-string v2, "CancelAllDownloads"

    .line 173
    .line 174
    invoke-direct {p1, v2, v0, p0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Class;)V

    .line 175
    .line 176
    .line 177
    const-string v0, "NOTIFICATION_ID"

    .line 178
    .line 179
    const/16 v1, 0x64

    .line 180
    .line 181
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 182
    .line 183
    .line 184
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 185
    .line 186
    const/high16 v0, 0xc000000

    .line 187
    .line 188
    invoke-static {p0, v1, p1, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    new-instance v0, Lk2/j;

    .line 193
    .line 194
    const v1, 0x7f14047e

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    const/high16 v2, 0x7f100000

    .line 202
    .line 203
    invoke-direct {v0, v2, p1, v1}, Lk2/j;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->k:Lk2/j;

    .line 207
    .line 208
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 209
    .line 210
    iget-object p1, p1, Lk2/m;->b:Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->a()V

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 220
    .line 221
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    invoke-static {v0}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    iput-object v0, p1, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 237
    .line 238
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 239
    .line 240
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    const v1, 0x7f140480

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {p1, v0}, Lk2/m;->c(Ljava/lang/CharSequence;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->a()V

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 259
    .line 260
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    invoke-static {v1}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    iput-object v1, p1, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 276
    .line 277
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 278
    .line 279
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    const v2, 0x7f140481

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {p1, v1}, Lk2/m;->c(Ljava/lang/CharSequence;)V

    .line 291
    .line 292
    .line 293
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 294
    .line 295
    iput-object v0, p1, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 296
    .line 297
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 298
    .line 299
    invoke-virtual {p1}, Lk2/m;->a()Landroid/app/Notification;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 304
    .line 305
    const/16 v0, 0xc

    .line 306
    .line 307
    invoke-virtual {p0, v0, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 308
    .line 309
    .line 310
    return-void
.end method

.method public final e()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 7
    .line 8
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->c()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->e:Lk2/m;

    .line 19
    .line 20
    invoke-virtual {v1}, Lk2/m;->a()Landroid/app/Notification;

    .line 21
    .line 22
    .line 23
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    new-instance v1, Lk2/m;

    .line 26
    .line 27
    const-string v2, "downloads"

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, v1, Lk2/m;->w:Landroid/app/Notification;

    .line 33
    .line 34
    const v3, 0x7f080767

    .line 35
    .line 36
    .line 37
    iput v3, v2, Landroid/app/Notification;->icon:I

    .line 38
    .line 39
    invoke-virtual {v1}, Lk2/m;->a()Landroid/app/Notification;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    :try_start_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v3, 0x22

    .line 46
    .line 47
    const/16 v4, 0xc

    .line 48
    .line 49
    const/4 v5, 0x1

    .line 50
    if-lt v2, v3, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0, v4, v1, v5}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-virtual {p0, v4, v1, v5}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;I)V

    .line 57
    .line 58
    .line 59
    :goto_1
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0, v4, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    :catch_1
    const/4 v1, 0x0

    .line 71
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->H:Lcom/apple/android/music/download/controller/DownloadService$e;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->g:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->g:Z

    .line 10
    .line 11
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->t()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    iget-boolean v0, v0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->g()V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lt8/e;->e()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    iget-boolean v0, v0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->g()V

    .line 38
    .line 39
    .line 40
    :cond_2
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lt8/e;->e()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 48
    .line 49
    .line 50
    throw v1

    .line 51
    :catch_0
    iget-boolean v0, v0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->g()V

    .line 56
    .line 57
    .line 58
    :cond_3
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lt8/e;->e()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void
.end method

.method public final g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->H:Lcom/apple/android/music/download/controller/DownloadService$e;

    .line 2
    .line 3
    :try_start_0
    iget-boolean v1, v0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    :catch_0
    :cond_0
    return-void
.end method

.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    new-instance p1, Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, v0}, Lcom/apple/android/music/download/controller/DownloadService$d;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public final onCreate()V
    .locals 10

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    const-string v0, "notification"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/app/NotificationManager;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 13
    .line 14
    const v0, 0x7f14047f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Landroid/app/NotificationChannel;

    .line 22
    .line 23
    const-string v2, "downloads"

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    invoke-direct {v1, v2, v0, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {v1, v0}, Landroid/app/NotificationChannel;->enableVibration(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroid/app/NotificationChannel;->enableLights(Z)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->e()V

    .line 42
    .line 43
    .line 44
    iget-boolean v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->f:Z

    .line 45
    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    iput-boolean v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->f:Z

    .line 50
    .line 51
    sget-object v1, Lcom/apple/android/music/download/controller/DownloadService$f;->START_DOWNLOAD:Lcom/apple/android/music/download/controller/DownloadService$f;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Lcom/apple/android/music/download/controller/DownloadService;->d(Lcom/apple/android/music/download/controller/DownloadService$f;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    sget-object v2, LWh/a;->c:LOh/f;

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance v2, LG4/c;

    .line 71
    .line 72
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v3, LFh/a;->e:LFh/a$j;

    .line 76
    .line 77
    invoke-virtual {v1, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->l:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 85
    .line 86
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->x:Lcom/apple/android/music/download/controller/DownloadService$a;

    .line 87
    .line 88
    invoke-static {v1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Ls8/a;

    .line 92
    .line 93
    invoke-direct {v1}, Ls8/a;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->b:Ls8/a;

    .line 97
    .line 98
    new-instance v9, Lu8/c;

    .line 99
    .line 100
    invoke-direct {v9}, Lu8/c;-><init>()V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Lcom/apple/android/music/download/controller/DownloadService;->b:Ls8/a;

    .line 104
    .line 105
    new-instance v2, Lu8/d;

    .line 106
    .line 107
    new-instance v3, Ly8/b;

    .line 108
    .line 109
    invoke-direct {v3, p0, v1}, Ly8/b;-><init>(Lcom/apple/android/music/download/controller/DownloadService;Ls8/a;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {v2, v3}, Lu8/d;-><init>(Ly8/b;)V

    .line 113
    .line 114
    .line 115
    monitor-enter v9

    .line 116
    :try_start_0
    iget-object v1, v9, Lu8/c;->a:Ljava/util/LinkedHashMap;

    .line 117
    .line 118
    iget-object v3, v2, Lu8/a;->a:Lu8/a$a;

    .line 119
    .line 120
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    monitor-exit v9

    .line 126
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1, v0, p0, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 131
    .line 132
    .line 133
    new-instance v4, Ls8/g;

    .line 134
    .line 135
    invoke-direct {v4}, Ls8/g;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-object v4, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 139
    .line 140
    new-instance v2, LE8/e;

    .line 141
    .line 142
    new-instance v5, LG8/b;

    .line 143
    .line 144
    invoke-direct {v5}, LG8/b;-><init>()V

    .line 145
    .line 146
    .line 147
    new-instance v6, Lcom/apple/android/music/library3/librarypin/j;

    .line 148
    .line 149
    const/16 v0, 0x9

    .line 150
    .line 151
    invoke-direct {v6, v0}, Lcom/apple/android/music/library3/librarypin/j;-><init>(I)V

    .line 152
    .line 153
    .line 154
    new-instance v7, LF8/b;

    .line 155
    .line 156
    invoke-direct {v7}, LF8/b;-><init>()V

    .line 157
    .line 158
    .line 159
    iget-object v8, p0, Lcom/apple/android/music/download/controller/DownloadService;->b:Ls8/a;

    .line 160
    .line 161
    move-object v3, p0

    .line 162
    invoke-direct/range {v2 .. v9}, LE8/e;-><init>(Lcom/apple/android/music/download/controller/DownloadService;Ls8/g;LG8/b;Lcom/apple/android/music/library3/librarypin/j;LF8/b;Ls8/a;Lu8/c;)V

    .line 163
    .line 164
    .line 165
    iput-object v2, v3, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 166
    .line 167
    iget-object p0, v3, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 168
    .line 169
    iput-object v2, p0, Ls8/g;->l:LE8/e;

    .line 170
    .line 171
    invoke-virtual {p0, v3}, Ls8/g;->g(Lt8/c;)V

    .line 172
    .line 173
    .line 174
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-eqz p0, :cond_2

    .line 179
    .line 180
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-nez p0, :cond_1

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_1
    return-void

    .line 194
    :cond_2
    :goto_0
    invoke-virtual {v3}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :catchall_0
    move-exception v0

    .line 199
    move-object p0, v0

    .line 200
    monitor-exit v9

    .line 201
    throw p0
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 19
    .line 20
    const/16 v1, 0xc

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->l:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 26
    .line 27
    invoke-static {v0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, p0}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-class v1, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;

    .line 45
    .line 46
    iget-object v2, v0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    .line 48
    monitor-enter v2

    .line 49
    :try_start_0
    iget-object v0, v0, Llh/b;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    throw p0

    .line 70
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 71
    .line 72
    if-eqz p0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, Ls8/g;->h:LF/a;

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-virtual {v0}, LF/b0;->clear()V

    .line 80
    .line 81
    .line 82
    iput-object v1, p0, Ls8/g;->h:LF/a;

    .line 83
    .line 84
    :cond_2
    iget-object v0, p0, Ls8/g;->j:LF/a;

    .line 85
    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    invoke-virtual {v0}, LF/b0;->clear()V

    .line 89
    .line 90
    .line 91
    iput-object v1, p0, Ls8/g;->j:LF/a;

    .line 92
    .line 93
    :cond_3
    iget-object v0, p0, Ls8/g;->g:LAh/a;

    .line 94
    .line 95
    invoke-virtual {v0}, LAh/a;->dispose()V

    .line 96
    .line 97
    .line 98
    iput-object v1, p0, Ls8/g;->g:LAh/a;

    .line 99
    .line 100
    :cond_4
    return-void
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_2

    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/download/controller/DownloadService$c;->a:[I

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    aget p1, p1, p2

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    if-eq p1, p2, :cond_1

    .line 16
    .line 17
    const/4 p2, 0x3

    .line 18
    if-eq p1, p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p1, Lcom/apple/android/music/download/controller/DownloadService$f;->PROGRESS_DOWNLOAD:Lcom/apple/android/music/download/controller/DownloadService$f;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/download/controller/DownloadService;->d(Lcom/apple/android/music/download/controller/DownloadService$f;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    sget-object p1, Lja/J;->a:Lja/J;

    .line 28
    .line 29
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 30
    .line 31
    sget-object p1, LXj/b;->b:LXj/b;

    .line 32
    .line 33
    new-instance v0, Lja/I;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {v0, p2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    sget-object p1, Lt8/d;->SERVICE_OUT_OF_STORAGE:Lt8/d;

    .line 47
    .line 48
    if-ne p2, p1, :cond_3

    .line 49
    .line 50
    iget-boolean p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->j:Z

    .line 51
    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    iput-boolean v0, p0, Lcom/apple/android/music/download/controller/DownloadService;->j:Z

    .line 55
    .line 56
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-instance p1, Lcom/apple/android/music/download/events/OutOfStorageEvent;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->a()V

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_0
    return-void
.end method

.method public onEvent(Lcom/apple/android/music/commerce/events/LogoutEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->e()V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, LE8/e;->h()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onTimeout(II)V
    .locals 0

    .line 1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 p2, 0x23

    .line 4
    .line 5
    if-lt p1, p2, :cond_2

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/Service;->stopForeground(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->d:Landroid/app/NotificationManager;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/16 p2, 0xc

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/app/NotificationManager;->cancel(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, LE8/e;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_2
    return-void
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
