.class public final LN4/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/a$b;,
        LN4/a$e;,
        LN4/a$d;,
        LN4/a$f;,
        LN4/a$g;,
        LN4/a$c;,
        LN4/a$h;,
        LN4/a$i;
    }
.end annotation


# static fields
.field public static final synthetic G:I


# instance fields
.field public A:LN4/h;

.field public B:LN4/h;

.field public C:I

.field public D:LN4/a$c;

.field public E:Landroid/support/v4/media/session/MediaSessionCompat;

.field public final F:LN4/a$a;

.field public final a:LN4/a$b;

.field public final b:Ljava/util/HashMap;

.field public final c:LN4/w;

.field public d:LN4/m$g;

.field public e:LN4/i$e;

.field public f:Lcom/google/android/gms/internal/cast/X;

.field public g:LN4/m$e;

.field public final h:Landroid/content/Context;

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/ref/WeakReference<",
            "LN4/m;",
            ">;>;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/m$g;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/HashMap;

.field public final l:Ljava/util/HashMap;

.field public final m:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/m$f;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/a$f;",
            ">;"
        }
    .end annotation
.end field

.field public final o:LN4/x;

.field public final p:LN4/a$e;

.field public final q:Z

.field public final r:Z

.field public s:LN4/e;

.field public final t:LN4/t$a;

.field public final u:LN4/p;

.field public v:LN4/q;

.field public w:LN4/m$g;

.field public x:LN4/m$g;

.field public y:LN4/m$g;

.field public z:LN4/i$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "AxMediaRouter"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN4/a$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LN4/a$b;-><init>(LN4/a;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/a;->a:LN4/a$b;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LN4/a;->b:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LN4/a;->i:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, LN4/a;->j:Ljava/util/ArrayList;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, LN4/a;->k:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance v0, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, LN4/a;->l:Ljava/util/HashMap;

    .line 45
    .line 46
    new-instance v0, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, LN4/a;->m:Ljava/util/ArrayList;

    .line 52
    .line 53
    new-instance v0, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, LN4/a;->n:Ljava/util/ArrayList;

    .line 59
    .line 60
    new-instance v0, LN4/x;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    iput v1, v0, LN4/x;->c:I

    .line 67
    .line 68
    const/4 v2, 0x3

    .line 69
    iput v2, v0, LN4/x;->d:I

    .line 70
    .line 71
    iput-object v0, p0, LN4/a;->o:LN4/x;

    .line 72
    .line 73
    new-instance v0, LN4/a$e;

    .line 74
    .line 75
    invoke-direct {v0, p0}, LN4/a$e;-><init>(LN4/a;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, LN4/a;->p:LN4/a$e;

    .line 79
    .line 80
    new-instance v0, LN4/a$a;

    .line 81
    .line 82
    invoke-direct {v0, p0}, LN4/a$a;-><init>(LN4/a;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, LN4/a;->F:LN4/a$a;

    .line 86
    .line 87
    iput-object p1, p0, LN4/a;->h:Landroid/content/Context;

    .line 88
    .line 89
    const-string v0, "activity"

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/app/ActivityManager;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput-boolean v0, p0, LN4/a;->q:Z

    .line 102
    .line 103
    sget v0, Landroidx/mediarouter/media/MediaTransferReceiver;->a:I

    .line 104
    .line 105
    new-instance v0, Landroid/content/Intent;

    .line 106
    .line 107
    const-class v2, Landroidx/mediarouter/media/MediaTransferReceiver;

    .line 108
    .line 109
    invoke-direct {v0, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {v2, v0, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/4 v2, 0x1

    .line 132
    if-lez v0, :cond_0

    .line 133
    .line 134
    move v0, v2

    .line 135
    goto :goto_0

    .line 136
    :cond_0
    move v0, v1

    .line 137
    :goto_0
    iput-boolean v0, p0, LN4/a;->r:Z

    .line 138
    .line 139
    sget v3, LN4/z;->a:I

    .line 140
    .line 141
    new-instance v3, Landroid/content/Intent;

    .line 142
    .line 143
    const-class v4, LN4/z;

    .line 144
    .line 145
    invoke-direct {v3, p1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {v4, v3, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 164
    .line 165
    .line 166
    const/4 v1, 0x0

    .line 167
    if-eqz v0, :cond_1

    .line 168
    .line 169
    new-instance v0, LN4/e;

    .line 170
    .line 171
    new-instance v3, LN4/a$d;

    .line 172
    .line 173
    invoke-direct {v3, p0}, LN4/a$d;-><init>(LN4/a;)V

    .line 174
    .line 175
    .line 176
    invoke-direct {v0, p1, v3}, LN4/e;-><init>(Landroid/content/Context;LN4/a$d;)V

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_1
    move-object v0, v1

    .line 181
    :goto_1
    iput-object v0, p0, LN4/a;->s:LN4/e;

    .line 182
    .line 183
    new-instance v0, LN4/t$a;

    .line 184
    .line 185
    invoke-direct {v0, p1, p0}, LN4/t$b;-><init>(Landroid/content/Context;LN4/a;)V

    .line 186
    .line 187
    .line 188
    iput-object v0, p0, LN4/a;->t:LN4/t$a;

    .line 189
    .line 190
    new-instance v3, LN4/p;

    .line 191
    .line 192
    new-instance v4, LCf/h;

    .line 193
    .line 194
    const/4 v5, 0x2

    .line 195
    invoke-direct {v4, p0, v5}, LCf/h;-><init>(Ljava/lang/Object;I)V

    .line 196
    .line 197
    .line 198
    invoke-direct {v3, v4}, LN4/p;-><init>(LCf/h;)V

    .line 199
    .line 200
    .line 201
    iput-object v3, p0, LN4/a;->u:LN4/p;

    .line 202
    .line 203
    invoke-virtual {p0, v0, v2}, LN4/a;->a(LN4/i;Z)V

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, LN4/a;->s:LN4/e;

    .line 207
    .line 208
    if-eqz v0, :cond_2

    .line 209
    .line 210
    invoke-virtual {p0, v0, v2}, LN4/a;->a(LN4/i;Z)V

    .line 211
    .line 212
    .line 213
    :cond_2
    new-instance v0, LN4/w;

    .line 214
    .line 215
    invoke-direct {v0, p1, p0}, LN4/w;-><init>(Landroid/content/Context;LN4/a;)V

    .line 216
    .line 217
    .line 218
    iput-object v0, p0, LN4/a;->c:LN4/w;

    .line 219
    .line 220
    iget-boolean p0, v0, LN4/w;->g:Z

    .line 221
    .line 222
    if-nez p0, :cond_3

    .line 223
    .line 224
    iput-boolean v2, v0, LN4/w;->g:Z

    .line 225
    .line 226
    new-instance p0, Landroid/content/IntentFilter;

    .line 227
    .line 228
    invoke-direct {p0}, Landroid/content/IntentFilter;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string p1, "android.intent.action.PACKAGE_ADDED"

    .line 232
    .line 233
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string p1, "android.intent.action.PACKAGE_REMOVED"

    .line 237
    .line 238
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const-string p1, "android.intent.action.PACKAGE_CHANGED"

    .line 242
    .line 243
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string p1, "android.intent.action.PACKAGE_REPLACED"

    .line 247
    .line 248
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    const-string p1, "android.intent.action.PACKAGE_RESTARTED"

    .line 252
    .line 253
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    const-string p1, "package"

    .line 257
    .line 258
    invoke-virtual {p0, p1}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    iget-object p1, v0, LN4/w;->c:Landroid/os/Handler;

    .line 262
    .line 263
    iget-object v2, v0, LN4/w;->a:Landroid/content/Context;

    .line 264
    .line 265
    iget-object v3, v0, LN4/w;->h:LN4/w$a;

    .line 266
    .line 267
    invoke-virtual {v2, v3, p0, v1, p1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 268
    .line 269
    .line 270
    iget-object p0, v0, LN4/w;->i:LN4/w$b;

    .line 271
    .line 272
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 273
    .line 274
    .line 275
    :cond_3
    return-void
.end method


# virtual methods
.method public final a(LN4/i;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, LN4/a;->d(LN4/i;)LN4/m$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LN4/m$f;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2}, LN4/m$f;-><init>(LN4/i;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LN4/a;->m:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LN4/a;->a:LN4/a$b;

    .line 18
    .line 19
    const/16 v1, 0x201

    .line 20
    .line 21
    invoke-virtual {p2, v1, v0}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p1, LN4/i;->g:LN4/k;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p2}, LN4/a;->p(LN4/m$f;LN4/k;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, LN4/m;->b()V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, LN4/a;->p:LN4/a$e;

    .line 33
    .line 34
    iput-object p2, p1, LN4/i;->d:LN4/i$a;

    .line 35
    .line 36
    iget-object p0, p0, LN4/a;->A:LN4/h;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, LN4/i;->g(LN4/h;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final b(LN4/m$f;Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p1, LN4/m$f;->d:LN4/i$d;

    .line 2
    .line 3
    iget-object v0, v0, LN4/i$d;->a:Landroid/content/ComponentName;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-boolean p1, p1, LN4/m$f;->c:Z

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    move-object v1, p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, ":"

    .line 16
    .line 17
    invoke-static {v0, v1, p2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :goto_0
    iget-object v2, p0, LN4/a;->l:Ljava/util/HashMap;

    .line 22
    .line 23
    if-nez p1, :cond_7

    .line 24
    .line 25
    iget-object p0, p0, LN4/a;->j:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v3, 0x0

    .line 32
    move v4, v3

    .line 33
    :goto_1
    const/4 v5, -0x1

    .line 34
    if-ge v4, p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    check-cast v6, LN4/m$g;

    .line 41
    .line 42
    iget-object v6, v6, LN4/m$g;->c:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    move v4, v5

    .line 55
    :goto_2
    if-gez v4, :cond_3

    .line 56
    .line 57
    goto :goto_6

    .line 58
    :cond_3
    const/4 p1, 0x2

    .line 59
    :goto_3
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 60
    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v6, "_"

    .line 70
    .line 71
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    move v7, v3

    .line 86
    :goto_4
    if-ge v7, v6, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    check-cast v8, LN4/m$g;

    .line 93
    .line 94
    iget-object v8, v8, LN4/m$g;->c:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v8, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-eqz v8, :cond_4

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_5
    move v7, v5

    .line 107
    :goto_5
    if-gez v7, :cond_6

    .line 108
    .line 109
    new-instance p0, Lw2/b;

    .line 110
    .line 111
    invoke-direct {p0, v0, p2}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, p0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    return-object v4

    .line 118
    :cond_6
    add-int/lit8 p1, p1, 0x1

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_7
    :goto_6
    new-instance p0, Lw2/b;

    .line 122
    .line 123
    invoke-direct {p0, v0, p2}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    return-object v1
.end method

.method public final c()LN4/m$g;
    .locals 4

    .line 1
    iget-object v0, p0, LN4/a;->j:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, LN4/m$g;

    .line 18
    .line 19
    iget-object v2, p0, LN4/a;->w:LN4/m$g;

    .line 20
    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, LN4/m$g;->c()LN4/i;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iget-object v3, p0, LN4/a;->t:LN4/t$a;

    .line 28
    .line 29
    if-ne v2, v3, :cond_0

    .line 30
    .line 31
    const-string v2, "android.media.intent.category.LIVE_AUDIO"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, LN4/m$g;->m(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    const-string v2, "android.media.intent.category.LIVE_VIDEO"

    .line 40
    .line 41
    invoke-virtual {v1, v2}, LN4/m$g;->m(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    invoke-virtual {v1}, LN4/m$g;->f()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_1
    iget-object p0, p0, LN4/a;->w:LN4/m$g;

    .line 55
    .line 56
    return-object p0
.end method

.method public final d(LN4/i;)LN4/m$f;
    .locals 2

    .line 1
    iget-object p0, p0, LN4/a;->m:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LN4/m$f;

    .line 18
    .line 19
    iget-object v1, v0, LN4/m$f;->a:LN4/i;

    .line 20
    .line 21
    if-ne v1, p1, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public final e()Ljava/util/ArrayList;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LN4/a;->k:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, LN4/a$g;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-object v0
.end method

.method public final f(LN4/m$d;)LN4/a$g;
    .locals 1

    .line 1
    iget-object p0, p0, LN4/a;->k:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LN4/a$g;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public final g(LN4/m$g;)LN4/i$e;
    .locals 3

    .line 1
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LN4/a;->e:LN4/i$e;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    instance-of v0, p1, LN4/m$d;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, LN4/m$d;

    .line 17
    .line 18
    invoke-virtual {v0}, LN4/m$d;->n()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v0}, LN4/a;->f(LN4/m$d;)LN4/a$g;

    .line 25
    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_1
    iget-object v0, p0, LN4/a;->b:Ljava/util/HashMap;

    .line 29
    .line 30
    iget-object p1, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, LN4/i$e;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_2
    iget-object p0, p0, LN4/a;->k:Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    return-object p1

    .line 58
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, LN4/a$g;

    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    throw v1
.end method

.method public final h()LN4/m$g;
    .locals 1

    .line 1
    iget-object p0, p0, LN4/a;->d:LN4/m$g;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "There is no currently selected route.  The media router has not yet been fully initialized."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN4/a;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LN4/a;->v:LN4/q;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-boolean p0, p0, LN4/q;->b:Z

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_1
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final j()V
    .locals 6

    .line 1
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 2
    .line 3
    invoke-virtual {v0}, LN4/m$g;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 12
    .line 13
    iget-object v0, v0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/util/HashSet;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, LN4/m$g;

    .line 39
    .line 40
    iget-object v3, v3, LN4/m$g;->c:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v2, p0, LN4/a;->b:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Ljava/util/Map$Entry;

    .line 67
    .line 68
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-nez v5, :cond_2

    .line 77
    .line 78
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, LN4/i$e;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-virtual {v4, v5}, LN4/i$e;->h(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, LN4/i$e;->d()V

    .line 89
    .line 90
    .line 91
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, LN4/m$g;

    .line 110
    .line 111
    iget-object v3, v1, LN4/m$g;->c:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    if-nez v3, :cond_4

    .line 118
    .line 119
    invoke-virtual {v1}, LN4/m$g;->c()LN4/i;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    iget-object v4, p0, LN4/a;->d:LN4/m$g;

    .line 124
    .line 125
    iget-object v4, v4, LN4/m$g;->b:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v5, v1, LN4/m$g;->b:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v3, v5, v4}, LN4/i;->d(Ljava/lang/String;Ljava/lang/String;)LN4/i$e;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    if-eqz v3, :cond_4

    .line 134
    .line 135
    invoke-virtual {v3}, LN4/i$e;->e()V

    .line 136
    .line 137
    .line 138
    iget-object v1, v1, LN4/m$g;->c:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_5
    :goto_3
    return-void
.end method

.method public final k(LN4/a;LN4/m$g;LN4/i$e;IZLN4/m$g;Ljava/util/ArrayList;)V
    .locals 9

    .line 1
    iget-object v0, p0, LN4/a;->g:LN4/m$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LN4/m$e;->a()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LN4/a;->g:LN4/m$e;

    .line 10
    .line 11
    :cond_0
    new-instance v1, LN4/m$e;

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move v5, p4

    .line 17
    move v6, p5

    .line 18
    move-object v7, p6

    .line 19
    move-object/from16 v8, p7

    .line 20
    .line 21
    invoke-direct/range {v1 .. v8}, LN4/m$e;-><init>(LN4/a;LN4/m$g;LN4/i$e;IZLN4/m$g;Ljava/util/ArrayList;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, LN4/a;->g:LN4/m$e;

    .line 25
    .line 26
    iget p1, v1, LN4/m$e;->b:I

    .line 27
    .line 28
    const/4 p2, 0x3

    .line 29
    if-ne p1, p2, :cond_5

    .line 30
    .line 31
    iget-object p1, p0, LN4/a;->f:Lcom/google/android/gms/internal/cast/X;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget-object p2, p0, LN4/a;->d:LN4/m$g;

    .line 37
    .line 38
    iget-object p3, v1, LN4/m$e;->e:LN4/m$g;

    .line 39
    .line 40
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p4

    .line 44
    const-string p5, "Prepare transfer from Route(%s) to Route(%s)"

    .line 45
    .line 46
    sget-object v0, Lcom/google/android/gms/internal/cast/X;->c:Lge/b;

    .line 47
    .line 48
    invoke-virtual {v0, p5, p4}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p4, Lcom/google/android/gms/internal/cast/W;

    .line 52
    .line 53
    invoke-direct {p4, p1, p2, p3}, Lcom/google/android/gms/internal/cast/W;-><init>(Lcom/google/android/gms/internal/cast/X;LN4/m$g;LN4/m$g;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p4}, LT1/c;->a(LT1/c$c;)LT1/c$d;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p0, p0, LN4/a;->g:LN4/m$e;

    .line 61
    .line 62
    iget-object p2, p0, LN4/m$e;->h:Ljava/lang/ref/WeakReference;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, LN4/a;

    .line 69
    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    iget-object p3, p2, LN4/a;->g:LN4/m$e;

    .line 73
    .line 74
    if-eq p3, p0, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    iget-object p3, p0, LN4/m$e;->i:LT1/c$d;

    .line 78
    .line 79
    if-nez p3, :cond_3

    .line 80
    .line 81
    iput-object p1, p0, LN4/m$e;->i:LT1/c$d;

    .line 82
    .line 83
    new-instance p3, LJ4/b;

    .line 84
    .line 85
    const/4 p4, 0x1

    .line 86
    invoke-direct {p3, p0, p4}, LJ4/b;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p2, LN4/a;->a:LN4/a$b;

    .line 90
    .line 91
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    new-instance p2, LN4/n;

    .line 95
    .line 96
    invoke-direct {p2, p0}, LN4/n;-><init>(LN4/a$b;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, p1, LT1/c$d;->b:LT1/c$d$a;

    .line 100
    .line 101
    invoke-virtual {p0, p3, p2}, LT1/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    const-string p1, "future is already set"

    .line 108
    .line 109
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0

    .line 113
    :cond_4
    :goto_0
    invoke-virtual {p0}, LN4/m$e;->a()V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    :goto_1
    invoke-virtual {v1}, LN4/m$e;->b()V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final l(LN4/m$g;IZ)V
    .locals 3

    .line 1
    iget-object v0, p0, LN4/a;->j:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v0, p1, LN4/m$g;->g:Z

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, LN4/m$g;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 22
    .line 23
    if-ne v0, p1, :cond_2

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    if-eqz v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v0}, LN4/m$g;->a()LN4/m$d;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_3
    const/4 v0, 0x0

    .line 34
    :goto_0
    if-eqz v0, :cond_6

    .line 35
    .line 36
    iget-object v1, v0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x1

    .line 47
    if-ne v1, v2, :cond_6

    .line 48
    .line 49
    iget-object v0, v0, LN4/m$d;->x:LF/a;

    .line 50
    .line 51
    iget-object v1, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, LN4/i$b$a;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    iget v0, v0, LN4/i$b$a;->b:I

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    const/4 v0, 0x4

    .line 65
    :goto_1
    const/4 v1, 0x3

    .line 66
    if-eq v0, v1, :cond_5

    .line 67
    .line 68
    const/4 v1, 0x2

    .line 69
    if-ne v0, v1, :cond_6

    .line 70
    .line 71
    :cond_5
    :goto_2
    invoke-virtual {p1}, LN4/m$g;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_6
    invoke-virtual {p1}, LN4/m$g;->c()LN4/i;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iget-object v1, p0, LN4/a;->s:LN4/e;

    .line 80
    .line 81
    if-ne v0, v1, :cond_9

    .line 82
    .line 83
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 84
    .line 85
    if-eq v0, p1, :cond_9

    .line 86
    .line 87
    iget-object p0, p1, LN4/m$g;->b:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v1, p0}, LN4/e;->h(Ljava/lang/String;)Landroid/media/MediaRoute2Info;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-nez p1, :cond_7

    .line 94
    .line 95
    return-void

    .line 96
    :cond_7
    iget-object p2, v1, LN4/e;->U:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {p2, p0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    if-eqz p2, :cond_8

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_8
    iput-object p0, v1, LN4/e;->U:Ljava/lang/String;

    .line 109
    .line 110
    iget-object p0, v1, LN4/e;->j:Landroid/media/MediaRouter2;

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Landroid/media/MediaRouter2;->transferTo(Landroid/media/MediaRoute2Info;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_9
    invoke-virtual {p0, p1, p2, p3}, LN4/a;->m(LN4/m$g;IZ)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public final m(LN4/m$g;IZ)V
    .locals 13

    .line 1
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LN4/a;->w:LN4/m$g;

    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object v1, p0, LN4/a;->x:LN4/m$g;

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move v1, v2

    .line 29
    :goto_1
    array-length v3, v0

    .line 30
    if-ge v1, v3, :cond_2

    .line 31
    .line 32
    aget-object v3, v0, v1

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 51
    .line 52
    invoke-static {}, LN4/m;->b()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v0, v0, LN4/a;->x:LN4/m$g;

    .line 60
    .line 61
    :cond_3
    iget-object v0, p0, LN4/a;->h:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    :cond_4
    iget-object v0, p0, LN4/a;->y:LN4/m$g;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    iput-object v1, p0, LN4/a;->y:LN4/m$g;

    .line 72
    .line 73
    iget-object v0, p0, LN4/a;->z:LN4/i$b;

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    invoke-virtual {v0, v2}, LN4/i$e;->h(I)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LN4/a;->z:LN4/i$b;

    .line 81
    .line 82
    invoke-virtual {v0}, LN4/i$e;->d()V

    .line 83
    .line 84
    .line 85
    iput-object v1, p0, LN4/a;->z:LN4/i$b;

    .line 86
    .line 87
    :cond_5
    invoke-virtual {p0}, LN4/a;->i()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_a

    .line 92
    .line 93
    iget-object v0, p1, LN4/m$g;->a:LN4/m$f;

    .line 94
    .line 95
    iget-object v0, v0, LN4/m$f;->e:LN4/k;

    .line 96
    .line 97
    if-eqz v0, :cond_a

    .line 98
    .line 99
    iget-boolean v0, v0, LN4/k;->b:Z

    .line 100
    .line 101
    if-eqz v0, :cond_a

    .line 102
    .line 103
    invoke-virtual {p1}, LN4/m$g;->c()LN4/i;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v2, p1, LN4/m$g;->b:Ljava/lang/String;

    .line 108
    .line 109
    new-instance v3, Landroid/os/Bundle;

    .line 110
    .line 111
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 112
    .line 113
    .line 114
    iget-object v4, p0, LN4/a;->h:Landroid/content/Context;

    .line 115
    .line 116
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    const-string v5, "clientPackageName"

    .line 121
    .line 122
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    new-instance v4, LN4/i$f;

    .line 126
    .line 127
    invoke-direct {v4, v3}, LN4/i$f;-><init>(Landroid/os/Bundle;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v2, v4}, LN4/i;->a(Ljava/lang/String;LN4/i$f;)LN4/i$b;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    if-eqz v6, :cond_9

    .line 135
    .line 136
    iget-object p2, p0, LN4/a;->h:Landroid/content/Context;

    .line 137
    .line 138
    invoke-virtual {p2}, Landroid/content/Context;->getMainExecutor()Ljava/util/concurrent/Executor;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object v7, p0, LN4/a;->F:LN4/a$a;

    .line 143
    .line 144
    iget-object v2, v6, LN4/i$b;->a:Ljava/lang/Object;

    .line 145
    .line 146
    monitor-enter v2

    .line 147
    if-eqz p2, :cond_8

    .line 148
    .line 149
    if-eqz v7, :cond_7

    .line 150
    .line 151
    :try_start_0
    iput-object p2, v6, LN4/i$b;->b:Ljava/util/concurrent/Executor;

    .line 152
    .line 153
    iput-object v7, v6, LN4/i$b;->c:LN4/a$a;

    .line 154
    .line 155
    iget-object p2, v6, LN4/i$b;->e:Ljava/util/ArrayList;

    .line 156
    .line 157
    if-eqz p2, :cond_6

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    if-nez p2, :cond_6

    .line 164
    .line 165
    iget-object v8, v6, LN4/i$b;->d:LN4/g;

    .line 166
    .line 167
    iget-object v9, v6, LN4/i$b;->e:Ljava/util/ArrayList;

    .line 168
    .line 169
    iput-object v1, v6, LN4/i$b;->d:LN4/g;

    .line 170
    .line 171
    iput-object v1, v6, LN4/i$b;->e:Ljava/util/ArrayList;

    .line 172
    .line 173
    iget-object p2, v6, LN4/i$b;->b:Ljava/util/concurrent/Executor;

    .line 174
    .line 175
    new-instance v5, LJ4/h2;

    .line 176
    .line 177
    const/4 v10, 0x1

    .line 178
    invoke-direct/range {v5 .. v10}, LJ4/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p2, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :catchall_0
    move-exception v0

    .line 186
    move-object p0, v0

    .line 187
    goto :goto_3

    .line 188
    :cond_6
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    iput-object p1, p0, LN4/a;->y:LN4/m$g;

    .line 190
    .line 191
    iput-object v6, p0, LN4/a;->z:LN4/i$b;

    .line 192
    .line 193
    invoke-virtual {v6}, LN4/i$e;->e()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_7
    :try_start_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 198
    .line 199
    const-string p1, "Listener shouldn\'t be null"

    .line 200
    .line 201
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 206
    .line 207
    const-string p1, "Executor shouldn\'t be null"

    .line 208
    .line 209
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p0

    .line 213
    :goto_3
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 214
    throw p0

    .line 215
    :cond_9
    invoke-virtual {p1}, LN4/m$g;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    :cond_a
    invoke-virtual {p1}, LN4/m$g;->c()LN4/i;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    iget-object v2, p1, LN4/m$g;->b:Ljava/lang/String;

    .line 223
    .line 224
    new-instance v3, Landroid/os/Bundle;

    .line 225
    .line 226
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 227
    .line 228
    .line 229
    iget-object v4, p0, LN4/a;->h:Landroid/content/Context;

    .line 230
    .line 231
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    const-string v5, "clientPackageName"

    .line 236
    .line 237
    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    new-instance v4, LN4/i$f;

    .line 241
    .line 242
    invoke-direct {v4, v3}, LN4/i$f;-><init>(Landroid/os/Bundle;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v2, v4}, LN4/i;->c(Ljava/lang/String;LN4/i$f;)LN4/i$e;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    if-eqz v8, :cond_b

    .line 250
    .line 251
    invoke-virtual {v8}, LN4/i$e;->e()V

    .line 252
    .line 253
    .line 254
    :cond_b
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 255
    .line 256
    if-nez v0, :cond_c

    .line 257
    .line 258
    iput-object p1, p0, LN4/a;->d:LN4/m$g;

    .line 259
    .line 260
    iput-object v8, p0, LN4/a;->e:LN4/i$e;

    .line 261
    .line 262
    iget-object p0, p0, LN4/a;->a:LN4/a$b;

    .line 263
    .line 264
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 265
    .line 266
    .line 267
    new-instance v0, LN4/a$i;

    .line 268
    .line 269
    move/from16 v10, p3

    .line 270
    .line 271
    invoke-direct {v0, v1, p1, v10}, LN4/a$i;-><init>(LN4/m$g;LN4/m$g;Z)V

    .line 272
    .line 273
    .line 274
    const/16 p1, 0x106

    .line 275
    .line 276
    invoke-virtual {p0, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    iput p2, p0, Landroid/os/Message;->arg1:I

    .line 281
    .line 282
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :cond_c
    move/from16 v10, p3

    .line 287
    .line 288
    const/4 v11, 0x0

    .line 289
    const/4 v12, 0x0

    .line 290
    move-object v6, p0

    .line 291
    move-object v5, p0

    .line 292
    move-object v7, p1

    .line 293
    move v9, p2

    .line 294
    invoke-virtual/range {v5 .. v12}, LN4/a;->k(LN4/a;LN4/m$g;LN4/i$e;IZLN4/m$g;Ljava/util/ArrayList;)V

    .line 295
    .line 296
    .line 297
    return-void
.end method

.method public final n()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LN4/l$a;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, LN4/a;->u:LN4/p;

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    iput-wide v3, v2, LN4/p;->c:J

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    iput-boolean v5, v2, LN4/p;->e:Z

    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v6

    .line 21
    iput-wide v6, v2, LN4/p;->d:J

    .line 22
    .line 23
    iget-object v6, v2, LN4/p;->a:Landroid/os/Handler;

    .line 24
    .line 25
    iget-object v2, v2, LN4/p;->b:LCf/h;

    .line 26
    .line 27
    invoke-virtual {v6, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, LN4/a;->i:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    move v7, v5

    .line 37
    move v8, v7

    .line 38
    :goto_0
    add-int/lit8 v6, v6, -0x1

    .line 39
    .line 40
    if-ltz v6, :cond_d

    .line 41
    .line 42
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    check-cast v9, Ljava/lang/ref/WeakReference;

    .line 47
    .line 48
    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    check-cast v9, LN4/m;

    .line 53
    .line 54
    if-nez v9, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_0
    move-object/from16 v19, v1

    .line 60
    .line 61
    move-object/from16 v20, v2

    .line 62
    .line 63
    move-wide/from16 v16, v3

    .line 64
    .line 65
    move/from16 v18, v6

    .line 66
    .line 67
    goto/16 :goto_6

    .line 68
    .line 69
    :cond_1
    iget-object v9, v9, LN4/m;->b:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    add-int/2addr v7, v10

    .line 76
    move v11, v5

    .line 77
    :goto_1
    if-ge v11, v10, :cond_0

    .line 78
    .line 79
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    check-cast v12, LN4/m$b;

    .line 84
    .line 85
    iget-object v13, v12, LN4/m$b;->c:LN4/l;

    .line 86
    .line 87
    if-eqz v13, :cond_c

    .line 88
    .line 89
    invoke-virtual {v13}, LN4/l;->c()Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v13

    .line 93
    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v14

    .line 97
    if-nez v14, :cond_5

    .line 98
    .line 99
    invoke-interface {v13}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    :cond_2
    :goto_2
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v14

    .line 107
    if-eqz v14, :cond_5

    .line 108
    .line 109
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    check-cast v14, Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v14, :cond_4

    .line 116
    .line 117
    iget-object v15, v1, LN4/l$a;->a:Ljava/util/ArrayList;

    .line 118
    .line 119
    if-nez v15, :cond_3

    .line 120
    .line 121
    new-instance v15, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object v15, v1, LN4/l$a;->a:Ljava/util/ArrayList;

    .line 127
    .line 128
    :cond_3
    iget-object v15, v1, LN4/l$a;->a:Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v15

    .line 134
    if-nez v15, :cond_2

    .line 135
    .line 136
    iget-object v15, v1, LN4/l$a;->a:Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 143
    .line 144
    const-string v1, "category must not be null"

    .line 145
    .line 146
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v0

    .line 150
    :cond_5
    iget v13, v12, LN4/m$b;->d:I

    .line 151
    .line 152
    const/4 v14, 0x1

    .line 153
    and-int/2addr v13, v14

    .line 154
    if-eqz v13, :cond_6

    .line 155
    .line 156
    move v13, v14

    .line 157
    goto :goto_3

    .line 158
    :cond_6
    move v13, v5

    .line 159
    :goto_3
    iget-object v15, v0, LN4/a;->u:LN4/p;

    .line 160
    .line 161
    move-wide/from16 v16, v3

    .line 162
    .line 163
    iget-wide v3, v12, LN4/m$b;->e:J

    .line 164
    .line 165
    if-nez v13, :cond_7

    .line 166
    .line 167
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    move/from16 v18, v6

    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_7
    move/from16 v18, v6

    .line 174
    .line 175
    iget-wide v5, v15, LN4/p;->d:J

    .line 176
    .line 177
    sub-long v19, v5, v3

    .line 178
    .line 179
    const-wide/16 v21, 0x7530

    .line 180
    .line 181
    cmp-long v19, v19, v21

    .line 182
    .line 183
    if-ltz v19, :cond_8

    .line 184
    .line 185
    :goto_4
    move-object/from16 v19, v1

    .line 186
    .line 187
    move-object/from16 v20, v2

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_8
    move-object/from16 v19, v1

    .line 191
    .line 192
    move-object/from16 v20, v2

    .line 193
    .line 194
    iget-wide v1, v15, LN4/p;->c:J

    .line 195
    .line 196
    add-long v3, v3, v21

    .line 197
    .line 198
    sub-long/2addr v3, v5

    .line 199
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 200
    .line 201
    .line 202
    move-result-wide v1

    .line 203
    iput-wide v1, v15, LN4/p;->c:J

    .line 204
    .line 205
    iput-boolean v14, v15, LN4/p;->e:Z

    .line 206
    .line 207
    :goto_5
    if-eqz v13, :cond_9

    .line 208
    .line 209
    move v8, v14

    .line 210
    :cond_9
    iget v1, v12, LN4/m$b;->d:I

    .line 211
    .line 212
    and-int/lit8 v2, v1, 0x4

    .line 213
    .line 214
    if-eqz v2, :cond_a

    .line 215
    .line 216
    iget-boolean v2, v0, LN4/a;->q:Z

    .line 217
    .line 218
    if-nez v2, :cond_a

    .line 219
    .line 220
    move v8, v14

    .line 221
    :cond_a
    and-int/lit8 v1, v1, 0x8

    .line 222
    .line 223
    if-eqz v1, :cond_b

    .line 224
    .line 225
    move v8, v14

    .line 226
    :cond_b
    add-int/lit8 v11, v11, 0x1

    .line 227
    .line 228
    move-wide/from16 v3, v16

    .line 229
    .line 230
    move/from16 v6, v18

    .line 231
    .line 232
    move-object/from16 v1, v19

    .line 233
    .line 234
    move-object/from16 v2, v20

    .line 235
    .line 236
    const/4 v5, 0x0

    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 240
    .line 241
    const-string v1, "selector must not be null"

    .line 242
    .line 243
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v0

    .line 247
    :goto_6
    move-wide/from16 v3, v16

    .line 248
    .line 249
    move/from16 v6, v18

    .line 250
    .line 251
    move-object/from16 v1, v19

    .line 252
    .line 253
    move-object/from16 v2, v20

    .line 254
    .line 255
    const/4 v5, 0x0

    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :cond_d
    move-object/from16 v19, v1

    .line 259
    .line 260
    move-wide/from16 v16, v3

    .line 261
    .line 262
    iget-object v1, v0, LN4/a;->u:LN4/p;

    .line 263
    .line 264
    iget-boolean v2, v1, LN4/p;->e:Z

    .line 265
    .line 266
    if-eqz v2, :cond_e

    .line 267
    .line 268
    iget-wide v2, v1, LN4/p;->c:J

    .line 269
    .line 270
    cmp-long v4, v2, v16

    .line 271
    .line 272
    if-lez v4, :cond_e

    .line 273
    .line 274
    iget-object v4, v1, LN4/p;->a:Landroid/os/Handler;

    .line 275
    .line 276
    iget-object v5, v1, LN4/p;->b:LCf/h;

    .line 277
    .line 278
    invoke-virtual {v4, v5, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 279
    .line 280
    .line 281
    :cond_e
    iget-boolean v1, v1, LN4/p;->e:Z

    .line 282
    .line 283
    iput v7, v0, LN4/a;->C:I

    .line 284
    .line 285
    if-eqz v8, :cond_f

    .line 286
    .line 287
    invoke-virtual/range {v19 .. v19}, LN4/l$a;->a()LN4/l;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    goto :goto_7

    .line 292
    :cond_f
    sget-object v2, LN4/l;->c:LN4/l;

    .line 293
    .line 294
    :goto_7
    invoke-virtual/range {v19 .. v19}, LN4/l$a;->a()LN4/l;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    invoke-virtual {v0}, LN4/a;->i()Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    const/4 v5, 0x0

    .line 303
    if-nez v4, :cond_10

    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_10
    iget-object v4, v0, LN4/a;->B:LN4/h;

    .line 307
    .line 308
    if-eqz v4, :cond_11

    .line 309
    .line 310
    invoke-virtual {v4}, LN4/h;->a()V

    .line 311
    .line 312
    .line 313
    iget-object v4, v4, LN4/h;->b:LN4/l;

    .line 314
    .line 315
    invoke-virtual {v4, v3}, LN4/l;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v4

    .line 319
    if-eqz v4, :cond_11

    .line 320
    .line 321
    iget-object v4, v0, LN4/a;->B:LN4/h;

    .line 322
    .line 323
    invoke-virtual {v4}, LN4/h;->b()Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-ne v4, v1, :cond_11

    .line 328
    .line 329
    goto :goto_9

    .line 330
    :cond_11
    invoke-virtual {v3}, LN4/l;->d()Z

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    if-eqz v4, :cond_13

    .line 335
    .line 336
    if-nez v1, :cond_13

    .line 337
    .line 338
    iget-object v3, v0, LN4/a;->B:LN4/h;

    .line 339
    .line 340
    if-nez v3, :cond_12

    .line 341
    .line 342
    goto :goto_9

    .line 343
    :cond_12
    iput-object v5, v0, LN4/a;->B:LN4/h;

    .line 344
    .line 345
    goto :goto_8

    .line 346
    :cond_13
    new-instance v4, LN4/h;

    .line 347
    .line 348
    invoke-direct {v4, v3, v1}, LN4/h;-><init>(LN4/l;Z)V

    .line 349
    .line 350
    .line 351
    iput-object v4, v0, LN4/a;->B:LN4/h;

    .line 352
    .line 353
    :goto_8
    iget-object v3, v0, LN4/a;->s:LN4/e;

    .line 354
    .line 355
    iget-object v4, v0, LN4/a;->B:LN4/h;

    .line 356
    .line 357
    invoke-virtual {v3, v4}, LN4/i;->g(LN4/h;)V

    .line 358
    .line 359
    .line 360
    :goto_9
    iget-object v3, v0, LN4/a;->A:LN4/h;

    .line 361
    .line 362
    if-eqz v3, :cond_14

    .line 363
    .line 364
    invoke-virtual {v3}, LN4/h;->a()V

    .line 365
    .line 366
    .line 367
    iget-object v3, v3, LN4/h;->b:LN4/l;

    .line 368
    .line 369
    invoke-virtual {v3, v2}, LN4/l;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    if-eqz v3, :cond_14

    .line 374
    .line 375
    iget-object v3, v0, LN4/a;->A:LN4/h;

    .line 376
    .line 377
    invoke-virtual {v3}, LN4/h;->b()Z

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    if-ne v3, v1, :cond_14

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_14
    invoke-virtual {v2}, LN4/l;->d()Z

    .line 385
    .line 386
    .line 387
    move-result v3

    .line 388
    if-eqz v3, :cond_16

    .line 389
    .line 390
    if-nez v1, :cond_16

    .line 391
    .line 392
    iget-object v1, v0, LN4/a;->A:LN4/h;

    .line 393
    .line 394
    if-nez v1, :cond_15

    .line 395
    .line 396
    goto :goto_c

    .line 397
    :cond_15
    iput-object v5, v0, LN4/a;->A:LN4/h;

    .line 398
    .line 399
    goto :goto_a

    .line 400
    :cond_16
    new-instance v3, LN4/h;

    .line 401
    .line 402
    invoke-direct {v3, v2, v1}, LN4/h;-><init>(LN4/l;Z)V

    .line 403
    .line 404
    .line 405
    iput-object v3, v0, LN4/a;->A:LN4/h;

    .line 406
    .line 407
    :goto_a
    iget-object v1, v0, LN4/a;->m:Ljava/util/ArrayList;

    .line 408
    .line 409
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    :goto_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    if-eqz v2, :cond_18

    .line 418
    .line 419
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    check-cast v2, LN4/m$f;

    .line 424
    .line 425
    iget-object v2, v2, LN4/m$f;->a:LN4/i;

    .line 426
    .line 427
    iget-object v3, v0, LN4/a;->s:LN4/e;

    .line 428
    .line 429
    if-ne v2, v3, :cond_17

    .line 430
    .line 431
    goto :goto_b

    .line 432
    :cond_17
    iget-object v3, v0, LN4/a;->A:LN4/h;

    .line 433
    .line 434
    invoke-virtual {v2, v3}, LN4/i;->g(LN4/h;)V

    .line 435
    .line 436
    .line 437
    goto :goto_b

    .line 438
    :cond_18
    :goto_c
    return-void
.end method

.method public final o()V
    .locals 19
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LN4/a;->d:LN4/m$g;

    .line 4
    .line 5
    if-eqz v1, :cond_c

    .line 6
    .line 7
    iget v2, v1, LN4/m$g;->p:I

    .line 8
    .line 9
    iget-object v3, v0, LN4/a;->o:LN4/x;

    .line 10
    .line 11
    iput v2, v3, LN4/x;->a:I

    .line 12
    .line 13
    iget v2, v1, LN4/m$g;->q:I

    .line 14
    .line 15
    iput v2, v3, LN4/x;->b:I

    .line 16
    .line 17
    invoke-virtual {v1}, LN4/m$g;->e()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-static {}, LN4/m;->h()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    move v1, v4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v1, v1, LN4/m$g;->o:I

    .line 33
    .line 34
    :goto_0
    iput v1, v3, LN4/x;->c:I

    .line 35
    .line 36
    iget-object v1, v0, LN4/a;->d:LN4/m$g;

    .line 37
    .line 38
    iget v1, v1, LN4/m$g;->m:I

    .line 39
    .line 40
    iput v1, v3, LN4/x;->d:I

    .line 41
    .line 42
    invoke-virtual {v0}, LN4/a;->i()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x0

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-object v1, v0, LN4/a;->d:LN4/m$g;

    .line 50
    .line 51
    invoke-virtual {v1}, LN4/m$g;->c()LN4/i;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v5, v0, LN4/a;->s:LN4/e;

    .line 56
    .line 57
    if-ne v1, v5, :cond_3

    .line 58
    .line 59
    iget-object v1, v0, LN4/a;->e:LN4/i$e;

    .line 60
    .line 61
    sget v5, LN4/e;->V:I

    .line 62
    .line 63
    instance-of v5, v1, LN4/e$d;

    .line 64
    .line 65
    if-nez v5, :cond_1

    .line 66
    .line 67
    :goto_1
    move-object v1, v2

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    check-cast v1, LN4/e$d;

    .line 70
    .line 71
    iget-object v1, v1, LN4/e$d;->g:Landroid/media/MediaRouter2$RoutingController;

    .line 72
    .line 73
    if-nez v1, :cond_2

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {v1}, Landroid/media/MediaRouter2$RoutingController;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :goto_2
    iput-object v1, v3, LN4/x;->e:Ljava/lang/String;

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    iput-object v2, v3, LN4/x;->e:Ljava/lang/String;

    .line 84
    .line 85
    :goto_3
    iget-object v1, v0, LN4/a;->n:Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-nez v5, :cond_b

    .line 96
    .line 97
    iget-object v7, v0, LN4/a;->D:LN4/a$c;

    .line 98
    .line 99
    if-eqz v7, :cond_d

    .line 100
    .line 101
    iget-object v1, v0, LN4/a;->d:LN4/m$g;

    .line 102
    .line 103
    iget-object v2, v0, LN4/a;->w:LN4/m$g;

    .line 104
    .line 105
    if-eqz v2, :cond_a

    .line 106
    .line 107
    if-eq v1, v2, :cond_9

    .line 108
    .line 109
    iget-object v0, v0, LN4/a;->x:LN4/m$g;

    .line 110
    .line 111
    if-ne v1, v0, :cond_4

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    iget v0, v3, LN4/x;->c:I

    .line 115
    .line 116
    const/4 v1, 0x1

    .line 117
    if-ne v0, v1, :cond_5

    .line 118
    .line 119
    const/4 v4, 0x2

    .line 120
    :cond_5
    move v8, v4

    .line 121
    iget v9, v3, LN4/x;->b:I

    .line 122
    .line 123
    iget v10, v3, LN4/x;->a:I

    .line 124
    .line 125
    iget-object v11, v3, LN4/x;->e:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v0, v7, LN4/a$c;->a:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 128
    .line 129
    if-eqz v0, :cond_d

    .line 130
    .line 131
    iget-object v13, v7, LN4/a$c;->b:LN4/d;

    .line 132
    .line 133
    if-eqz v13, :cond_7

    .line 134
    .line 135
    if-nez v8, :cond_7

    .line 136
    .line 137
    if-nez v9, :cond_7

    .line 138
    .line 139
    iput v10, v13, Lw3/d;->d:I

    .line 140
    .line 141
    iget-object v0, v13, Lw3/d;->e:LK4/E;

    .line 142
    .line 143
    if-nez v0, :cond_6

    .line 144
    .line 145
    new-instance v12, LK4/E;

    .line 146
    .line 147
    iget v0, v13, Lw3/d;->d:I

    .line 148
    .line 149
    iget v15, v13, Lw3/d;->b:I

    .line 150
    .line 151
    iget-object v1, v13, Lw3/d;->c:Ljava/lang/String;

    .line 152
    .line 153
    iget v14, v13, Lw3/d;->a:I

    .line 154
    .line 155
    const/16 v18, 0x1

    .line 156
    .line 157
    move/from16 v16, v0

    .line 158
    .line 159
    move-object/from16 v17, v1

    .line 160
    .line 161
    invoke-direct/range {v12 .. v18}, LK4/E;-><init>(Ljava/lang/Object;IIILjava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    iput-object v12, v13, Lw3/d;->e:LK4/E;

    .line 165
    .line 166
    :cond_6
    iget-object v0, v13, Lw3/d;->e:LK4/E;

    .line 167
    .line 168
    invoke-static {v0, v10}, Lw3/d$a;->a(Landroid/media/VolumeProvider;I)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_7
    new-instance v6, LN4/d;

    .line 173
    .line 174
    invoke-direct/range {v6 .. v11}, LN4/d;-><init>(LN4/a$c;IIILjava/lang/String;)V

    .line 175
    .line 176
    .line 177
    iput-object v6, v7, LN4/a$c;->b:LN4/d;

    .line 178
    .line 179
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    iget-object v1, v6, Lw3/d;->e:LK4/E;

    .line 185
    .line 186
    if-nez v1, :cond_8

    .line 187
    .line 188
    move v10, v8

    .line 189
    new-instance v8, LK4/E;

    .line 190
    .line 191
    iget v12, v6, Lw3/d;->d:I

    .line 192
    .line 193
    const/4 v14, 0x1

    .line 194
    move-object v13, v11

    .line 195
    move v11, v9

    .line 196
    move-object v9, v6

    .line 197
    invoke-direct/range {v8 .. v14}, LK4/E;-><init>(Ljava/lang/Object;IIILjava/lang/String;I)V

    .line 198
    .line 199
    .line 200
    iput-object v8, v6, Lw3/d;->e:LK4/E;

    .line 201
    .line 202
    :cond_8
    iget-object v1, v6, Lw3/d;->e:LK4/E;

    .line 203
    .line 204
    iget-object v0, v0, Landroid/support/v4/media/session/MediaSessionCompat$c;->a:Landroid/media/session/MediaSession;

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackToRemote(Landroid/media/VolumeProvider;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_9
    :goto_4
    invoke-virtual {v7}, LN4/a$c;->a()V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 215
    .line 216
    const-string v1, "There is no default route.  The media router has not yet been fully initialized."

    .line 217
    .line 218
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw v0

    .line 222
    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    check-cast v0, LN4/a$f;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    throw v2

    .line 232
    :cond_c
    iget-object v0, v0, LN4/a;->D:LN4/a$c;

    .line 233
    .line 234
    if-eqz v0, :cond_d

    .line 235
    .line 236
    invoke-virtual {v0}, LN4/a$c;->a()V

    .line 237
    .line 238
    .line 239
    :cond_d
    return-void
.end method

.method public final p(LN4/m$f;LN4/k;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, LN4/m$f;->e:LN4/k;

    .line 8
    .line 9
    if-eq v3, v2, :cond_14

    .line 10
    .line 11
    iput-object v2, v1, LN4/m$f;->e:LN4/k;

    .line 12
    .line 13
    iget-object v3, v0, LN4/a;->j:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v4, v1, LN4/m$f;->b:Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    iget-object v7, v0, LN4/a;->a:LN4/a$b;

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    iget-object v8, v2, LN4/k;->a:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v9

    .line 28
    move v10, v5

    .line 29
    :goto_0
    if-ge v10, v9, :cond_3

    .line 30
    .line 31
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v11

    .line 35
    check-cast v11, LN4/g;

    .line 36
    .line 37
    if-eqz v11, :cond_1

    .line 38
    .line 39
    invoke-virtual {v11}, LN4/g;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v11

    .line 43
    if-nez v11, :cond_0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    add-int/lit8 v10, v10, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    :goto_1
    iget-object v9, v0, LN4/a;->t:LN4/t$a;

    .line 50
    .line 51
    iget-object v9, v9, LN4/i;->g:LN4/k;

    .line 52
    .line 53
    if-ne v2, v9, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v16, 0x1

    .line 57
    .line 58
    goto/16 :goto_c

    .line 59
    .line 60
    :cond_3
    :goto_2
    new-instance v2, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v9, Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    move v10, v5

    .line 75
    move v11, v10

    .line 76
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v12

    .line 80
    if-eqz v12, :cond_d

    .line 81
    .line 82
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v12

    .line 86
    check-cast v12, LN4/g;

    .line 87
    .line 88
    if-eqz v12, :cond_4

    .line 89
    .line 90
    invoke-virtual {v12}, LN4/g;->e()Z

    .line 91
    .line 92
    .line 93
    move-result v14

    .line 94
    if-nez v14, :cond_5

    .line 95
    .line 96
    :cond_4
    move-object/from16 v17, v8

    .line 97
    .line 98
    const/16 v16, 0x1

    .line 99
    .line 100
    goto/16 :goto_9

    .line 101
    .line 102
    :cond_5
    invoke-virtual {v12}, LN4/g;->d()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 107
    .line 108
    .line 109
    move-result v15

    .line 110
    move v6, v5

    .line 111
    const/16 v16, 0x1

    .line 112
    .line 113
    :goto_4
    if-ge v6, v15, :cond_7

    .line 114
    .line 115
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v17

    .line 119
    move-object/from16 v13, v17

    .line 120
    .line 121
    check-cast v13, LN4/m$g;

    .line 122
    .line 123
    iget-object v13, v13, LN4/m$g;->b:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    if-eqz v13, :cond_6

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_7
    const/4 v6, -0x1

    .line 136
    :goto_5
    if-gez v6, :cond_9

    .line 137
    .line 138
    invoke-virtual {v0, v1, v14}, LN4/a;->b(LN4/m$f;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    new-instance v13, LN4/m$g;

    .line 143
    .line 144
    const-string v15, "isSystemRoute"

    .line 145
    .line 146
    move-object/from16 v17, v8

    .line 147
    .line 148
    iget-object v8, v12, LN4/g;->a:Landroid/os/Bundle;

    .line 149
    .line 150
    invoke-virtual {v8, v15, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    invoke-direct {v13, v1, v14, v6, v8}, LN4/m$g;-><init>(LN4/m$f;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 155
    .line 156
    .line 157
    add-int/lit8 v6, v10, 0x1

    .line 158
    .line 159
    invoke-virtual {v4, v10, v13}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    invoke-virtual {v12}, LN4/g;->c()Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-nez v8, :cond_8

    .line 174
    .line 175
    new-instance v8, Lw2/b;

    .line 176
    .line 177
    invoke-direct {v8, v13, v12}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_8
    invoke-virtual {v13, v12}, LN4/m$g;->i(LN4/g;)I

    .line 185
    .line 186
    .line 187
    const/16 v8, 0x101

    .line 188
    .line 189
    invoke-virtual {v7, v8, v13}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :goto_6
    move v10, v6

    .line 193
    goto :goto_8

    .line 194
    :cond_9
    move-object/from16 v17, v8

    .line 195
    .line 196
    if-ge v6, v10, :cond_a

    .line 197
    .line 198
    invoke-virtual {v12}, LN4/g;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_a
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    check-cast v8, LN4/m$g;

    .line 207
    .line 208
    add-int/lit8 v13, v10, 0x1

    .line 209
    .line 210
    invoke-static {v4, v6, v10}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v12}, LN4/g;->c()Ljava/util/ArrayList;

    .line 214
    .line 215
    .line 216
    move-result-object v6

    .line 217
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-nez v6, :cond_b

    .line 222
    .line 223
    new-instance v6, Lw2/b;

    .line 224
    .line 225
    invoke-direct {v6, v8, v12}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_b
    invoke-virtual {v0, v8, v12}, LN4/a;->q(LN4/m$g;LN4/g;)I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_c

    .line 237
    .line 238
    iget-object v6, v0, LN4/a;->d:LN4/m$g;

    .line 239
    .line 240
    if-ne v8, v6, :cond_c

    .line 241
    .line 242
    move v10, v13

    .line 243
    move/from16 v11, v16

    .line 244
    .line 245
    goto :goto_8

    .line 246
    :cond_c
    :goto_7
    move v10, v13

    .line 247
    :goto_8
    move-object/from16 v8, v17

    .line 248
    .line 249
    goto/16 :goto_3

    .line 250
    .line 251
    :goto_9
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    goto :goto_8

    .line 255
    :cond_d
    const/16 v16, 0x1

    .line 256
    .line 257
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_e

    .line 266
    .line 267
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    check-cast v5, Lw2/b;

    .line 272
    .line 273
    iget-object v6, v5, Lw2/b;->a:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v6, LN4/m$g;

    .line 276
    .line 277
    iget-object v5, v5, Lw2/b;->b:Ljava/lang/Object;

    .line 278
    .line 279
    check-cast v5, LN4/g;

    .line 280
    .line 281
    invoke-virtual {v6, v5}, LN4/m$g;->i(LN4/g;)I

    .line 282
    .line 283
    .line 284
    const/16 v8, 0x101

    .line 285
    .line 286
    invoke-virtual {v7, v8, v6}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_e
    invoke-virtual {v9}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    move v5, v11

    .line 295
    :cond_f
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    if-eqz v6, :cond_10

    .line 300
    .line 301
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    check-cast v6, Lw2/b;

    .line 306
    .line 307
    iget-object v8, v6, Lw2/b;->a:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v8, LN4/m$g;

    .line 310
    .line 311
    iget-object v6, v6, Lw2/b;->b:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v6, LN4/g;

    .line 314
    .line 315
    invoke-virtual {v0, v8, v6}, LN4/a;->q(LN4/m$g;LN4/g;)I

    .line 316
    .line 317
    .line 318
    move-result v6

    .line 319
    if-eqz v6, :cond_f

    .line 320
    .line 321
    iget-object v6, v0, LN4/a;->d:LN4/m$g;

    .line 322
    .line 323
    if-ne v8, v6, :cond_f

    .line 324
    .line 325
    move/from16 v5, v16

    .line 326
    .line 327
    goto :goto_b

    .line 328
    :cond_10
    move v2, v5

    .line 329
    move v5, v10

    .line 330
    goto :goto_e

    .line 331
    :goto_c
    if-eqz v2, :cond_11

    .line 332
    .line 333
    invoke-virtual {v2}, LN4/k;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    goto :goto_d

    .line 337
    :cond_11
    iget-object v2, v1, LN4/m$f;->d:LN4/i$d;

    .line 338
    .line 339
    iget-object v2, v2, LN4/i$d;->a:Landroid/content/ComponentName;

    .line 340
    .line 341
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    :goto_d
    move v2, v5

    .line 345
    :goto_e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    add-int/lit8 v6, v6, -0x1

    .line 350
    .line 351
    :goto_f
    if-lt v6, v5, :cond_12

    .line 352
    .line 353
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v8

    .line 357
    check-cast v8, LN4/m$g;

    .line 358
    .line 359
    const/4 v9, 0x0

    .line 360
    invoke-virtual {v8, v9}, LN4/m$g;->i(LN4/g;)I

    .line 361
    .line 362
    .line 363
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    add-int/lit8 v6, v6, -0x1

    .line 367
    .line 368
    goto :goto_f

    .line 369
    :cond_12
    invoke-virtual {v0, v2}, LN4/a;->r(Z)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    add-int/lit8 v0, v0, -0x1

    .line 377
    .line 378
    :goto_10
    if-lt v0, v5, :cond_13

    .line 379
    .line 380
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    check-cast v2, LN4/m$g;

    .line 385
    .line 386
    const/16 v3, 0x102

    .line 387
    .line 388
    invoke-virtual {v7, v3, v2}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    add-int/lit8 v0, v0, -0x1

    .line 392
    .line 393
    goto :goto_10

    .line 394
    :cond_13
    const/16 v0, 0x203

    .line 395
    .line 396
    invoke-virtual {v7, v0, v1}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    :cond_14
    return-void
.end method

.method public final q(LN4/m$g;LN4/g;)I
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, LN4/m$g;->i(LN4/g;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    and-int/lit8 v0, p2, 0x1

    .line 8
    .line 9
    iget-object p0, p0, LN4/a;->a:LN4/a$b;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x103

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x104

    .line 23
    .line 24
    invoke-virtual {p0, v0, p1}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    and-int/lit8 v0, p2, 0x4

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/16 v0, 0x105

    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return p2
.end method

.method public final r(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, LN4/a;->w:LN4/m$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LN4/m$g;->f()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LN4/a;->w:LN4/m$g;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LN4/a;->w:LN4/m$g;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LN4/a;->w:LN4/m$g;

    .line 20
    .line 21
    iget-object v2, p0, LN4/a;->j:Ljava/util/ArrayList;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, LN4/m$g;

    .line 40
    .line 41
    invoke-virtual {v3}, LN4/m$g;->c()LN4/i;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-object v5, p0, LN4/a;->t:LN4/t$a;

    .line 46
    .line 47
    if-ne v4, v5, :cond_1

    .line 48
    .line 49
    iget-object v4, v3, LN4/m$g;->b:Ljava/lang/String;

    .line 50
    .line 51
    const-string v5, "DEFAULT_ROUTE"

    .line 52
    .line 53
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    invoke-virtual {v3}, LN4/m$g;->f()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_1

    .line 64
    .line 65
    iput-object v3, p0, LN4/a;->w:LN4/m$g;

    .line 66
    .line 67
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    :cond_2
    iget-object v0, p0, LN4/a;->x:LN4/m$g;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, LN4/m$g;->f()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_3

    .line 79
    .line 80
    iget-object v0, p0, LN4/a;->x:LN4/m$g;

    .line 81
    .line 82
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    iput-object v1, p0, LN4/a;->x:LN4/m$g;

    .line 86
    .line 87
    :cond_3
    iget-object v0, p0, LN4/a;->x:LN4/m$g;

    .line 88
    .line 89
    if-nez v0, :cond_5

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, LN4/m$g;

    .line 106
    .line 107
    invoke-virtual {v1}, LN4/m$g;->c()LN4/i;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    iget-object v3, p0, LN4/a;->t:LN4/t$a;

    .line 112
    .line 113
    if-ne v2, v3, :cond_4

    .line 114
    .line 115
    const-string v2, "android.media.intent.category.LIVE_AUDIO"

    .line 116
    .line 117
    invoke-virtual {v1, v2}, LN4/m$g;->m(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    const-string v2, "android.media.intent.category.LIVE_VIDEO"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, LN4/m$g;->m(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-nez v2, :cond_4

    .line 130
    .line 131
    invoke-virtual {v1}, LN4/m$g;->f()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_4

    .line 136
    .line 137
    iput-object v1, p0, LN4/a;->x:LN4/m$g;

    .line 138
    .line 139
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    :cond_5
    iget-object v0, p0, LN4/a;->d:LN4/m$g;

    .line 143
    .line 144
    if-eqz v0, :cond_8

    .line 145
    .line 146
    iget-boolean v1, v0, LN4/m$g;->g:Z

    .line 147
    .line 148
    if-nez v1, :cond_6

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_6
    if-eqz p1, :cond_7

    .line 152
    .line 153
    invoke-virtual {p0}, LN4/a;->j()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, LN4/a;->o()V

    .line 157
    .line 158
    .line 159
    :cond_7
    return-void

    .line 160
    :cond_8
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, LN4/a;->c()LN4/m$g;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const/4 v0, 0x0

    .line 168
    const/4 v1, 0x1

    .line 169
    invoke-virtual {p0, p1, v0, v1}, LN4/a;->m(LN4/m$g;IZ)V

    .line 170
    .line 171
    .line 172
    return-void
.end method
