.class public final Lׅ/u10;
.super Lׅ/bt;
.source "_"

# interfaces
.implements Lׅ/t;


# static fields
.field public static D:Z

.field public static final t:Z

.field public static final u:Z

.field public static final v:J

.field public static final w:J

.field public static final z:Landroid/graphics/Bitmap$Config;


# instance fields
.field public final C:Lׅ/j;

.field public H:I

.field public K:Ljava/lang/String;

.field public final O:Lׅ/ul0;

.field public P:Z

.field public X:Lׅ/m22;

.field public final a:Lׅ/vg;

.field public b:Lׅ/x92;

.field public c:Lׅ/ah;

.field public d:Lׅ/bx;

.field public e:J

.field public f:Z

.field public final g:Ljava/lang/StringBuilder;

.field public h:Landroid/net/Uri;

.field public i:Ljava/lang/String;

.field public final j:Lcom/maxmpz/widget/StateBus;

.field public final k:J

.field public l:I

.field public final m:Ljava/lang/String;

.field public final n:Ljava/lang/String;

.field public final o:Lׅ/bf1;

.field public p:Z

.field public final q:Ljava/lang/String;

.field public r:J

.field public s:Z

.field public final x:Landroid/os/Bundle;

.field public final y:Lׅ/v92;

.field public О:Z

.field public Р:Z

.field public final С:Lׅ/e;

.field public о:Landroid/content/Intent;

.field public final р:Ljava/lang/Object;

.field public с:Lׅ/s12;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sput-boolean v1, Lׅ/u10;->t:Z

    .line 13
    .line 14
    const/16 v1, 0x25

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :cond_1
    sput-boolean v2, Lׅ/u10;->u:Z

    .line 20
    .line 21
    const/16 v1, 0x1d

    .line 22
    .line 23
    if-lt v0, v1, :cond_2

    .line 24
    .line 25
    const/16 v1, 0xfa

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/16 v1, 0x15e

    .line 29
    .line 30
    :goto_1
    int-to-long v1, v1

    .line 31
    sput-wide v1, Lׅ/u10;->v:J

    .line 32
    .line 33
    const/16 v1, 0x1a

    .line 34
    .line 35
    if-lt v0, v1, :cond_3

    .line 36
    .line 37
    const/16 v0, 0x64

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    const/16 v0, 0xc8

    .line 41
    .line 42
    :goto_2
    int-to-long v0, v0

    .line 43
    sput-wide v0, Lׅ/u10;->w:J

    .line 44
    .line 45
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 46
    .line 47
    sput-object v0, Lׅ/u10;->z:Landroid/graphics/Bitmap$Config;

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/i;Lcom/maxmpz/widget/StateBus;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/HandlerThread;

    .line 2
    .line 3
    const-string v1, "external api thread"

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-direct {p0, v0, p1}, Lׅ/bt;-><init>(Landroid/os/Looper;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "_"

    .line 20
    .line 21
    iput-object v0, p0, Lׅ/u10;->K:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lׅ/u10;->Р:Z

    .line 25
    .line 26
    new-instance v0, Ljava/lang/Object;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lׅ/u10;->р:Ljava/lang/Object;

    .line 32
    .line 33
    new-instance v0, Lׅ/ul0;

    .line 34
    .line 35
    const/16 v1, 0x8

    .line 36
    .line 37
    invoke-direct {v0, v1}, Lׅ/ul0;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lׅ/u10;->O:Lׅ/ul0;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lׅ/u10;->g:Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lׅ/u10;->k:J

    .line 54
    .line 55
    new-instance v0, Landroid/os/Bundle;

    .line 56
    .line 57
    const/16 v1, 0x19

    .line 58
    .line 59
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lׅ/u10;->x:Landroid/os/Bundle;

    .line 63
    .line 64
    iget-object v0, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const v1, 0x7f080a51

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, p0, Lׅ/u10;->q:Ljava/lang/String;

    .line 78
    .line 79
    const v1, 0x7f080a53

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, p0, Lׅ/u10;->m:Ljava/lang/String;

    .line 87
    .line 88
    const v1, 0x7f080a52

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Lׅ/u10;->n:Ljava/lang/String;

    .line 96
    .line 97
    new-instance v0, Lׅ/v92;

    .line 98
    .line 99
    invoke-direct {v0}, Lׅ/v92;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v0, p0, Lׅ/u10;->y:Lׅ/v92;

    .line 103
    .line 104
    const/16 v1, 0x2bc

    .line 105
    .line 106
    iput v1, v0, Lׅ/v92;->В:I

    .line 107
    .line 108
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 109
    .line 110
    instance-of v0, p1, Landroid/app/Application;

    .line 111
    .line 112
    if-nez v0, :cond_0

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    goto :goto_0

    .line 119
    :cond_0
    move-object v0, p1

    .line 120
    :goto_0
    const-string v1, "RestLibrary"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lׅ/bf1;

    .line 127
    .line 128
    if-eqz v0, :cond_2

    .line 129
    .line 130
    iput-object v0, p0, Lׅ/u10;->o:Lׅ/bf1;

    .line 131
    .line 132
    iput-object p3, p0, Lׅ/u10;->j:Lcom/maxmpz/widget/StateBus;

    .line 133
    .line 134
    const v0, 0x7f0d0308

    .line 135
    .line 136
    .line 137
    invoke-interface {p3, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 138
    .line 139
    .line 140
    move-result p3

    .line 141
    iput-boolean p3, p0, Lׅ/u10;->s:Z

    .line 142
    .line 143
    new-instance p3, Lׅ/j;

    .line 144
    .line 145
    invoke-direct {p3, p2}, Lׅ/j;-><init>(Lׅ/i;)V

    .line 146
    .line 147
    .line 148
    iput-object p3, p0, Lׅ/u10;->C:Lׅ/j;

    .line 149
    .line 150
    new-instance p3, Lׅ/e;

    .line 151
    .line 152
    const/16 v0, 0x9

    .line 153
    .line 154
    invoke-direct {p3, p0, p2, p0, v0}, Lׅ/e;-><init>(Lׅ/t;Lׅ/i;Landroid/os/Handler;I)V

    .line 155
    .line 156
    .line 157
    iput-object p3, p0, Lׅ/u10;->С:Lׅ/e;

    .line 158
    .line 159
    new-instance p2, Lׅ/vg;

    .line 160
    .line 161
    invoke-direct {p2}, Lׅ/vg;-><init>()V

    .line 162
    .line 163
    .line 164
    iput-object p2, p0, Lׅ/u10;->a:Lׅ/vg;

    .line 165
    .line 166
    const/4 p3, 0x3

    .line 167
    iput p3, p2, Lׅ/vg;->A:I

    .line 168
    .line 169
    new-instance p2, Lׅ/x92;

    .line 170
    .line 171
    invoke-direct {p2, p1}, Lׅ/x92;-><init>(Landroid/content/Context;)V

    .line 172
    .line 173
    .line 174
    new-instance p3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;

    .line 175
    .line 176
    invoke-direct {p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;-><init>()V

    .line 177
    .line 178
    .line 179
    iget-object v0, p2, Lׅ/x92;->А:Ljava/util/ArrayList;

    .line 180
    .line 181
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    new-instance p3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;

    .line 185
    .line 186
    invoke-direct {p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4Provider;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    new-instance p3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;

    .line 193
    .line 194
    invoke-direct {p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    new-instance p3, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget2x2Provider;

    .line 201
    .line 202
    invoke-direct {p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget2x2Provider;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    sget-boolean p3, Lׅ/r92;->В:Z

    .line 209
    .line 210
    invoke-static {p1}, Lׅ/my1;->Н(Landroid/content/Context;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_1

    .line 215
    .line 216
    new-instance p1, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;

    .line 217
    .line 218
    invoke-direct {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x4ProviderCover;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    new-instance p1, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;

    .line 225
    .line 226
    invoke-direct {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2ProviderCover;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    :cond_1
    iput-object p2, p0, Lׅ/u10;->b:Lׅ/x92;

    .line 233
    .line 234
    return-void

    .line 235
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 236
    .line 237
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 238
    .line 239
    .line 240
    throw p1
.end method

.method public static К(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V
    .locals 3

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Lׅ/s01;->х(Lׅ/m22;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 11
    .line 12
    const-string v1, "com.maxmpz.audioplayer.TPOS_SYNC"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "api"

    .line 18
    .line 19
    const/16 v2, 0x2bc

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    add-int/lit16 p1, p1, 0x1f4

    .line 25
    .line 26
    div-int/lit16 p1, p1, 0x3e8

    .line 27
    .line 28
    const-string v1, "pos"

    .line 29
    .line 30
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static Х(Lׅ/m22;)Landroid/content/Intent;
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "fm.last.android.metachanged"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "Unknown Artist"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p0, v1, v2}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v3, "artist"

    .line 16
    .line 17
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    const-string v1, "Unknown Album"

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v3, "album"

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    const-string v1, "unknown"

    .line 32
    .line 33
    invoke-virtual {p0, v1, v2}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "track"

    .line 38
    .line 39
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lׅ/m22;->Н()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    int-to-long v1, p0

    .line 47
    const-string p0, "duration"

    .line 48
    .line 49
    invoke-virtual {v0, p0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    const-string p0, "position"

    .line 53
    .line 54
    const-wide/16 v1, 0x0

    .line 55
    .line 56
    invoke-virtual {v0, p0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 57
    .line 58
    .line 59
    return-object v0
.end method


# virtual methods
.method public final A(Lׅ/m22;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/u10;->x:Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Bundle;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p1, Lׅ/m22;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget v2, p0, Lׅ/u10;->H:I

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    or-int/lit8 v1, v1, 0x40

    .line 17
    .line 18
    :cond_0
    const/4 v3, 0x1

    .line 19
    add-int/2addr v2, v3

    .line 20
    iput v2, p0, Lׅ/u10;->H:I

    .line 21
    .line 22
    const-string v2, ""

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {p1, v2, v4}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {p1, v5, v0, v1}, Lׅ/vp0;->e(Lׅ/m22;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/u10;->y:Lׅ/v92;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    iput-object v6, v0, Lׅ/v92;->х:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v6, v0, Lׅ/v92;->A:Ljava/lang/String;

    .line 38
    .line 39
    iput-boolean v4, v0, Lׅ/v92;->Х:Z

    .line 40
    .line 41
    iput v4, v0, Lׅ/v92;->X:I

    .line 42
    .line 43
    iput v4, v0, Lׅ/v92;->x:I

    .line 44
    .line 45
    iput-boolean v3, v0, Lׅ/v92;->B:Z

    .line 46
    .line 47
    iget-object v3, p1, Lׅ/m22;->P:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v3, v0, Lׅ/v92;->А:Ljava/lang/String;

    .line 50
    .line 51
    iget-wide v3, p1, Lׅ/m22;->Х:J

    .line 52
    .line 53
    const-wide/16 v7, 0x3e8

    .line 54
    .line 55
    cmp-long v9, v3, v7

    .line 56
    .line 57
    if-nez v9, :cond_1

    .line 58
    .line 59
    sget-object v3, Lׅ/a20;->b:Lׅ/mt1;

    .line 60
    .line 61
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    move-object v2, v6

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object v2, p1, Lׅ/m22;->р:Ljava/lang/String;

    .line 68
    .line 69
    :cond_2
    :goto_0
    iput-object v2, v0, Lׅ/v92;->A:Ljava/lang/String;

    .line 70
    .line 71
    iput-object v5, v0, Lׅ/v92;->х:Ljava/lang/String;

    .line 72
    .line 73
    iget-boolean v2, p1, Lׅ/m22;->d:Z

    .line 74
    .line 75
    iput-boolean v2, v0, Lׅ/v92;->Х:Z

    .line 76
    .line 77
    iget v2, p1, Lׅ/m22;->x:I

    .line 78
    .line 79
    iput v2, v0, Lׅ/v92;->x:I

    .line 80
    .line 81
    iget p1, p1, Lׅ/m22;->y:I

    .line 82
    .line 83
    iput p1, v0, Lׅ/v92;->X:I

    .line 84
    .line 85
    iput v1, v0, Lׅ/v92;->y:I

    .line 86
    .line 87
    return-void
.end method

.method public final B()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/u10;->р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    iget-boolean v1, p0, Lׅ/u10;->О:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/u10;->р:Ljava/lang/Object;

    .line 9
    .line 10
    const-wide/16 v2, 0x1f4

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    :try_start_2
    monitor-exit v0

    .line 19
    goto :goto_3

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_2

    .line 22
    :goto_1
    monitor-exit v0

    .line 23
    throw v1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    :goto_2
    const-string v1, "ExternalAPI"

    .line 25
    .line 26
    const-string v2, ""

    .line 27
    .line 28
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    :goto_3
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "null cannot be cast to non-null type android.os.HandlerThread"

    .line 40
    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v0, Landroid/os/HandlerThread;

    .line 45
    .line 46
    const-wide/16 v1, 0x3e8

    .line 47
    .line 48
    :try_start_3
    invoke-virtual {v0, v1, v2}, Ljava/lang/Thread;->join(J)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_1

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :catch_1
    move-exception v1

    .line 56
    const-string v2, "ExternalAPI"

    .line 57
    .line 58
    const-string v3, ""

    .line 59
    .line 60
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 61
    .line 62
    .line 63
    :goto_4
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    const-string v0, "ExternalAPI"

    .line 70
    .line 71
    const-string v1, "mExternalAPIThread still alive"

    .line 72
    .line 73
    invoke-static {v0, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method

.method public final H(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V
    .locals 1

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lׅ/u10;->Р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-wide p1, Lׅ/u10;->w:J

    .line 13
    .line 14
    invoke-virtual {p0, v0, p1, p2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final K(ILׅ/m22;)Z
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lׅ/u10;->C:Lׅ/j;

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/j;->В()V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lׅ/p20;->J:Lׅ/mt1;

    .line 11
    .line 12
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    :goto_0
    const/4 v2, 0x1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    iget-object v2, v1, Lׅ/j;->B:Lׅ/i;

    .line 20
    .line 21
    iget v2, v2, Lׅ/i;->О:I

    .line 22
    .line 23
    sget-object v4, Lׅ/p20;->j1:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    const v4, 0x7a120

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/high16 v4, 0x80000

    .line 34
    .line 35
    :goto_1
    div-int/2addr v4, v3

    .line 36
    int-to-double v4, v4

    .line 37
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    double-to-int v4, v4

    .line 42
    if-le v4, v2, :cond_3

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 v2, 0x0

    .line 46
    :goto_2
    or-int/lit16 v2, v2, 0x168

    .line 47
    .line 48
    or-int v6, v2, p1

    .line 49
    .line 50
    invoke-virtual {p2}, Lׅ/m22;->p()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_4

    .line 55
    .line 56
    const/4 v9, 0x2

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/4 v9, 0x1

    .line 59
    :goto_3
    iget-wide v7, p2, Lׅ/m22;->В:J

    .line 60
    .line 61
    iget v10, p2, Lׅ/m22;->l:I

    .line 62
    .line 63
    iget-object v4, v1, Lׅ/j;->B:Lׅ/i;

    .line 64
    .line 65
    iget v5, v1, Lׅ/j;->В:I

    .line 66
    .line 67
    iget-object v11, p0, Lׅ/u10;->С:Lׅ/e;

    .line 68
    .line 69
    move-object v12, p2

    .line 70
    invoke-virtual/range {v4 .. v12}, Lׅ/i;->o(IIJIILׅ/t;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public final P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V
    .locals 6

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "ExternalAPI"

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    :try_start_0
    iget-object p3, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 8
    .line 9
    invoke-virtual {p3, p2}, Landroid/content/Context;->sendStickyBroadcast(Landroid/content/Intent;)V

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :catchall_0
    move-exception p3

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-nez p5, :cond_1

    .line 16
    .line 17
    iget-object p3, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 18
    .line 19
    invoke-virtual {p3, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :goto_0
    invoke-static {v1, v0, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_1
    if-eqz p5, :cond_6

    .line 27
    .line 28
    invoke-virtual {p2, p5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p3, p0, Lׅ/u10;->d:Lׅ/bx;

    .line 32
    .line 33
    const/4 p5, 0x0

    .line 34
    if-eqz p3, :cond_2

    .line 35
    .line 36
    if-eqz p4, :cond_5

    .line 37
    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    iget-wide v4, p0, Lׅ/u10;->e:J

    .line 43
    .line 44
    sub-long/2addr v2, v4

    .line 45
    const-wide/16 v4, 0x9c4

    .line 46
    .line 47
    cmp-long p4, v2, v4

    .line 48
    .line 49
    if-ltz p4, :cond_5

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catchall_1
    move-exception p1

    .line 53
    goto :goto_7

    .line 54
    :cond_2
    :goto_2
    iget-object p3, p0, Lׅ/u10;->d:Lׅ/bx;

    .line 55
    .line 56
    if-eqz p3, :cond_3

    .line 57
    .line 58
    invoke-virtual {p3}, Lׅ/bx;->clear()V

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    new-instance p3, Lׅ/bx;

    .line 63
    .line 64
    invoke-direct {p3}, Lׅ/bx;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p3, p0, Lׅ/u10;->d:Lׅ/bx;

    .line 68
    .line 69
    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    iput-wide v2, p0, Lׅ/u10;->e:J

    .line 74
    .line 75
    iget-object p4, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 76
    .line 77
    invoke-virtual {p4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 78
    .line 79
    .line 80
    move-result-object p4

    .line 81
    invoke-virtual {p4, p2, p5}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p4

    .line 85
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object p4

    .line 89
    :cond_4
    :goto_4
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_5

    .line 94
    .line 95
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Landroid/content/pm/ResolveInfo;

    .line 100
    .line 101
    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 102
    .line 103
    if-eqz v2, :cond_4

    .line 104
    .line 105
    iget-object v2, v2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v2, :cond_4

    .line 108
    .line 109
    invoke-virtual {p3, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_5
    iget p4, p3, Lׅ/bx;->A:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    .line 115
    :goto_5
    if-ge p5, p4, :cond_6

    .line 116
    .line 117
    :try_start_2
    iget-object v2, p3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 118
    .line 119
    aget-object v2, v2, p5

    .line 120
    .line 121
    check-cast v2, Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {p2, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    iget-object v2, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 127
    .line 128
    invoke-virtual {v2, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 129
    .line 130
    .line 131
    goto :goto_6

    .line 132
    :catchall_2
    move-exception v2

    .line 133
    :try_start_3
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 134
    .line 135
    .line 136
    :goto_6
    add-int/lit8 p5, p5, 0x1

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :goto_7
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 140
    .line 141
    .line 142
    :cond_6
    return-void
.end method

.method public final X(ZJIILׅ/ah;Ljava/lang/Object;)Z
    .locals 20

    move-object/from16 v1, p0

    move-object/from16 v7, p6

    .line 1
    const-string v4, ""

    const-string v5, "ExternalAPI"

    iget-object v6, v1, Lׅ/u10;->a:Lׅ/vg;

    .line 2
    iget-boolean v0, v1, Lׅ/bt;->A:Z

    const/4 v8, 0x0

    if-eqz v0, :cond_0

    return v8

    .line 3
    :cond_0
    move-object/from16 v9, p7

    check-cast v9, Lׅ/m22;

    .line 4
    iget-object v10, v7, Lׅ/ah;->B:Ljava/lang/String;

    .line 5
    invoke-virtual {v7}, Lׅ/ah;->Х()Z

    move-result v0

    .line 6
    sget-object v11, Lׅ/p20;->p0:Lׅ/mt1;

    .line 7
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    if-nez v11, :cond_2

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v11, 0x0

    goto :goto_1

    .line 8
    :cond_2
    :goto_0
    invoke-virtual {v7}, Lׅ/ah;->A()Landroid/graphics/Bitmap;

    move-result-object v0

    move-object v11, v0

    .line 9
    :goto_1
    iget-object v0, v1, Lׅ/u10;->K:Ljava/lang/String;

    invoke-virtual {v10, v0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v13

    .line 10
    iget-object v15, v1, Lׅ/bt;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    if-nez v13, :cond_29

    .line 11
    sget-object v0, Lׅ/p20;->j1:Lׅ/mt1;

    .line 12
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    if-eqz v0, :cond_3

    .line 13
    new-instance v0, Landroid/content/Intent;

    const-string v12, "com.maxmpz.audioplayer.AA_CHANGED"

    invoke-direct {v0, v12}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    move-object v12, v0

    goto :goto_2

    :cond_3
    const/4 v12, 0x0

    .line 14
    :goto_2
    iput-object v10, v1, Lׅ/u10;->K:Ljava/lang/String;

    .line 15
    sget-boolean v0, Lׅ/u10;->t:Z

    if-eqz v0, :cond_4

    if-nez p1, :cond_4

    if-eqz v9, :cond_4

    .line 16
    invoke-virtual {v1, v9}, Lׅ/u10;->О(Lׅ/m22;)V

    :cond_4
    const/high16 v16, 0x3f000000    # 0.5f

    if-eqz v11, :cond_10

    const/16 v8, 0x10

    .line 17
    :try_start_0
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    .line 18
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v14

    if-lt v0, v8, :cond_6

    if-ge v14, v8, :cond_5

    goto :goto_3

    :cond_5
    move-object v14, v11

    goto :goto_4

    .line 19
    :cond_6
    :goto_3
    iput v8, v6, Lׅ/vg;->B:I

    .line 20
    iput v8, v6, Lׅ/vg;->А:I

    const/4 v14, 0x1

    .line 21
    iput v14, v6, Lׅ/vg;->A:I

    .line 22
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->hasAlpha()Z

    move-result v0

    .line 23
    invoke-static {v11, v6}, Lׅ/wg;->B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;

    move-result-object v14

    .line 24
    invoke-virtual {v14, v0}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception v0

    .line 25
    invoke-static {v5, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v14, 0x0

    .line 26
    :goto_4
    sget-object v0, Lׅ/p20;->j1:Lׅ/mt1;

    .line 27
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    if-eqz v0, :cond_f

    .line 28
    :try_start_1
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    .line 29
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v8
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_4

    move/from16 v17, v13

    .line 30
    :try_start_2
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getByteCount()I

    move-result v13

    .line 31
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v7
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_3

    move-object/from16 v18, v10

    .line 32
    :try_start_3
    invoke-static {v7}, Lׅ/wg;->х(Landroid/graphics/Bitmap$Config;)I

    move-result v10
    :try_end_3
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_2

    move-object/from16 v19, v12

    .line 33
    :try_start_4
    sget-object v12, Lׅ/u10;->z:Landroid/graphics/Bitmap$Config;

    invoke-static {v12}, Lׅ/wg;->х(Landroid/graphics/Bitmap$Config;)I

    move-result v2

    const/4 v3, 0x3

    .line 34
    iput v3, v6, Lׅ/vg;->A:I

    .line 35
    iget-object v3, v6, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    iput-object v12, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    if-le v10, v2, :cond_8

    int-to-float v3, v10

    int-to-float v7, v2

    div-float/2addr v3, v7

    const v7, 0x3c23d70a    # 0.01f

    cmpg-float v7, v3, v7

    if-gez v7, :cond_7

    const/high16 v3, 0x3f800000    # 1.0f

    :cond_7
    int-to-float v7, v13

    div-float/2addr v7, v3

    add-float v7, v7, v16

    float-to-int v13, v7

    goto :goto_5

    :cond_8
    if-ge v10, v2, :cond_9

    .line 36
    iput-object v7, v3, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    goto :goto_5

    :catch_1
    move-exception v0

    goto/16 :goto_c

    :cond_9
    :goto_5
    const/high16 v3, 0x80000

    if-le v13, v3, :cond_a

    int-to-float v3, v3

    int-to-float v7, v13

    div-float/2addr v3, v7

    float-to-double v12, v3

    .line 37
    invoke-static {v12, v13}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v12

    double-to-float v3, v12

    int-to-float v7, v0

    mul-float v7, v7, v3

    add-float v7, v7, v16

    float-to-int v7, v7

    const/4 v12, 0x1

    .line 38
    invoke-static {v12, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    int-to-float v13, v8

    mul-float v3, v3, v13

    add-float v3, v3, v16

    float-to-int v3, v3

    .line 39
    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    :goto_6
    const/16 v12, 0x10

    goto :goto_7

    :cond_a
    move v7, v0

    move v3, v8

    goto :goto_6

    :goto_7
    if-lt v0, v12, :cond_b

    if-lt v8, v12, :cond_b

    if-lt v7, v12, :cond_b

    if-ge v3, v12, :cond_c

    :cond_b
    const/4 v12, 0x1

    goto :goto_8

    :cond_c
    move v12, v7

    move v7, v3

    const/4 v3, 0x0

    goto :goto_9

    .line 40
    :goto_8
    iput v12, v6, Lׅ/vg;->A:I

    const/4 v3, 0x1

    const/16 v7, 0x10

    const/16 v12, 0x10

    :goto_9
    if-nez v3, :cond_e

    sub-int v3, v0, v12

    .line 41
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    const/4 v13, 0x4

    if-ge v3, v13, :cond_e

    sub-int v3, v8, v7

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    if-ge v3, v13, :cond_e

    if-gt v10, v2, :cond_e

    const/16 v2, 0x10

    if-lt v0, v2, :cond_e

    if-ge v8, v2, :cond_d

    goto :goto_a

    :cond_d
    move-object v0, v11

    goto :goto_e

    .line 42
    :cond_e
    :goto_a
    iput v12, v6, Lׅ/vg;->B:I

    .line 43
    iput v7, v6, Lׅ/vg;->А:I

    .line 44
    invoke-static {v11, v6}, Lׅ/wg;->B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/4 v2, 0x0

    .line 45
    invoke-virtual {v0, v2}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V
    :try_end_4
    .catch Ljava/lang/OutOfMemoryError; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_e

    :catch_2
    move-exception v0

    :goto_b
    move-object/from16 v19, v12

    goto :goto_c

    :catch_3
    move-exception v0

    move-object/from16 v18, v10

    goto :goto_b

    :catch_4
    move-exception v0

    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move/from16 v17, v13

    .line 46
    :goto_c
    invoke-static {v5, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_d

    :cond_f
    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move/from16 v17, v13

    :goto_d
    const/4 v0, 0x0

    .line 47
    :goto_e
    invoke-static {v14, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    goto :goto_f

    :cond_10
    move-object/from16 v18, v10

    move-object/from16 v19, v12

    move/from16 v17, v13

    const/4 v0, 0x0

    const/4 v14, 0x0

    .line 48
    :goto_f
    sget-object v2, Lׅ/p20;->m0:Lׅ/mt1;

    .line 49
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    if-eqz v2, :cond_26

    if-eqz v9, :cond_11

    .line 50
    iget v2, v9, Lׅ/m22;->e:I

    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    move-result v2

    if-eqz v2, :cond_11

    const/4 v2, 0x1

    goto :goto_10

    :cond_11
    const/4 v2, 0x0

    :goto_10
    if-eqz v14, :cond_1d

    .line 51
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    if-lez v3, :cond_1d

    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    if-gtz v3, :cond_12

    goto/16 :goto_17

    .line 52
    :cond_12
    sget-object v3, Lׅ/p20;->o0:Lׅ/mt1;

    .line 53
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    if-eqz v3, :cond_1c

    .line 54
    iget-object v3, v1, Lׅ/u10;->с:Lׅ/s12;

    if-nez v3, :cond_13

    new-instance v3, Lׅ/s12;

    .line 55
    iget-object v4, v15, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 56
    invoke-direct {v3, v4}, Lׅ/s12;-><init>(Lcom/maxmpz/audioplayer/player/PlayerService;)V

    iput-object v3, v1, Lׅ/u10;->с:Lׅ/s12;

    .line 57
    :cond_13
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    .line 58
    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    const/16 v6, 0x80

    int-to-float v7, v6

    const/4 v8, 0x0

    cmpl-float v10, v7, v8

    if-eqz v10, :cond_15

    int-to-float v10, v4

    int-to-float v11, v5

    div-float/2addr v10, v11

    if-lt v4, v5, :cond_14

    div-float/2addr v7, v10

    add-float v7, v7, v16

    float-to-int v4, v7

    move v5, v4

    const/16 v4, 0x80

    goto :goto_11

    :cond_14
    mul-float v7, v7, v10

    add-float v7, v7, v16

    float-to-int v4, v7

    const/16 v5, 0x80

    :goto_11
    move v6, v5

    move v5, v4

    const/4 v4, 0x1

    goto :goto_12

    :cond_15
    move v6, v5

    move v5, v4

    const/4 v4, 0x0

    :goto_12
    if-lez v5, :cond_1b

    if-gtz v6, :cond_16

    goto/16 :goto_15

    .line 59
    :cond_16
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v5, v6, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v7

    .line 60
    iget-object v10, v3, Lׅ/s12;->x:Ljava/lang/Object;

    check-cast v10, Landroid/graphics/Canvas;

    if-nez v10, :cond_17

    .line 61
    new-instance v10, Landroid/graphics/Canvas;

    invoke-direct {v10}, Landroid/graphics/Canvas;-><init>()V

    iput-object v10, v3, Lׅ/s12;->x:Ljava/lang/Object;

    .line 62
    new-instance v10, Landroid/graphics/Paint;

    invoke-direct {v10}, Landroid/graphics/Paint;-><init>()V

    iput-object v10, v3, Lׅ/s12;->y:Ljava/lang/Object;

    .line 63
    :cond_17
    iget-object v10, v3, Lׅ/s12;->x:Ljava/lang/Object;

    check-cast v10, Landroid/graphics/Canvas;

    invoke-virtual {v10, v7}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    if-eqz v4, :cond_18

    .line 64
    iget-object v10, v3, Lׅ/s12;->y:Ljava/lang/Object;

    check-cast v10, Landroid/graphics/Paint;

    const/4 v12, 0x1

    invoke-virtual {v10, v12}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    goto :goto_13

    .line 65
    :cond_18
    iget-object v10, v3, Lׅ/s12;->y:Ljava/lang/Object;

    check-cast v10, Landroid/graphics/Paint;

    const/4 v11, 0x0

    invoke-virtual {v10, v11}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    :goto_13
    if-eqz v4, :cond_1a

    .line 66
    iget-object v4, v3, Lׅ/s12;->K:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Rect;

    if-nez v4, :cond_19

    .line 67
    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    iput-object v4, v3, Lׅ/s12;->K:Ljava/lang/Object;

    .line 68
    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    iput-object v4, v3, Lׅ/s12;->H:Ljava/lang/Object;

    .line 69
    :cond_19
    iget-object v4, v3, Lׅ/s12;->K:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Rect;

    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v8

    invoke-virtual {v14}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v10

    const/4 v11, 0x0

    invoke-virtual {v4, v11, v11, v8, v10}, Landroid/graphics/Rect;->set(IIII)V

    .line 70
    iget-object v4, v3, Lׅ/s12;->H:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Rect;

    invoke-virtual {v4, v11, v11, v5, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 71
    iget-object v4, v3, Lׅ/s12;->x:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Canvas;

    iget-object v5, v3, Lׅ/s12;->K:Ljava/lang/Object;

    check-cast v5, Landroid/graphics/Rect;

    iget-object v6, v3, Lׅ/s12;->H:Ljava/lang/Object;

    check-cast v6, Landroid/graphics/Rect;

    iget-object v8, v3, Lׅ/s12;->y:Ljava/lang/Object;

    check-cast v8, Landroid/graphics/Paint;

    invoke-virtual {v4, v14, v5, v6, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    goto :goto_14

    .line 72
    :cond_1a
    iget-object v4, v3, Lׅ/s12;->x:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Canvas;

    iget-object v5, v3, Lׅ/s12;->y:Ljava/lang/Object;

    check-cast v5, Landroid/graphics/Paint;

    invoke-virtual {v4, v14, v8, v8, v5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 73
    :goto_14
    iget-object v4, v3, Lׅ/s12;->x:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Canvas;

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 74
    :try_start_5
    invoke-virtual {v3, v7}, Lׅ/s12;->B(Landroid/graphics/Bitmap;)V
    :try_end_5
    .catch Landroid/renderscript/RSRuntimeException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_16

    :catch_5
    nop

    :cond_1b
    :goto_15
    move-object v7, v14

    :goto_16
    move-object v5, v7

    goto :goto_18

    :cond_1c
    move-object v5, v14

    goto :goto_18

    :cond_1d
    :goto_17
    const/4 v5, 0x0

    :goto_18
    if-eqz v14, :cond_1e

    .line 75
    invoke-virtual {v14, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    .line 76
    :cond_1e
    sget-boolean v3, Lׅ/u10;->u:Z

    if-eqz v3, :cond_1f

    if-eqz v5, :cond_1f

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    const/16 v4, 0xc8

    if-ne v3, v4, :cond_1f

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    if-ne v3, v4, :cond_1f

    const/16 v3, 0xca

    const/4 v11, 0x0

    .line 77
    invoke-static {v5, v3, v3, v11}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object v5

    .line 78
    :cond_1f
    const-string v3, "android.media.metadata.ALBUM_ART"

    invoke-static {v5}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v4

    iget-object v5, v1, Lׅ/u10;->O:Lׅ/ul0;

    invoke-virtual {v5, v3, v4}, Lׅ/ul0;->O(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    if-eqz v14, :cond_25

    if-eqz v9, :cond_25

    .line 79
    iget-wide v3, v9, Lׅ/m22;->К:J

    const-wide/16 v6, -0x2

    .line 80
    iget-object v8, v1, Lׅ/u10;->o:Lׅ/bf1;

    cmp-long v9, p2, v6

    if-eqz v9, :cond_23

    .line 81
    iget-object v6, v1, Lׅ/u10;->h:Landroid/net/Uri;

    if-nez v6, :cond_20

    .line 82
    invoke-virtual {v8}, Lׅ/bf1;->getFiles()Lׅ/he1;

    move-result-object v7

    .line 83
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-interface {v7}, Lׅ/ff1;->K0()Ljava/lang/String;

    move-result-object v7

    .line 85
    sget-object v8, Lׅ/y61;->B:Landroid/net/Uri;

    .line 86
    invoke-virtual {v8}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v8

    .line 87
    invoke-virtual {v8, v7}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v7

    if-eqz v7, :cond_20

    .line 88
    invoke-virtual {v7}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v6

    iput-object v6, v1, Lׅ/u10;->h:Landroid/net/Uri;

    :cond_20
    if-eqz v6, :cond_24

    .line 89
    invoke-virtual {v6}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v6

    .line 90
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    .line 91
    invoke-static/range {p2 .. p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v4

    if-nez v3, :cond_21

    .line 92
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    :cond_21
    const-string v6, "up_at"

    invoke-virtual {v4, v6, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v3

    if-eqz v2, :cond_22

    .line 93
    sget-object v2, Lׅ/a20;->g:Lׅ/mt1;

    .line 94
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    if-eqz v2, :cond_22

    .line 95
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    const-string v4, "_serial"

    invoke-virtual {v3, v4, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 96
    :cond_22
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v2

    .line 97
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_19

    .line 98
    :cond_23
    invoke-virtual {v8}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    move-result-object v6

    const/4 v12, 0x1

    invoke-static {v6, v12}, Lׅ/th;->х(Lׅ/rg1;Z)Landroid/net/Uri$Builder;

    move-result-object v6

    if-eqz v6, :cond_24

    .line 99
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    move-wide/from16 v7, p2

    invoke-static {v6, v7, v8, v3, v2}, Lׅ/th;->О(Landroid/net/Uri$Builder;JLjava/lang/String;Z)Landroid/net/Uri;

    move-result-object v2

    .line 100
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_19

    :cond_24
    const/4 v2, 0x0

    .line 101
    :goto_19
    const-string v3, "android.media.metadata.ALBUM_ART_URI"

    invoke-virtual {v5, v3, v2}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1a
    const/4 v12, 0x1

    goto :goto_1b

    .line 102
    :cond_25
    invoke-virtual {v1, v15, v5}, Lׅ/u10;->p(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/ul0;)V

    goto :goto_1a

    .line 103
    :goto_1b
    invoke-virtual {v1, v15, v12}, Lׅ/u10;->H(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    const/4 v7, 0x1

    goto :goto_1c

    :cond_26
    const/4 v12, 0x1

    const/4 v7, 0x0

    .line 104
    :goto_1c
    sget-object v2, Lׅ/p20;->j1:Lׅ/mt1;

    .line 105
    iget-boolean v3, v2, Lׅ/hh;->А:Z

    if-eqz v3, :cond_27

    if-eqz v19, :cond_27

    .line 106
    const-string v3, "aaBitmap"

    move-object/from16 v4, v19

    invoke-virtual {v4, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 107
    iget-boolean v0, v2, Lׅ/hh;->А:Z

    xor-int/2addr v0, v12

    .line 108
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    .line 109
    const-string v5, "ts"

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, v4

    move-object v2, v15

    move v4, v0

    .line 110
    invoke-virtual/range {v1 .. v6}, Lׅ/u10;->P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V

    goto :goto_1d

    :cond_27
    move-object v2, v15

    .line 111
    :goto_1d
    iget-boolean v0, v1, Lׅ/u10;->s:Z

    if-eqz v0, :cond_28

    iget-object v0, v1, Lׅ/u10;->j:Lcom/maxmpz/widget/StateBus;

    const v3, 0x7f0d015f

    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v0

    if-nez v0, :cond_28

    const/4 v0, 0x1

    goto :goto_1e

    :cond_28
    const/4 v0, 0x0

    .line 112
    :goto_1e
    iget-object v3, v1, Lׅ/u10;->y:Lׅ/v92;

    const/4 v12, 0x1

    iput-boolean v12, v3, Lׅ/v92;->K:Z

    .line 113
    iput-object v14, v3, Lׅ/v92;->у:Landroid/graphics/Bitmap;

    .line 114
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v3, Lׅ/v92;->К:J

    move-object/from16 v4, v18

    .line 115
    iput-object v4, v3, Lׅ/v92;->Н:Ljava/lang/String;

    xor-int/2addr v0, v12

    .line 116
    iput-boolean v0, v3, Lׅ/v92;->р:Z

    const/4 v14, 0x1

    :goto_1f
    const/4 v11, 0x0

    goto :goto_20

    :cond_29
    move/from16 v17, v13

    move-object v2, v15

    const/4 v12, 0x1

    const/4 v7, 0x0

    const/4 v14, 0x0

    goto :goto_1f

    .line 117
    :goto_20
    invoke-virtual {v1, v11}, Lׅ/u10;->x(Z)V

    if-nez v7, :cond_2a

    .line 118
    invoke-virtual {v1, v2, v12}, Lׅ/u10;->H(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    :cond_2a
    if-nez v17, :cond_2b

    .line 119
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    const/16 v2, 0x1f

    const/4 v5, 0x0

    .line 120
    invoke-virtual {v0, v2, v11, v11, v5}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto :goto_21

    :cond_2b
    const/4 v5, 0x0

    .line 121
    :goto_21
    sput-boolean v12, Lׅ/u10;->D:Z

    .line 122
    iput-boolean v11, v1, Lׅ/u10;->P:Z

    .line 123
    iget-object v0, v1, Lׅ/u10;->c:Lׅ/ah;

    if-eqz v0, :cond_2c

    .line 124
    iget-object v2, v1, Lׅ/u10;->C:Lׅ/j;

    .line 125
    iget-object v2, v2, Lׅ/j;->B:Lׅ/i;

    .line 126
    invoke-virtual {v2, v0}, Lׅ/i;->О(Lׅ/ah;)V

    .line 127
    iput-object v5, v1, Lׅ/u10;->c:Lׅ/ah;

    :cond_2c
    if-eqz v14, :cond_2d

    move-object/from16 v7, p6

    .line 128
    iput-object v7, v1, Lׅ/u10;->c:Lׅ/ah;

    :cond_2d
    return v14
.end method

.method public final p(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/ul0;)V
    .locals 5

    .line 1
    const-string v0, "android.media.metadata.ALBUM_ART"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p2, v0, v1}, Lׅ/ul0;->O(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 5
    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v2, 0x1e

    .line 10
    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    sget v3, Lׅ/p31;->P:I

    .line 14
    .line 15
    const/16 v4, 0xa

    .line 16
    .line 17
    if-ne v3, v4, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v1, p0, Lׅ/u10;->i:Ljava/lang/String;

    .line 21
    .line 22
    if-nez v1, :cond_4

    .line 23
    .line 24
    if-lt v0, v2, :cond_1

    .line 25
    .line 26
    sget-boolean v1, Lׅ/p31;->В:Z

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const v0, 0x7f020395

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 v1, 0x21

    .line 35
    .line 36
    if-lt v0, v1, :cond_2

    .line 37
    .line 38
    const v0, 0x7f02031d

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const v0, 0x7f0200e2

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object v1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_3

    .line 56
    .line 57
    const-string v0, ""

    .line 58
    .line 59
    :cond_3
    invoke-static {v0}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v1, "android.resource://"

    .line 70
    .line 71
    const-string v2, "/drawable/"

    .line 72
    .line 73
    invoke-static {v1, p1, v2, v0}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, p0, Lׅ/u10;->i:Ljava/lang/String;

    .line 78
    .line 79
    :cond_4
    :goto_1
    const-string p1, "android.media.metadata.ALBUM_ART_URI"

    .line 80
    .line 81
    invoke-virtual {p2, p1, v1}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final x(Z)V
    .locals 5

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    iget-wide v3, p0, Lׅ/u10;->k:J

    .line 17
    .line 18
    sub-long/2addr v1, v3

    .line 19
    const-wide/16 v3, 0x3e8

    .line 20
    .line 21
    cmp-long p1, v1, v3

    .line 22
    .line 23
    if-gez p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v1, 0x10

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    sget-wide v1, Lׅ/u10;->v:J

    .line 30
    .line 31
    :goto_1
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lׅ/u10;->b:Lׅ/x92;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lׅ/u10;->y:Lׅ/v92;

    .line 39
    .line 40
    iget-boolean p1, p1, Lׅ/v92;->B:Z

    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final y(Lׅ/m22;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, Lׅ/u10;->О(Lׅ/m22;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/u10;->m:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v0, v1}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v2, p1, Lׅ/m22;->О:Ljava/lang/String;

    .line 12
    .line 13
    iget-wide v3, p1, Lׅ/m22;->х:J

    .line 14
    .line 15
    const-wide/16 v5, 0x3e8

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    cmp-long v8, v3, v5

    .line 19
    .line 20
    if-eqz v8, :cond_0

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    :cond_0
    move-object v2, v7

    .line 31
    :cond_1
    sget-object v3, Lׅ/a20;->b:Lׅ/mt1;

    .line 32
    .line 33
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 34
    .line 35
    iget-object v4, p0, Lׅ/u10;->n:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v4, v3}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v4, "android.media.metadata.ARTIST"

    .line 42
    .line 43
    iget-object v5, p0, Lׅ/u10;->O:Lׅ/ul0;

    .line 44
    .line 45
    invoke-virtual {v5, v4, v0}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v0, "android.media.metadata.ALBUM_ARTIST"

    .line 49
    .line 50
    invoke-virtual {v5, v0, v2}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "android.media.metadata.ALBUM"

    .line 54
    .line 55
    invoke-virtual {v5, v0, v3}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v0, "android.media.metadata.DISPLAY_DESCRIPTION"

    .line 59
    .line 60
    iget-object v2, p1, Lׅ/m22;->J:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v5, v0, v2}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p1, Lׅ/m22;->O:Ljava/lang/String;

    .line 66
    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p1, Lׅ/m22;->q:Lׅ/cy0;

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    const-string v2, "stream_genre"

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    move-object v7, v0

    .line 80
    check-cast v7, Ljava/lang/String;

    .line 81
    .line 82
    :cond_2
    move-object v0, v7

    .line 83
    :cond_3
    const-string v2, "android.media.metadata.GENRE"

    .line 84
    .line 85
    invoke-virtual {v5, v2, v0}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget v0, p1, Lׅ/m22;->y:I

    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    int-to-long v2, v0

    .line 93
    const-string v0, "android.media.metadata.TRACK_NUMBER"

    .line 94
    .line 95
    invoke-virtual {v5, v0, v2, v3}, Lׅ/ul0;->о(Ljava/lang/String;J)V

    .line 96
    .line 97
    .line 98
    iget v0, p1, Lׅ/m22;->x:I

    .line 99
    .line 100
    int-to-long v2, v0

    .line 101
    const-string v0, "android.media.metadata.NUM_TRACKS"

    .line 102
    .line 103
    invoke-virtual {v5, v0, v2, v3}, Lׅ/ul0;->о(Ljava/lang/String;J)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lׅ/m22;->Н()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    int-to-long v2, v0

    .line 111
    const-string v0, "android.media.metadata.DURATION"

    .line 112
    .line 113
    invoke-virtual {v5, v0, v2, v3}, Lׅ/ul0;->о(Ljava/lang/String;J)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lׅ/u10;->g:Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 119
    .line 120
    .line 121
    iget-object v1, p1, Lׅ/m22;->i:Landroid/net/Uri;

    .line 122
    .line 123
    invoke-virtual {v1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-static {v0}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, Lׅ/m22;->X()J

    .line 134
    .line 135
    .line 136
    move-result-wide v1

    .line 137
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string p1, "android.media.metadata.MEDIA_ID"

    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v5, p1, v0}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    if-eqz p3, :cond_4

    .line 150
    .line 151
    invoke-virtual {p0, p2, v5}, Lׅ/u10;->p(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/ul0;)V

    .line 152
    .line 153
    .line 154
    :cond_4
    return-void
.end method

.method public final А()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/u10;->b:Lׅ/x92;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/u10;->y:Lׅ/v92;

    .line 10
    .line 11
    iget-boolean v4, v3, Lׅ/v92;->B:Z

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    iget-boolean v4, v3, Lׅ/v92;->K:Z

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    iget-boolean v5, p0, Lׅ/u10;->s:Z

    .line 21
    .line 22
    invoke-virtual {v0, v3, v4, v5}, Lׅ/x92;->A(Lׅ/v92;ZZ)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    xor-int/2addr v0, v1

    .line 27
    iput-boolean v0, p0, Lׅ/u10;->f:Z

    .line 28
    .line 29
    :cond_0
    iput-object v2, p0, Lׅ/u10;->b:Lׅ/x92;

    .line 30
    .line 31
    :cond_1
    iput-boolean v1, p0, Lׅ/bt;->A:Z

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lׅ/u10;->c:Lׅ/ah;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v3, p0, Lׅ/u10;->C:Lׅ/j;

    .line 41
    .line 42
    iget-object v3, v3, Lׅ/j;->B:Lׅ/i;

    .line 43
    .line 44
    invoke-virtual {v3, v0}, Lׅ/i;->О(Lׅ/ah;)V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, Lׅ/u10;->c:Lׅ/ah;

    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, Lׅ/u10;->с:Lׅ/s12;

    .line 50
    .line 51
    if-eqz v0, :cond_5

    .line 52
    .line 53
    iget-object v3, v0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v3, Landroid/renderscript/ScriptIntrinsicBlur;

    .line 56
    .line 57
    if-eqz v3, :cond_3

    .line 58
    .line 59
    invoke-virtual {v3}, Landroid/renderscript/BaseObj;->destroy()V

    .line 60
    .line 61
    .line 62
    iput-object v2, v0, Lׅ/s12;->Р:Ljava/lang/Object;

    .line 63
    .line 64
    :cond_3
    iget-object v3, v0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v3, Landroid/renderscript/RenderScript;

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    invoke-virtual {v3}, Landroid/renderscript/RenderScript;->destroy()V

    .line 71
    .line 72
    .line 73
    iput-object v2, v0, Lׅ/s12;->X:Ljava/lang/Object;

    .line 74
    .line 75
    :cond_4
    iput-object v2, p0, Lׅ/u10;->с:Lׅ/s12;

    .line 76
    .line 77
    :cond_5
    iget-object v0, p0, Lׅ/u10;->C:Lׅ/j;

    .line 78
    .line 79
    invoke-virtual {v0}, Lׅ/j;->В()V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lׅ/u10;->x:Landroid/os/Bundle;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/os/Bundle;->clear()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v2, "null cannot be cast to non-null type android.os.HandlerThread"

    .line 96
    .line 97
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    check-cast v0, Landroid/os/HandlerThread;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lׅ/u10;->р:Ljava/lang/Object;

    .line 106
    .line 107
    monitor-enter v0

    .line 108
    :try_start_0
    iput-boolean v1, p0, Lׅ/u10;->О:Z

    .line 109
    .line 110
    iget-object v1, p0, Lׅ/u10;->р:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    .line 114
    .line 115
    monitor-exit v0

    .line 116
    return-void

    .line 117
    :catchall_0
    move-exception v1

    .line 118
    monitor-exit v0

    .line 119
    throw v1
.end method

.method public final В(Landroid/os/Message;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Landroid/os/Message;->what:I

    .line 8
    .line 9
    const/16 v4, 0x8

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v7, 0x1

    .line 13
    const/4 v6, 0x0

    .line 14
    packed-switch v3, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :pswitch_0
    invoke-virtual {v1, v2}, Lׅ/u10;->Р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    iget-object v0, v1, Lׅ/u10;->y:Lׅ/v92;

    .line 24
    .line 25
    iget-boolean v2, v0, Lׅ/v92;->H:Z

    .line 26
    .line 27
    iput-boolean v6, v0, Lׅ/v92;->H:Z

    .line 28
    .line 29
    if-eqz v2, :cond_4

    .line 30
    .line 31
    invoke-virtual {v1, v6}, Lׅ/u10;->x(Z)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_2
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v3, Lׅ/m22;

    .line 38
    .line 39
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 40
    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    iget-object v4, v1, Lׅ/u10;->X:Lׅ/m22;

    .line 44
    .line 45
    if-ne v4, v3, :cond_4

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Lׅ/u10;->A(Lׅ/m22;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2, v0}, Lׅ/u10;->р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v3, v2, v6}, Lׅ/u10;->y(Lׅ/m22;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2, v7}, Lׅ/u10;->H(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_3
    iget-object v0, v1, Lׅ/u10;->b:Lׅ/x92;

    .line 61
    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    iget-object v2, v1, Lׅ/u10;->y:Lׅ/v92;

    .line 65
    .line 66
    iget-boolean v3, v2, Lׅ/v92;->B:Z

    .line 67
    .line 68
    if-eqz v3, :cond_4

    .line 69
    .line 70
    iget-boolean v3, v2, Lׅ/v92;->K:Z

    .line 71
    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    iget-boolean v3, v1, Lׅ/u10;->s:Z

    .line 75
    .line 76
    invoke-virtual {v0, v2, v6, v3}, Lׅ/x92;->A(Lׅ/v92;ZZ)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    xor-int/2addr v0, v7

    .line 81
    iput-boolean v0, v1, Lׅ/u10;->f:Z

    .line 82
    .line 83
    return-void

    .line 84
    :pswitch_4
    iget-object v2, v1, Lׅ/u10;->С:Lׅ/e;

    .line 85
    .line 86
    invoke-virtual {v2, v0}, Lׅ/e;->В(Landroid/os/Message;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_5
    invoke-virtual {v1}, Lׅ/u10;->А()V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_6
    iget-object v0, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, Lׅ/m22;

    .line 97
    .line 98
    invoke-virtual {v1, v5}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    const/4 v3, -0x1

    .line 102
    invoke-virtual {v1, v2, v6, v0, v3}, Lׅ/u10;->у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILׅ/m22;I)V

    .line 103
    .line 104
    .line 105
    iget-boolean v2, v1, Lׅ/u10;->P:Z

    .line 106
    .line 107
    if-eqz v2, :cond_0

    .line 108
    .line 109
    const/16 v2, 0x14

    .line 110
    .line 111
    invoke-virtual {v1, v2, v0}, Lׅ/u10;->K(ILׅ/m22;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-nez v0, :cond_0

    .line 116
    .line 117
    iput-boolean v7, v1, Lׅ/u10;->p:Z

    .line 118
    .line 119
    invoke-virtual {v1, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-wide/16 v2, 0x384

    .line 124
    .line 125
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_0
    invoke-virtual {v1}, Lׅ/u10;->А()V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_7
    iget-boolean v0, v1, Lׅ/u10;->f:Z

    .line 134
    .line 135
    if-eqz v0, :cond_1

    .line 136
    .line 137
    invoke-virtual {v1, v6}, Lׅ/u10;->x(Z)V

    .line 138
    .line 139
    .line 140
    :cond_1
    sget-object v0, Lׅ/p20;->v:Lׅ/mt1;

    .line 141
    .line 142
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 143
    .line 144
    if-nez v0, :cond_4

    .line 145
    .line 146
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 147
    .line 148
    iget-object v0, v0, Lׅ/o11;->К:Lׅ/m22;

    .line 149
    .line 150
    if-eqz v0, :cond_4

    .line 151
    .line 152
    iget-boolean v2, v1, Lׅ/u10;->P:Z

    .line 153
    .line 154
    if-eqz v2, :cond_4

    .line 155
    .line 156
    const/16 v2, 0x10

    .line 157
    .line 158
    invoke-virtual {v1, v2, v0}, Lׅ/u10;->K(ILׅ/m22;)Z

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :pswitch_8
    iget-object v3, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->A:Ljava/lang/Object;

    .line 163
    .line 164
    monitor-enter v3

    .line 165
    :try_start_0
    iget-boolean v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->r:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    .line 167
    if-eqz v0, :cond_2

    .line 168
    .line 169
    :goto_0
    monitor-exit v3

    .line 170
    goto :goto_1

    .line 171
    :cond_2
    :try_start_1
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->c:Lׅ/s01;

    .line 172
    .line 173
    invoke-virtual {v0}, Lׅ/s01;->Х()Lׅ/t11;

    .line 174
    .line 175
    .line 176
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    goto :goto_0

    .line 178
    :goto_1
    if-eqz v5, :cond_4

    .line 179
    .line 180
    new-instance v3, Landroid/content/Intent;

    .line 181
    .line 182
    const-string v0, "com.maxmpz.audioplayer.EQU_CHANGED"

    .line 183
    .line 184
    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5}, Lׅ/t11;->x()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iget-object v4, v5, Lׅ/t11;->Р:Lׅ/s;

    .line 192
    .line 193
    invoke-virtual {v4}, Lׅ/s;->H()J

    .line 194
    .line 195
    .line 196
    move-result-wide v6

    .line 197
    const-wide/16 v8, 0x0

    .line 198
    .line 199
    cmp-long v4, v6, v8

    .line 200
    .line 201
    if-eqz v4, :cond_3

    .line 202
    .line 203
    const-string v4, "name"

    .line 204
    .line 205
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 206
    .line 207
    .line 208
    const-string v0, "id"

    .line 209
    .line 210
    invoke-virtual {v3, v0, v6, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 211
    .line 212
    .line 213
    :cond_3
    invoke-virtual {v5}, Lׅ/t11;->y()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    const-string v4, "value"

    .line 218
    .line 219
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 220
    .line 221
    .line 222
    const-string v0, "equ"

    .line 223
    .line 224
    invoke-virtual {v5}, Lׅ/t11;->b()Z

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    invoke-virtual {v3, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 229
    .line 230
    .line 231
    const-string v0, "tone"

    .line 232
    .line 233
    invoke-virtual {v5}, Lׅ/t11;->j()Z

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    invoke-virtual {v3, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 238
    .line 239
    .line 240
    const-string v0, "ts"

    .line 241
    .line 242
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 243
    .line 244
    .line 245
    move-result-wide v4

    .line 246
    invoke-virtual {v3, v0, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 247
    .line 248
    .line 249
    const/4 v5, 0x0

    .line 250
    const/4 v6, 0x0

    .line 251
    const/4 v4, 0x0

    .line 252
    invoke-virtual/range {v1 .. v6}, Lׅ/u10;->P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :catchall_0
    move-exception v0

    .line 257
    monitor-exit v3

    .line 258
    throw v0

    .line 259
    :pswitch_9
    iget v2, v0, Landroid/os/Message;->arg1:I

    .line 260
    .line 261
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 262
    .line 263
    new-instance v3, Landroid/content/Intent;

    .line 264
    .line 265
    const-string v4, "com.maxmpz.audioplayer.PLAYING_MODE_CHANGED"

    .line 266
    .line 267
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    const-string v4, "repeat"

    .line 271
    .line 272
    invoke-virtual {v3, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 273
    .line 274
    .line 275
    const-string v4, "shuffle"

    .line 276
    .line 277
    invoke-virtual {v3, v4, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 278
    .line 279
    .line 280
    iget-object v4, v1, Lׅ/u10;->y:Lׅ/v92;

    .line 281
    .line 282
    iput v2, v4, Lׅ/v92;->P:I

    .line 283
    .line 284
    iput v0, v4, Lׅ/v92;->Р:I

    .line 285
    .line 286
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 287
    .line 288
    .line 289
    move-result-wide v4

    .line 290
    const-string v0, "ts"

    .line 291
    .line 292
    invoke-virtual {v3, v0, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 293
    .line 294
    .line 295
    const/4 v4, 0x1

    .line 296
    const/4 v5, 0x0

    .line 297
    const/4 v6, 0x0

    .line 298
    move-object/from16 v2, p2

    .line 299
    .line 300
    invoke-virtual/range {v1 .. v6}, Lׅ/u10;->P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v7}, Lׅ/u10;->x(Z)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :pswitch_a
    const-string v0, "__reload__"

    .line 308
    .line 309
    iput-object v0, v1, Lׅ/u10;->K:Ljava/lang/String;

    .line 310
    .line 311
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->e:Lׅ/o11;

    .line 312
    .line 313
    iget-object v0, v0, Lׅ/o11;->К:Lׅ/m22;

    .line 314
    .line 315
    invoke-virtual {v1, v6, v0}, Lׅ/u10;->K(ILׅ/m22;)Z

    .line 316
    .line 317
    .line 318
    iget-boolean v0, v1, Lׅ/u10;->p:Z

    .line 319
    .line 320
    if-eqz v0, :cond_4

    .line 321
    .line 322
    invoke-virtual {v1, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 327
    .line 328
    .line 329
    iput-boolean v6, v1, Lׅ/u10;->p:Z

    .line 330
    .line 331
    :cond_4
    :goto_2
    return-void

    .line 332
    :pswitch_b
    iget v3, v0, Landroid/os/Message;->arg1:I

    .line 333
    .line 334
    iget-object v4, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v4, Lׅ/m22;

    .line 337
    .line 338
    iget v0, v0, Landroid/os/Message;->arg2:I

    .line 339
    .line 340
    invoke-virtual {v1, v2, v3, v4, v0}, Lׅ/u10;->у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILׅ/m22;I)V

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :pswitch_c
    iget-object v3, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast v3, Lׅ/m22;

    .line 347
    .line 348
    iget v4, v0, Landroid/os/Message;->arg1:I

    .line 349
    .line 350
    if-ne v4, v7, :cond_5

    .line 351
    .line 352
    const/4 v4, 0x1

    .line 353
    goto :goto_3

    .line 354
    :cond_5
    const/4 v4, 0x0

    .line 355
    :goto_3
    iget v8, v0, Landroid/os/Message;->arg2:I

    .line 356
    .line 357
    const-string v9, ""

    .line 358
    .line 359
    const-string v10, "ExternalAPI"

    .line 360
    .line 361
    iput v6, v1, Lׅ/u10;->l:I

    .line 362
    .line 363
    if-eqz v3, :cond_f

    .line 364
    .line 365
    xor-int/lit8 v0, v4, 0x1

    .line 366
    .line 367
    sget-object v11, Lׅ/p20;->e1:Lׅ/mt1;

    .line 368
    .line 369
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 370
    .line 371
    if-eqz v11, :cond_6

    .line 372
    .line 373
    new-instance v11, Landroid/content/Intent;

    .line 374
    .line 375
    const-string v12, "com.android.music.metachanged"

    .line 376
    .line 377
    invoke-direct {v11, v12}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v1, v2, v3, v0, v11}, Lׅ/u10;->Н(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/m22;ZLandroid/content/Intent;)V

    .line 381
    .line 382
    .line 383
    :cond_6
    invoke-virtual {v1, v3}, Lׅ/u10;->A(Lׅ/m22;)V

    .line 384
    .line 385
    .line 386
    iget-boolean v0, v1, Lׅ/u10;->Р:Z

    .line 387
    .line 388
    if-eqz v0, :cond_7

    .line 389
    .line 390
    :try_start_2
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 391
    .line 392
    sget-object v11, Lׅ/x92;->х:Landroid/content/IntentFilter;

    .line 393
    .line 394
    invoke-virtual {v0, v5, v11}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    if-eqz v0, :cond_7

    .line 399
    .line 400
    const-string v5, "track"

    .line 401
    .line 402
    invoke-virtual {v0, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    check-cast v0, Landroid/os/Bundle;

    .line 407
    .line 408
    if-eqz v0, :cond_7

    .line 409
    .line 410
    const-string v5, "path"

    .line 411
    .line 412
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v5

    .line 416
    const-string v11, "catUri"

    .line 417
    .line 418
    invoke-virtual {v0, v11}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v11

    .line 422
    check-cast v11, Landroid/net/Uri;

    .line 423
    .line 424
    const-string v12, "id"

    .line 425
    .line 426
    invoke-virtual {v0, v12}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 427
    .line 428
    .line 429
    move-result-wide v12

    .line 430
    iget-object v0, v3, Lׅ/m22;->i:Landroid/net/Uri;

    .line 431
    .line 432
    invoke-virtual {v3}, Lׅ/m22;->X()J

    .line 433
    .line 434
    .line 435
    move-result-wide v14

    .line 436
    cmp-long v16, v12, v14

    .line 437
    .line 438
    if-nez v16, :cond_7

    .line 439
    .line 440
    iget-object v12, v3, Lׅ/m22;->у:Ljava/lang/String;

    .line 441
    .line 442
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v5

    .line 446
    if-eqz v5, :cond_7

    .line 447
    .line 448
    invoke-static {v0, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 452
    if-eqz v0, :cond_7

    .line 453
    .line 454
    goto :goto_4

    .line 455
    :catchall_1
    move-exception v0

    .line 456
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 457
    .line 458
    .line 459
    :cond_7
    invoke-virtual {v1, v2, v8}, Lׅ/u10;->р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v1, v6}, Lׅ/u10;->x(Z)V

    .line 463
    .line 464
    .line 465
    :goto_4
    iput-boolean v6, v1, Lׅ/u10;->Р:Z

    .line 466
    .line 467
    sget-object v0, Lׅ/p20;->f0:Lׅ/mt1;

    .line 468
    .line 469
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 470
    .line 471
    if-eqz v0, :cond_9

    .line 472
    .line 473
    invoke-static {v3}, Lׅ/u10;->Х(Lׅ/m22;)Landroid/content/Intent;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    const-string v5, "fm.last.android.playbackcomplete"

    .line 478
    .line 479
    invoke-virtual {v0, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 480
    .line 481
    .line 482
    if-ltz v8, :cond_8

    .line 483
    .line 484
    const-string v5, "position"

    .line 485
    .line 486
    int-to-long v11, v8

    .line 487
    invoke-virtual {v0, v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 488
    .line 489
    .line 490
    :cond_8
    iget-object v5, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 491
    .line 492
    invoke-virtual {v5, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 493
    .line 494
    .line 495
    const-string v5, "fm.last.android.metachanged"

    .line 496
    .line 497
    invoke-virtual {v0, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 498
    .line 499
    .line 500
    :try_start_3
    iget-object v5, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 501
    .line 502
    invoke-virtual {v5, v0}, Landroid/content/Context;->sendStickyBroadcast(Landroid/content/Intent;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 503
    .line 504
    .line 505
    goto :goto_5

    .line 506
    :catchall_2
    move-exception v0

    .line 507
    invoke-static {v10, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 508
    .line 509
    .line 510
    :cond_9
    :goto_5
    sget-object v0, Lׅ/p20;->g0:Lׅ/mt1;

    .line 511
    .line 512
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 513
    .line 514
    if-eqz v0, :cond_b

    .line 515
    .line 516
    iget-object v0, v1, Lׅ/u10;->X:Lׅ/m22;

    .line 517
    .line 518
    if-ne v0, v3, :cond_a

    .line 519
    .line 520
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 521
    .line 522
    const/4 v5, 0x3

    .line 523
    invoke-virtual {v1, v0, v3, v5}, Lׅ/u10;->х(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/m22;I)Landroid/content/Intent;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    iget-object v5, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 528
    .line 529
    invoke-virtual {v5, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 530
    .line 531
    .line 532
    :cond_a
    if-nez v4, :cond_b

    .line 533
    .line 534
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 535
    .line 536
    invoke-virtual {v1, v0, v3, v6}, Lׅ/u10;->х(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/m22;I)Landroid/content/Intent;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    iget-object v4, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 541
    .line 542
    invoke-virtual {v4, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 543
    .line 544
    .line 545
    :cond_b
    iget-boolean v0, v1, Lׅ/u10;->s:Z

    .line 546
    .line 547
    sget-boolean v4, Lׅ/u10;->D:Z

    .line 548
    .line 549
    if-eqz v4, :cond_d

    .line 550
    .line 551
    sget-object v4, Lׅ/p20;->v:Lׅ/mt1;

    .line 552
    .line 553
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 554
    .line 555
    if-nez v4, :cond_d

    .line 556
    .line 557
    if-nez v0, :cond_d

    .line 558
    .line 559
    iget-object v0, v1, Lׅ/u10;->j:Lcom/maxmpz/widget/StateBus;

    .line 560
    .line 561
    const v4, 0x7f0d035f

    .line 562
    .line 563
    .line 564
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 565
    .line 566
    .line 567
    move-result v0

    .line 568
    if-eqz v0, :cond_c

    .line 569
    .line 570
    goto :goto_6

    .line 571
    :cond_c
    const/4 v0, 0x0

    .line 572
    goto :goto_7

    .line 573
    :cond_d
    :goto_6
    const/4 v0, 0x1

    .line 574
    :goto_7
    xor-int/lit8 v4, v0, 0x1

    .line 575
    .line 576
    invoke-virtual {v1, v3, v2, v4}, Lׅ/u10;->y(Lׅ/m22;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    .line 577
    .line 578
    .line 579
    if-eqz v0, :cond_e

    .line 580
    .line 581
    invoke-virtual {v1, v6, v3}, Lׅ/u10;->K(ILׅ/m22;)Z

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    goto :goto_8

    .line 586
    :cond_e
    iput-boolean v7, v1, Lׅ/u10;->P:Z

    .line 587
    .line 588
    const/4 v0, 0x0

    .line 589
    :goto_8
    if-nez v0, :cond_f

    .line 590
    .line 591
    invoke-virtual {v1, v2, v6}, Lׅ/u10;->H(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Z)V

    .line 592
    .line 593
    .line 594
    :cond_f
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 595
    .line 596
    const/16 v4, 0x18

    .line 597
    .line 598
    if-lt v0, v4, :cond_10

    .line 599
    .line 600
    sget-boolean v0, Lׅ/e12;->X:Z

    .line 601
    .line 602
    iget-object v0, v2, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 603
    .line 604
    invoke-static {v0, v6}, Lׅ/kg;->H(Landroid/app/Service;Z)V

    .line 605
    .line 606
    .line 607
    :cond_10
    iput-object v3, v1, Lׅ/u10;->X:Lׅ/m22;

    .line 608
    .line 609
    return-void

    .line 610
    nop

    .line 611
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Н(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/m22;ZLandroid/content/Intent;)V
    .locals 6

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget v0, p2, Lׅ/m22;->x:I

    .line 4
    .line 5
    iget v1, p2, Lׅ/m22;->y:I

    .line 6
    .line 7
    const-string v2, "id"

    .line 8
    .line 9
    invoke-virtual {p2}, Lׅ/m22;->X()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {p4, v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    sget-object v2, Lׅ/a20;->о:Lׅ/mt1;

    .line 17
    .line 18
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 19
    .line 20
    iget-object v3, p0, Lׅ/u10;->m:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p2, v3, v2}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v3, Lׅ/a20;->b:Lׅ/mt1;

    .line 27
    .line 28
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 29
    .line 30
    iget-object v4, p0, Lׅ/u10;->n:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v4, v3}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    sget-object v4, Lׅ/a20;->a:Lׅ/mt1;

    .line 37
    .line 38
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 39
    .line 40
    iget-object v5, p0, Lׅ/u10;->q:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p2, v5, v4}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-string v5, "artist"

    .line 47
    .line 48
    invoke-virtual {p4, v5, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    const-string v2, "album"

    .line 52
    .line 53
    invoke-virtual {p4, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    const-string v2, "track"

    .line 57
    .line 58
    invoke-virtual {p4, v2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Lׅ/m22;->Н()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    int-to-long v2, v2

    .line 66
    const-string v4, "duration"

    .line 67
    .line 68
    invoke-virtual {p4, v4, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    sget-boolean v2, Lׅ/p31;->В:Z

    .line 72
    .line 73
    if-eqz v2, :cond_0

    .line 74
    .line 75
    const-string v2, "mediaCount"

    .line 76
    .line 77
    invoke-virtual {p4, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    const/4 v2, 0x1

    .line 81
    add-int/2addr v1, v2

    .line 82
    const-string v3, "listPos"

    .line 83
    .line 84
    invoke-virtual {p4, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lׅ/m22;->Н()I

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    int-to-long v3, p2

    .line 92
    const-string p2, "trackLength"

    .line 93
    .line 94
    invoke-virtual {p4, p2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    const-string p2, "listpos"

    .line 98
    .line 99
    int-to-long v3, v1

    .line 100
    invoke-virtual {p4, p2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 101
    .line 102
    .line 103
    const-string p2, "currentSongLoaded"

    .line 104
    .line 105
    invoke-virtual {p4, p2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    const-string p2, "ListPosition"

    .line 109
    .line 110
    invoke-virtual {p4, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    const-string p2, "ListSize"

    .line 114
    .line 115
    int-to-long v0, v0

    .line 116
    invoke-virtual {p4, p2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    const-string p2, "local"

    .line 120
    .line 121
    const/4 v0, 0x0

    .line 122
    invoke-virtual {p4, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    const-string p2, "preparing"

    .line 126
    .line 127
    invoke-virtual {p4, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 128
    .line 129
    .line 130
    const-string p2, "inErrorState"

    .line 131
    .line 132
    invoke-virtual {p4, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 133
    .line 134
    .line 135
    const-string p2, "playstate"

    .line 136
    .line 137
    invoke-virtual {p4, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 138
    .line 139
    .line 140
    const-string p2, "playing"

    .line 141
    .line 142
    invoke-virtual {p4, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 143
    .line 144
    .line 145
    :cond_0
    const-string p2, "scrobbling_source"

    .line 146
    .line 147
    const-string p3, "com.maxmpz.audioplayer"

    .line 148
    .line 149
    invoke-virtual {p4, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 150
    .line 151
    .line 152
    :try_start_0
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 153
    .line 154
    invoke-virtual {p1, p4}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :catchall_0
    move-exception p1

    .line 159
    const-string p2, "ExternalAPI"

    .line 160
    .line 161
    const-string p3, ""

    .line 162
    .line 163
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 164
    .line 165
    .line 166
    return-void
.end method

.method public final О(Lׅ/m22;)V
    .locals 6

    .line 1
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/u10;->q:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v1, v0}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    sget-boolean v2, Lׅ/u10;->t:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget v3, p0, Lׅ/u10;->l:I

    .line 17
    .line 18
    and-int/2addr v3, v1

    .line 19
    if-ne v3, v1, :cond_0

    .line 20
    .line 21
    const-string v3, " "

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    iget-object v3, p0, Lׅ/u10;->O:Lׅ/ul0;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    sget-boolean v2, Lׅ/p31;->x:Z

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/m22;->Н()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget v2, p0, Lׅ/u10;->l:I

    .line 40
    .line 41
    rem-int/lit8 v2, v2, 0x64

    .line 42
    .line 43
    add-int/2addr v2, p1

    .line 44
    int-to-long v4, v2

    .line 45
    const-string p1, "android.media.metadata.DURATION"

    .line 46
    .line 47
    invoke-virtual {v3, p1, v4, v5}, Lׅ/ul0;->о(Ljava/lang/String;J)V

    .line 48
    .line 49
    .line 50
    :cond_1
    const-string p1, "android.media.metadata.TITLE"

    .line 51
    .line 52
    invoke-virtual {v3, p1, v0}, Lׅ/ul0;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget p1, p0, Lׅ/u10;->l:I

    .line 56
    .line 57
    add-int/2addr p1, v1

    .line 58
    iput p1, p0, Lׅ/u10;->l:I

    .line 59
    .line 60
    return-void
.end method

.method public final Р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "ExternalAPI"

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/u10;->O:Lׅ/ul0;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v3, Landroid/support/v4/media/MediaMetadataCompat;

    .line 11
    .line 12
    iget-object v4, v2, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v4, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v3, v4}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v3

    .line 21
    :try_start_1
    invoke-static {v1, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 22
    .line 23
    .line 24
    const-string v3, "android.media.metadata.ALBUM_ART"

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-virtual {v2, v3, v4}, Lׅ/ul0;->O(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, Landroid/support/v4/media/MediaMetadataCompat;

    .line 31
    .line 32
    iget-object v2, v2, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Landroid/os/Bundle;

    .line 35
    .line 36
    invoke-direct {v3, v2}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object p1, p1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 40
    .line 41
    const/16 v2, 0x1e

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {p1, v2, v4, v4, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {p1, v2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catchall_1
    move-exception p1

    .line 53
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    :goto_1
    return-void
.end method

.method public final р(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;I)V
    .locals 6

    .line 1
    new-instance v2, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v0, "com.maxmpz.audioplayer.TRACK_CHANGED"

    .line 4
    .line 5
    invoke-direct {v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/u10;->x:Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    const-string v1, "api"

    .line 14
    .line 15
    const/16 v3, 0x2bc

    .line 16
    .line 17
    invoke-virtual {v2, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    const-string v1, "track"

    .line 21
    .line 22
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    if-gez p2, :cond_0

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    add-int/lit16 p2, p2, 0x1f4

    .line 30
    .line 31
    div-int/lit16 p2, p2, 0x3e8

    .line 32
    .line 33
    :goto_0
    const-string v0, "pos"

    .line 34
    .line 35
    invoke-virtual {v2, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    const-string p2, "ts"

    .line 43
    .line 44
    invoke-virtual {v2, p2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    const/4 v4, 0x0

    .line 49
    const-string v5, "com.maxmpz.audioplayer.TRACK_CHANGED_EXPLICIT"

    .line 50
    .line 51
    move-object v0, p0

    .line 52
    move-object v1, p1

    .line 53
    invoke-virtual/range {v0 .. v5}, Lׅ/u10;->P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;ILׅ/m22;I)V
    .locals 15

    .line 1
    move/from16 v6, p2

    .line 2
    .line 3
    move-object/from16 v7, p3

    .line 4
    .line 5
    move/from16 v8, p4

    .line 6
    .line 7
    new-instance v2, Landroid/content/Intent;

    .line 8
    .line 9
    const-string v0, "com.maxmpz.audioplayer.STATUS_CHANGED"

    .line 10
    .line 11
    invoke-direct {v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "api"

    .line 15
    .line 16
    const/16 v1, 0x2bc

    .line 17
    .line 18
    invoke-virtual {v2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    if-ltz v8, :cond_0

    .line 22
    .line 23
    add-int/lit16 v0, v8, 0x1f4

    .line 24
    .line 25
    div-int/lit16 v0, v0, 0x3e8

    .line 26
    .line 27
    const-string v1, "pos"

    .line 28
    .line 29
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    const-string v3, "ts"

    .line 37
    .line 38
    invoke-virtual {v2, v3, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    const-string v0, "state"

    .line 42
    .line 43
    invoke-virtual {v2, v0, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    const/4 v9, 0x3

    .line 48
    const/4 v10, 0x2

    .line 49
    iget-object v1, p0, Lׅ/u10;->y:Lׅ/v92;

    .line 50
    .line 51
    const-string v4, "paused"

    .line 52
    .line 53
    const-string v5, "status"

    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    const/4 v12, 0x1

    .line 57
    if-eqz v6, :cond_3

    .line 58
    .line 59
    if-eq v6, v12, :cond_2

    .line 60
    .line 61
    if-eq v6, v10, :cond_1

    .line 62
    .line 63
    invoke-virtual {v2, v5, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v4, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    iget-boolean v4, v1, Lׅ/v92;->H:Z

    .line 70
    .line 71
    iput-boolean v11, v1, Lׅ/v92;->H:Z

    .line 72
    .line 73
    iput-object v0, p0, Lׅ/u10;->о:Landroid/content/Intent;

    .line 74
    .line 75
    :goto_0
    move v13, v4

    .line 76
    const/4 v4, 0x0

    .line 77
    const/4 v14, 0x1

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    invoke-virtual {v2, v5, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v4, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 83
    .line 84
    .line 85
    iget-boolean v4, v1, Lׅ/v92;->H:Z

    .line 86
    .line 87
    iput-boolean v11, v1, Lׅ/v92;->H:Z

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    invoke-virtual {v2, v5, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v4, v11}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 94
    .line 95
    .line 96
    iget-boolean v0, v1, Lׅ/v92;->H:Z

    .line 97
    .line 98
    xor-int/lit8 v4, v0, 0x1

    .line 99
    .line 100
    iput-boolean v12, v1, Lׅ/v92;->H:Z

    .line 101
    .line 102
    move v13, v4

    .line 103
    const/4 v4, 0x1

    .line 104
    const/4 v14, 0x0

    .line 105
    goto :goto_1

    .line 106
    :cond_3
    invoke-virtual {v2, v5, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v4, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    iget-boolean v4, v1, Lׅ/v92;->H:Z

    .line 113
    .line 114
    iput-boolean v11, v1, Lׅ/v92;->H:Z

    .line 115
    .line 116
    iput-object v0, p0, Lׅ/u10;->о:Landroid/content/Intent;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 120
    .line 121
    .line 122
    move-result-wide v0

    .line 123
    invoke-virtual {v2, v3, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    const-string v5, "com.maxmpz.audioplayer.STATUS_CHANGED_EXPLICIT"

    .line 128
    .line 129
    move-object v0, p0

    .line 130
    move-object/from16 v1, p1

    .line 131
    .line 132
    invoke-virtual/range {v0 .. v5}, Lׅ/u10;->P(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Landroid/content/Intent;ZZLjava/lang/String;)V

    .line 133
    .line 134
    .line 135
    if-eqz v13, :cond_4

    .line 136
    .line 137
    invoke-virtual {p0, v11}, Lׅ/u10;->x(Z)V

    .line 138
    .line 139
    .line 140
    :cond_4
    if-eqz v7, :cond_c

    .line 141
    .line 142
    sget-object v2, Lׅ/p20;->f0:Lׅ/mt1;

    .line 143
    .line 144
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 145
    .line 146
    if-eqz v2, :cond_9

    .line 147
    .line 148
    const-string v2, "fm.last.android.playbackcomplete"

    .line 149
    .line 150
    if-eqz v6, :cond_7

    .line 151
    .line 152
    if-eq v6, v12, :cond_6

    .line 153
    .line 154
    if-eq v6, v10, :cond_5

    .line 155
    .line 156
    new-instance v3, Landroid/content/Intent;

    .line 157
    .line 158
    invoke-direct {v3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    new-instance v3, Landroid/content/Intent;

    .line 163
    .line 164
    const-string v2, "fm.last.android.playbackpaused"

    .line 165
    .line 166
    invoke-direct {v3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_6
    invoke-static {v7}, Lׅ/u10;->Х(Lׅ/m22;)Landroid/content/Intent;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    if-ltz v8, :cond_8

    .line 175
    .line 176
    const-string v2, "position"

    .line 177
    .line 178
    int-to-long v4, v8

    .line 179
    invoke-virtual {v3, v2, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_7
    new-instance v3, Landroid/content/Intent;

    .line 184
    .line 185
    invoke-direct {v3, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    :cond_8
    :goto_2
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 189
    .line 190
    invoke-virtual {v2, v3}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 191
    .line 192
    .line 193
    :cond_9
    sget-object v2, Lׅ/p20;->g0:Lׅ/mt1;

    .line 194
    .line 195
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 196
    .line 197
    if-eqz v2, :cond_c

    .line 198
    .line 199
    if-eq v6, v12, :cond_b

    .line 200
    .line 201
    if-eq v6, v10, :cond_a

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_a
    const/4 v9, 0x2

    .line 205
    goto :goto_3

    .line 206
    :cond_b
    const/4 v9, 0x1

    .line 207
    :goto_3
    iget-object v2, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 208
    .line 209
    invoke-virtual {p0, v2, v7, v9}, Lׅ/u10;->х(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/m22;I)Landroid/content/Intent;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    iget-object v3, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 214
    .line 215
    invoke-virtual {v3, v2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 216
    .line 217
    .line 218
    :cond_c
    sget-object v2, Lׅ/p20;->e1:Lׅ/mt1;

    .line 219
    .line 220
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 221
    .line 222
    if-eqz v2, :cond_e

    .line 223
    .line 224
    new-instance v2, Landroid/content/Intent;

    .line 225
    .line 226
    const-string v3, "com.android.music.playstatechanged"

    .line 227
    .line 228
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    if-ne v6, v12, :cond_d

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_d
    const/4 v12, 0x0

    .line 235
    :goto_4
    const-string v3, "playing"

    .line 236
    .line 237
    invoke-virtual {v2, v3, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v1, v7, v14, v2}, Lׅ/u10;->Н(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;Lׅ/m22;ZLandroid/content/Intent;)V

    .line 241
    .line 242
    .line 243
    :cond_e
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 244
    .line 245
    const/16 v3, 0x18

    .line 246
    .line 247
    if-lt v2, v3, :cond_f

    .line 248
    .line 249
    sget-boolean v2, Lׅ/e12;->X:Z

    .line 250
    .line 251
    iget-object v1, v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->B:Lcom/maxmpz/audioplayer/player/PlayerService;

    .line 252
    .line 253
    invoke-static {v1, v11}, Lׅ/kg;->H(Landroid/app/Service;Z)V

    .line 254
    .line 255
    .line 256
    :cond_f
    return-void
.end method

.method public final х(Lcom/maxmpz/audioplayer/player/PlayerService;Lׅ/m22;I)Landroid/content/Intent;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/u10;->о:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    const-string v1, "com.adam.aslfms.notify.playstatechanged"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "app-name"

    .line 13
    .line 14
    const-string v2, "Poweramp"

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    const-string v1, "app-package"

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lׅ/u10;->о:Landroid/content/Intent;

    .line 29
    .line 30
    :cond_0
    const-string p1, "state"

    .line 31
    .line 32
    invoke-virtual {v0, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    const-string p1, "Unknown Artist"

    .line 36
    .line 37
    const/4 p3, 0x0

    .line 38
    invoke-virtual {p2, p1, p3}, Lׅ/m22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const-string v1, "artist"

    .line 43
    .line 44
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    const-string p1, "Unknown Album"

    .line 48
    .line 49
    invoke-virtual {p2, p1, p3}, Lׅ/m22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v1, "album"

    .line 54
    .line 55
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    const-string p1, "unknown"

    .line 59
    .line 60
    invoke-virtual {p2, p1, p3}, Lׅ/m22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string p3, "track"

    .line 65
    .line 66
    invoke-virtual {v0, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Lׅ/m22;->Н()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    add-int/lit16 p1, p1, 0x1f4

    .line 74
    .line 75
    div-int/lit16 p1, p1, 0x3e8

    .line 76
    .line 77
    const-string p3, "duration"

    .line 78
    .line 79
    invoke-virtual {v0, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    const-string p1, "track-number"

    .line 83
    .line 84
    iget p2, p2, Lׅ/m22;->С:I

    .line 85
    .line 86
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    const-string p1, "source"

    .line 90
    .line 91
    const-string p2, "P"

    .line 92
    .line 93
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 94
    .line 95
    .line 96
    return-object v0
.end method
