.class public LJ4/G2;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/G2$e;,
        LJ4/G2$c;,
        LJ4/G2$b;,
        LJ4/G2$d;
    }
.end annotation


# static fields
.field public static final E:LJ4/v4;

.field public static final F:LTf/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTf/r<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public A:Z

.field public final B:LUf/l0;

.field public final C:LUf/l0;

.field public D:Landroid/os/Bundle;

.field public final a:Ljava/lang/Object;

.field public final b:Landroid/net/Uri;

.field public final c:LJ4/G2$c;

.field public final d:LJ4/G2$b;

.field public final e:LJ4/q2$b;

.field public final f:Landroid/content/Context;

.field public final g:LJ4/i4;

.field public final h:LJ4/a3;

.field public final i:Ljava/lang/String;

.field public final j:LJ4/w4;

.field public final k:LJ4/q2;

.field public final l:Landroid/os/Handler;

.field public final m:LC3/g;

.field public final n:LJ4/B2;

.field public final o:Landroid/os/Handler;

.field public final p:Z

.field public final q:Z

.field public final r:LUf/l0;

.field public s:LJ4/m4;

.field public t:LJ4/n4;

.field public final u:Landroid/app/PendingIntent;

.field public v:LJ4/G2$d;

.field public w:LJ4/k3$a;

.field public x:LJ4/n3;

.field public y:Z

.field public final z:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ4/v4;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LJ4/v4;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ4/G2;->E:LJ4/v4;

    .line 8
    .line 9
    new-instance v0, LJ4/D2;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LTf/s;->a(LTf/r;)LTf/r;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, LJ4/G2;->F:LTf/r;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(LJ4/q2;Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/q2$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V
    .locals 12

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "Init "

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " [AndroidXMedia3/1.10.1] ["

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    sget-object v1, LC3/d0;->e:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, "]"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, LJ4/G2;->k:LJ4/q2;

    .line 52
    .line 53
    iput-object p2, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 54
    .line 55
    iput-object p3, p0, LJ4/G2;->i:Ljava/lang/String;

    .line 56
    .line 57
    move-object/from16 v0, p5

    .line 58
    .line 59
    iput-object v0, p0, LJ4/G2;->u:Landroid/app/PendingIntent;

    .line 60
    .line 61
    move-object/from16 v6, p6

    .line 62
    .line 63
    iput-object v6, p0, LJ4/G2;->B:LUf/l0;

    .line 64
    .line 65
    move-object/from16 v7, p7

    .line 66
    .line 67
    iput-object v7, p0, LJ4/G2;->C:LUf/l0;

    .line 68
    .line 69
    move-object/from16 v0, p8

    .line 70
    .line 71
    iput-object v0, p0, LJ4/G2;->r:LUf/l0;

    .line 72
    .line 73
    move-object/from16 v0, p9

    .line 74
    .line 75
    iput-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 76
    .line 77
    move-object/from16 v10, p11

    .line 78
    .line 79
    iput-object v10, p0, LJ4/G2;->D:Landroid/os/Bundle;

    .line 80
    .line 81
    move-object/from16 v0, p12

    .line 82
    .line 83
    iput-object v0, p0, LJ4/G2;->m:LC3/g;

    .line 84
    .line 85
    move/from16 v5, p13

    .line 86
    .line 87
    iput-boolean v5, p0, LJ4/G2;->p:Z

    .line 88
    .line 89
    move/from16 v0, p14

    .line 90
    .line 91
    iput-boolean v0, p0, LJ4/G2;->q:Z

    .line 92
    .line 93
    new-instance v11, LJ4/i4;

    .line 94
    .line 95
    invoke-direct {v11, p0}, LJ4/i4;-><init>(LJ4/G2;)V

    .line 96
    .line 97
    .line 98
    iput-object v11, p0, LJ4/G2;->g:LJ4/i4;

    .line 99
    .line 100
    new-instance v0, Landroid/os/Handler;

    .line 101
    .line 102
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 107
    .line 108
    .line 109
    iput-object v0, p0, LJ4/G2;->o:Landroid/os/Handler;

    .line 110
    .line 111
    invoke-interface/range {p4 .. p4}, Lz3/F;->getApplicationLooper()Landroid/os/Looper;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v3, Landroid/os/Handler;

    .line 116
    .line 117
    invoke-direct {v3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 118
    .line 119
    .line 120
    iput-object v3, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 121
    .line 122
    sget-object v1, LJ4/m4;->H:LJ4/m4;

    .line 123
    .line 124
    iput-object v1, p0, LJ4/G2;->s:LJ4/m4;

    .line 125
    .line 126
    new-instance v1, LJ4/G2$c;

    .line 127
    .line 128
    invoke-direct {v1, p0, v0}, LJ4/G2$c;-><init>(LJ4/G2;Landroid/os/Looper;)V

    .line 129
    .line 130
    .line 131
    iput-object v1, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 132
    .line 133
    new-instance v1, LJ4/G2$b;

    .line 134
    .line 135
    invoke-direct {v1, p0, v0}, LJ4/G2$b;-><init>(LJ4/G2;Landroid/os/Looper;)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, LJ4/G2;->d:LJ4/G2$b;

    .line 139
    .line 140
    invoke-static {p3}, LJ4/G2;->d(Ljava/lang/String;)Landroid/net/Uri;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    iput-object v2, p0, LJ4/G2;->b:Landroid/net/Uri;

    .line 145
    .line 146
    sget-object v9, LJ4/q2$c;->g:Lz3/F$a;

    .line 147
    .line 148
    instance-of p1, p1, LJ4/A1$b;

    .line 149
    .line 150
    if-eqz p1, :cond_0

    .line 151
    .line 152
    sget-object p1, LJ4/q2$c;->f:LJ4/s4;

    .line 153
    .line 154
    :goto_0
    move-object v8, p1

    .line 155
    goto :goto_1

    .line 156
    :cond_0
    sget-object p1, LJ4/q2$c;->e:LJ4/s4;

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :goto_1
    new-instance p1, LJ4/q2$c;

    .line 160
    .line 161
    new-instance v0, LJ4/a3;

    .line 162
    .line 163
    move-object v1, p0

    .line 164
    move-object/from16 v4, p10

    .line 165
    .line 166
    invoke-direct/range {v0 .. v10}, LJ4/a3;-><init>(LJ4/G2;Landroid/net/Uri;Landroid/os/Handler;Landroid/os/Bundle;ZLUf/l0;LUf/l0;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)V

    .line 167
    .line 168
    .line 169
    move-object p3, v3

    .line 170
    iput-object v0, p0, LJ4/G2;->h:LJ4/a3;

    .line 171
    .line 172
    iget-object v0, v0, LJ4/a3;->l:LK4/A;

    .line 173
    .line 174
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 175
    .line 176
    iget-object v0, v0, LK4/A$d;->c:LK4/A$h;

    .line 177
    .line 178
    iget-object v7, v0, LK4/A$h;->b:Landroid/media/session/MediaSession$Token;

    .line 179
    .line 180
    new-instance v0, LJ4/w4;

    .line 181
    .line 182
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    const v2, 0x3c336594

    .line 191
    .line 192
    .line 193
    const/16 v3, 0x9

    .line 194
    .line 195
    move-object/from16 v6, p10

    .line 196
    .line 197
    move-object v5, v11

    .line 198
    invoke-direct/range {v0 .. v7}, LJ4/w4;-><init>(IIILjava/lang/String;LJ4/r;Landroid/os/Bundle;Landroid/media/session/MediaSession$Token;)V

    .line 199
    .line 200
    .line 201
    iput-object v0, p0, LJ4/G2;->j:LJ4/w4;

    .line 202
    .line 203
    new-instance p2, LJ4/n4;

    .line 204
    .line 205
    move-object/from16 v0, p4

    .line 206
    .line 207
    invoke-direct {p2, v0}, Lz3/s;-><init>(Lz3/F;)V

    .line 208
    .line 209
    .line 210
    iput-object p2, p0, LJ4/G2;->t:LJ4/n4;

    .line 211
    .line 212
    new-instance v0, LC3/B;

    .line 213
    .line 214
    const/4 v1, 0x1

    .line 215
    invoke-direct {v0, p0, v1, p2}, LC3/B;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-static {p3, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 219
    .line 220
    .line 221
    const-wide/16 v0, 0xbb8

    .line 222
    .line 223
    iput-wide v0, p0, LJ4/G2;->z:J

    .line 224
    .line 225
    new-instance p2, LJ4/B2;

    .line 226
    .line 227
    const/4 v0, 0x0

    .line 228
    invoke-direct {p2, p0, v0}, LJ4/B2;-><init>(Ljava/lang/Object;I)V

    .line 229
    .line 230
    .line 231
    iput-object p2, p0, LJ4/G2;->n:LJ4/B2;

    .line 232
    .line 233
    new-instance p2, LJ4/C2;

    .line 234
    .line 235
    invoke-direct {p2, p0, v0}, LJ4/C2;-><init>(Ljava/lang/Object;I)V

    .line 236
    .line 237
    .line 238
    invoke-static {p3, p2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 239
    .line 240
    .line 241
    return-void
.end method

.method public static a(LJ4/G2;)V
    .locals 8

    .line 1
    iget-object v1, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-boolean v0, p0, LJ4/G2;->y:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    monitor-exit v1

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    move-object p0, v0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v0, p0, LJ4/G2;->t:LJ4/n4;

    .line 15
    .line 16
    invoke-virtual {v0}, LJ4/n4;->g()LJ4/u4;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v0, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, LJ4/G2;->s:LJ4/m4;

    .line 30
    .line 31
    iget-object v0, v0, LJ4/m4;->c:LJ4/u4;

    .line 32
    .line 33
    invoke-static {v3, v0}, LJ4/k4;->a(LJ4/u4;LJ4/u4;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 40
    .line 41
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 42
    .line 43
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x0

    .line 48
    :goto_0
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-ge v2, v4, :cond_1

    .line 53
    .line 54
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, LJ4/q2$e;

    .line 59
    .line 60
    invoke-virtual {v0, v4}, LJ4/k;->h(LJ4/q2$e;)Lz3/D;

    .line 61
    .line 62
    .line 63
    const/16 v5, 0x10

    .line 64
    .line 65
    invoke-virtual {v0, v4, v5}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    const/16 v6, 0x11

    .line 70
    .line 71
    invoke-virtual {v0, v4, v6}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    new-instance v7, LJ4/w2;

    .line 76
    .line 77
    invoke-direct {v7, v3, v5, v6, v4}, LJ4/w2;-><init>(LJ4/u4;ZZLJ4/q2$e;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v4, v7}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v2, v2, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    :try_start_1
    iget-object v0, p0, LJ4/G2;->h:LJ4/a3;

    .line 87
    .line 88
    iget-object v1, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    const/4 v4, 0x1

    .line 92
    const/4 v5, 0x1

    .line 93
    const/4 v6, 0x0

    .line 94
    invoke-virtual/range {v1 .. v6}, LJ4/a3$d;->b(ILJ4/u4;ZZI)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catch_0
    move-exception v0

    .line 99
    const-string v1, "Exception in using media1 API"

    .line 100
    .line 101
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    :goto_1
    invoke-virtual {p0}, LJ4/G2;->A()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :goto_2
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    throw p0
.end method

.method public static d(Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    new-instance v0, Landroid/net/Uri$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/net/Uri$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "androidx"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "media3.session"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    const-string p0, ""

    .line 21
    .line 22
    :cond_0
    invoke-virtual {v0, p0}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static q(LJ4/q2$e;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LJ4/q2$e;->a:LK4/B$b;

    .line 4
    .line 5
    iget-object p0, p0, LK4/B$b;->a:LK4/B$c;

    .line 6
    .line 7
    iget-object p0, p0, LK4/B$d;->a:Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "com.android.systemui"

    .line 10
    .line 11
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method


# virtual methods
.method public final A()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/G2;->n:LJ4/B2;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v2, p0, LJ4/G2;->q:Z

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    iget-wide v2, p0, LJ4/G2;->z:J

    .line 13
    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    if-lez v4, :cond_1

    .line 19
    .line 20
    iget-object v4, p0, LJ4/G2;->t:LJ4/n4;

    .line 21
    .line 22
    invoke-virtual {v4}, LJ4/n4;->isPlaying()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 29
    .line 30
    invoke-virtual {p0}, LJ4/n4;->isLoading()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-ne v0, p0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "Player callback method is called from a wrong thread. See javadoc of MediaSession for details."

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public final b(Landroid/view/KeyEvent;ZZ)Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/G2;->k:LJ4/q2;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/q2;->a:LJ4/G2;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/G2;->i()LJ4/q2$e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/16 v1, 0x55

    .line 17
    .line 18
    const/16 v2, 0x4f

    .line 19
    .line 20
    if-eq p1, v1, :cond_1

    .line 21
    .line 22
    if-ne p1, v2, :cond_2

    .line 23
    .line 24
    :cond_1
    if-eqz p2, :cond_2

    .line 25
    .line 26
    const/16 p1, 0x57

    .line 27
    .line 28
    :cond_2
    if-eq p1, v2, :cond_7

    .line 29
    .line 30
    const/16 p2, 0x7e

    .line 31
    .line 32
    if-eq p1, p2, :cond_6

    .line 33
    .line 34
    const/16 p2, 0x7f

    .line 35
    .line 36
    if-eq p1, p2, :cond_5

    .line 37
    .line 38
    const/16 p2, 0x110

    .line 39
    .line 40
    if-eq p1, p2, :cond_4

    .line 41
    .line 42
    const/16 p2, 0x111

    .line 43
    .line 44
    if-eq p1, p2, :cond_3

    .line 45
    .line 46
    packed-switch p1, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    :goto_0
    const/4 p0, 0x0

    .line 50
    return p0

    .line 51
    :pswitch_0
    new-instance p1, LC3/c;

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    invoke-direct {p1, p0, p2, v0}, LC3/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_1
    new-instance p1, LC3/d;

    .line 59
    .line 60
    const/4 p2, 0x1

    .line 61
    invoke-direct {p1, p0, p2, v0}, LC3/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    new-instance p1, LC3/e;

    .line 66
    .line 67
    const/4 p2, 0x2

    .line 68
    invoke-direct {p1, p0, p2, v0}, LC3/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    :pswitch_3
    new-instance p1, LJ4/u2;

    .line 73
    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-direct {p1, p0, p2, v0}, LJ4/u2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    :pswitch_4
    new-instance p1, LJ4/w;

    .line 80
    .line 81
    const/4 p2, 0x1

    .line 82
    invoke-direct {p1, p0, p2, v0}, LJ4/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    new-instance p1, LJ4/v;

    .line 87
    .line 88
    const/4 p2, 0x1

    .line 89
    invoke-direct {p1, p0, p2, v0}, LJ4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    new-instance p1, LJ4/t2;

    .line 94
    .line 95
    const/4 p2, 0x0

    .line 96
    invoke-direct {p1, p0, p2, v0}, LJ4/t2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_7
    :pswitch_5
    iget-object p1, p0, LJ4/G2;->t:LJ4/n4;

    .line 101
    .line 102
    invoke-virtual {p1}, LJ4/n4;->getPlayWhenReady()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    new-instance p1, LJ4/E2;

    .line 109
    .line 110
    const/4 p2, 0x0

    .line 111
    invoke-direct {p1, p0, p2, v0}, LJ4/E2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_8
    new-instance p1, LJ4/F2;

    .line 116
    .line 117
    const/4 p2, 0x0

    .line 118
    invoke-direct {p1, p0, p2, v0}, LJ4/F2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    iget-object p2, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 122
    .line 123
    new-instance v1, LJ4/v2;

    .line 124
    .line 125
    invoke-direct {v1, p0, p3, v0, p1}, LJ4/v2;-><init>(LJ4/G2;ZLJ4/q2$e;Ljava/lang/Runnable;)V

    .line 126
    .line 127
    .line 128
    invoke-static {p2, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 129
    .line 130
    .line 131
    const/4 p0, 0x1

    .line 132
    return p0

    .line 133
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_5
        :pswitch_2
        :pswitch_4
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(LK4/A$h;)LJ4/n3;
    .locals 1

    .line 1
    new-instance v0, LJ4/n3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ4/n3;-><init>(LJ4/G2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LJ4/n3;->l(LK4/A$h;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final e(LJ4/q2$e;LJ4/G2$e;)LZf/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/q2$e;",
            "LJ4/G2$e;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    const/16 v1, -0x64

    .line 4
    .line 5
    :try_start_0
    iget-object v2, v0, LJ4/i4;->h:LJ4/k;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, LJ4/k;->j(LJ4/q2$e;)LJ4/q4;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    sget-object p0, LJ4/G2;->E:LJ4/v4;

    .line 14
    .line 15
    invoke-virtual {v2, p0}, LJ4/q4;->a(LJ4/v4;)LJ4/q4$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget v2, p0, LJ4/q4$a;->h:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, LJ4/G2;->n(LJ4/q2$e;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    new-instance p0, LJ4/v4;

    .line 31
    .line 32
    invoke-direct {p0, v1}, LJ4/v4;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    new-instance p0, LJ4/v4;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {p0, v2}, LJ4/v4;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_0
    iget-object v3, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 51
    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-interface {p2, v3, v2}, LJ4/G2$e;->c(LJ4/q2$d;I)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    :cond_2
    return-object p0

    .line 58
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v0, "Exception in "

    .line 61
    .line 62
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, LJ4/v4;

    .line 76
    .line 77
    const/4 p1, -0x1

    .line 78
    invoke-direct {p0, p1}, LJ4/v4;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :catch_1
    iget-object p0, v0, LJ4/i4;->h:LJ4/k;

    .line 87
    .line 88
    invoke-virtual {p0, p1}, LJ4/k;->o(LJ4/q2$e;)V

    .line 89
    .line 90
    .line 91
    new-instance p0, LJ4/v4;

    .line 92
    .line 93
    invoke-direct {p0, v1}, LJ4/v4;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public final f(LJ4/q2$e;LJ4/G2$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LJ4/k;->j(LJ4/q2$e;)LJ4/q4;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, LJ4/q4;->b()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, LJ4/G2;->n(LJ4/q2$e;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    :goto_0
    iget-object v1, p1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 27
    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-interface {p2, v1, p0}, LJ4/G2$e;->c(LJ4/q2$d;I)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v0, "Exception in "

    .line 37
    .line 38
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catch_1
    iget-object p0, v0, LJ4/i4;->h:LJ4/k;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, LJ4/k;->o(LJ4/q2$e;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_2
    return-void
.end method

.method public final g(LJ4/G2$e;)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-ge v2, v3, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, LJ4/q2$e;

    .line 22
    .line 23
    invoke-virtual {p0, v3, p1}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :try_start_0
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 30
    .line 31
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 32
    .line 33
    invoke-interface {p1, p0, v1}, LJ4/G2$e;->c(LJ4/q2$d;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    move-exception p0

    .line 38
    const-string p1, "Exception in using media1 API"

    .line 39
    .line 40
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public h()LUf/l0;
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LJ4/G2;->h:LJ4/a3;

    .line 10
    .line 11
    iget-object v1, v1, LJ4/a3;->e:LJ4/k;

    .line 12
    .line 13
    invoke-virtual {v1}, LJ4/k;->f()LUf/E;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    add-int/2addr v3, v2

    .line 26
    invoke-static {v3}, LUf/E;->u(I)LUf/E$a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-boolean p0, p0, LJ4/G2;->A:Z

    .line 31
    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2, v0}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v1}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    move v3, p0

    .line 47
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-ge v3, v4, :cond_2

    .line 52
    .line 53
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, LJ4/q2$e;

    .line 58
    .line 59
    invoke-static {v4}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-nez v5, :cond_1

    .line 64
    .line 65
    invoke-virtual {v2, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    :goto_1
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-ge p0, v0, :cond_4

    .line 76
    .line 77
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LJ4/q2$e;

    .line 82
    .line 83
    invoke-static {v0}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-nez v3, :cond_3

    .line 88
    .line 89
    invoke-virtual {v2, v0}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    add-int/lit8 p0, p0, 0x1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method public final i()LJ4/q2$e;
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, LJ4/q2$e;

    .line 21
    .line 22
    invoke-virtual {p0, v2}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    return-object v2

    .line 29
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public final j()Landroid/media/session/MediaSession$Token;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 4
    .line 5
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 6
    .line 7
    iget-object p0, p0, LK4/A$d;->c:LK4/A$h;

    .line 8
    .line 9
    iget-object p0, p0, LK4/A$h;->b:Landroid/media/session/MediaSession$Token;

    .line 10
    .line 11
    return-object p0
.end method

.method public final k()LJ4/q2$e;
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/G2;->h:LJ4/a3;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/a3;->e:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-ge v2, v3, :cond_1

    .line 16
    .line 17
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, LJ4/q2$e;

    .line 22
    .line 23
    invoke-static {v3}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    return-object v3

    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p0, p0, LJ4/G2;->g:LJ4/i4;

    .line 34
    .line 35
    iget-object p0, p0, LJ4/i4;->h:LJ4/k;

    .line 36
    .line 37
    invoke-virtual {p0}, LJ4/k;->f()LUf/E;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_1
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-ge v1, v0, :cond_3

    .line 46
    .line 47
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, LJ4/q2$e;

    .line 52
    .line 53
    invoke-static {v0}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method public final l(Lz3/F$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LJ4/H0;

    .line 8
    .line 9
    invoke-direct {v0, p1}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 13
    .line 14
    .line 15
    :try_start_0
    iget-object p1, p0, LJ4/G2;->h:LJ4/a3;

    .line 16
    .line 17
    iget-object p1, p1, LJ4/a3;->h:LJ4/a3$d;

    .line 18
    .line 19
    iget-object p0, p0, LJ4/G2;->s:LJ4/m4;

    .line 20
    .line 21
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 22
    .line 23
    invoke-virtual {p1}, LJ4/a3$d;->l()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    const-string p1, "Exception in using media1 API"

    .line 29
    .line 30
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final m(LJ4/q2$e;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/G2;->w:LJ4/k3$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LJ4/G2;->k:LJ4/q2;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/k3$a;->a(LJ4/q2;)LZf/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-static {v0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    new-instance v1, LJ4/G2$a;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1, p2}, LJ4/G2$a;-><init>(LJ4/G2;LJ4/q2$e;Z)V

    .line 21
    .line 22
    .line 23
    new-instance p1, LJ4/y2;

    .line 24
    .line 25
    invoke-direct {p1, p0}, LJ4/y2;-><init>(LJ4/G2;)V

    .line 26
    .line 27
    .line 28
    new-instance p0, LZf/m$a;

    .line 29
    .line 30
    invoke-direct {p0, v0, v1}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, p0, p1}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public n(LJ4/q2$e;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 12
    .line 13
    iget-object p0, p0, LJ4/a3;->e:LJ4/k;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method public final o(LJ4/q2$e;)Z
    .locals 1

    .line 1
    iget-object v0, p1, LJ4/q2$e;->a:LK4/B$b;

    .line 2
    .line 3
    iget-object v0, v0, LK4/B$b;->a:LK4/B$c;

    .line 4
    .line 5
    iget-object v0, v0, LK4/B$d;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    iget p0, p1, LJ4/q2$e;->b:I

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    new-instance p0, Landroid/os/Bundle;

    .line 25
    .line 26
    iget-object p1, p1, LJ4/q2$e;->e:Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-direct {p0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    const-string p1, "androidx.media3.session.MediaNotificationManager"

    .line 32
    .line 33
    invoke-virtual {p0, p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_0
    return v0
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean p0, p0, LJ4/G2;->y:Z

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
.end method

.method public final r(LJ4/q2$e;LUf/l0;)LZf/q;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->k:LJ4/q2;

    .line 8
    .line 9
    invoke-interface {v0, p0, p1, p2}, LJ4/q2$b;->c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final s(LJ4/q2$e;)LJ4/q2$c;
    .locals 4

    .line 1
    iget-boolean v0, p0, LJ4/G2;->A:Z

    .line 2
    .line 3
    iget-object v1, p0, LJ4/G2;->k:LJ4/q2;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/G2;->h:LJ4/a3;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-static {p1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object p0, LJ4/q2$c;->e:LJ4/s4;

    .line 19
    .line 20
    instance-of p0, v1, LJ4/A1$b;

    .line 21
    .line 22
    iget-object p0, v2, LJ4/a3;->x:LJ4/s4;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object p1, v2, LJ4/a3;->y:Lz3/F$a;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object v0, v2, LJ4/a3;->w:LUf/E;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, v2, LJ4/a3;->w:LUf/E;

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    move-object v0, v1

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    invoke-static {v0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iget-object v0, v2, LJ4/a3;->v:LUf/E;

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    move-object v0, v1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-static {v0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :goto_0
    move-object v3, v1

    .line 63
    move-object v1, v0

    .line 64
    move-object v0, v3

    .line 65
    :goto_1
    new-instance v2, LJ4/q2$c;

    .line 66
    .line 67
    invoke-direct {v2, p0, p1, v1, v0}, LJ4/q2$c;-><init>(LJ4/s4;Lz3/F$a;LUf/E;LUf/E;)V

    .line 68
    .line 69
    .line 70
    return-object v2

    .line 71
    :cond_3
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 72
    .line 73
    invoke-interface {v0, v1, p1}, LJ4/q2$b;->f(LJ4/q2;LJ4/q2$e;)LJ4/q2$c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0, p1}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_7

    .line 82
    .line 83
    const/4 p1, 0x1

    .line 84
    iput-boolean p1, p0, LJ4/G2;->A:Z

    .line 85
    .line 86
    iget-object p0, v0, LJ4/q2$c;->d:LUf/E;

    .line 87
    .line 88
    if-eqz p0, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    iget-object p0, v1, LJ4/q2;->a:LJ4/G2;

    .line 92
    .line 93
    iget-object p0, p0, LJ4/G2;->C:LUf/l0;

    .line 94
    .line 95
    :goto_2
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    iget-object p0, v0, LJ4/q2$c;->c:LUf/E;

    .line 102
    .line 103
    if-eqz p0, :cond_5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    iget-object p0, v1, LJ4/q2;->a:LJ4/G2;

    .line 107
    .line 108
    iget-object p0, p0, LJ4/G2;->B:LUf/l0;

    .line 109
    .line 110
    :goto_3
    iput-object p0, v2, LJ4/a3;->v:LUf/E;

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    iput-object p0, v2, LJ4/a3;->w:LUf/E;

    .line 114
    .line 115
    invoke-virtual {v2}, LJ4/a3;->M()V

    .line 116
    .line 117
    .line 118
    :goto_4
    iget-object p0, v0, LJ4/q2$c;->a:LJ4/s4;

    .line 119
    .line 120
    iget-object p1, v0, LJ4/q2$c;->b:Lz3/F$a;

    .line 121
    .line 122
    invoke-virtual {v2, p0, p1}, LJ4/a3;->J(LJ4/s4;Lz3/F$a;)V

    .line 123
    .line 124
    .line 125
    :cond_7
    return-object v0
.end method

.method public final t(LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->k:LJ4/q2;

    .line 8
    .line 9
    invoke-interface {v0, p0, p1, p2, p3}, LJ4/q2$b;->a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string p1, "Callback.onCustomCommandOnHandler must return non-null future"

    .line 14
    .line 15
    invoke-static {p0, p1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public u(LJ4/q2$e;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ4/G2;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {p1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, LJ4/G2;->A:Z

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 22
    .line 23
    iget-object p0, p0, LJ4/G2;->k:LJ4/q2;

    .line 24
    .line 25
    invoke-interface {v0, p0, p1}, LJ4/q2$b;->j(LJ4/q2;LJ4/q2$e;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final v(LJ4/q2$e;Landroid/content/Intent;)Z
    .locals 10

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "android.intent.extra.KEY_EVENT"

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/view/KeyEvent;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    invoke-virtual {p2}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "android.intent.action.MEDIA_BUTTON"

    .line 33
    .line 34
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    if-eqz v3, :cond_10

    .line 40
    .line 41
    iget-object v3, p0, LJ4/G2;->f:Landroid/content/Context;

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_10

    .line 58
    .line 59
    :cond_1
    if-nez v0, :cond_2

    .line 60
    .line 61
    goto/16 :goto_4

    .line 62
    .line 63
    :cond_2
    invoke-virtual {p0}, LJ4/G2;->B()V

    .line 64
    .line 65
    .line 66
    iget-object v2, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 67
    .line 68
    iget-object v5, p0, LJ4/G2;->k:LJ4/q2;

    .line 69
    .line 70
    invoke-interface {v2, v5, p1, p2}, LJ4/q2$b;->i(LJ4/q2;LJ4/q2$e;Landroid/content/Intent;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getAction()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    const/4 v5, 0x1

    .line 78
    const/16 v6, 0x4f

    .line 79
    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eq p0, v6, :cond_f

    .line 87
    .line 88
    const/16 p1, 0x7e

    .line 89
    .line 90
    if-eq p0, p1, :cond_f

    .line 91
    .line 92
    const/16 p1, 0x7f

    .line 93
    .line 94
    if-eq p0, p1, :cond_f

    .line 95
    .line 96
    const/16 p1, 0x110

    .line 97
    .line 98
    if-eq p0, p1, :cond_f

    .line 99
    .line 100
    const/16 p1, 0x111

    .line 101
    .line 102
    if-eq p0, p1, :cond_f

    .line 103
    .line 104
    packed-switch p0, :pswitch_data_0

    .line 105
    .line 106
    .line 107
    goto/16 :goto_4

    .line 108
    .line 109
    :cond_3
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    const-string v7, "android.software.leanback"

    .line 118
    .line 119
    invoke-virtual {v3, v7}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    iget v7, p1, LJ4/q2$e;->b:I

    .line 124
    .line 125
    const/16 v8, 0x55

    .line 126
    .line 127
    iget-object v9, p0, LJ4/G2;->d:LJ4/G2$b;

    .line 128
    .line 129
    if-eq v2, v6, :cond_5

    .line 130
    .line 131
    if-eq v2, v8, :cond_5

    .line 132
    .line 133
    iget-object p1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 134
    .line 135
    if-eqz p1, :cond_4

    .line 136
    .line 137
    invoke-virtual {v9, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 138
    .line 139
    .line 140
    iget-object p1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 141
    .line 142
    iput-object v1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 143
    .line 144
    move-object v1, p1

    .line 145
    :cond_4
    if-eqz v1, :cond_b

    .line 146
    .line 147
    invoke-static {v9, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_5
    if-nez v3, :cond_9

    .line 152
    .line 153
    if-nez v7, :cond_9

    .line 154
    .line 155
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_6

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    iget-object v3, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 163
    .line 164
    if-eqz v3, :cond_8

    .line 165
    .line 166
    if-eqz v3, :cond_7

    .line 167
    .line 168
    invoke-virtual {v9, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 169
    .line 170
    .line 171
    iput-object v1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 172
    .line 173
    :cond_7
    move p1, v5

    .line 174
    goto :goto_3

    .line 175
    :cond_8
    new-instance p0, LJ4/I2;

    .line 176
    .line 177
    const/4 p2, 0x0

    .line 178
    invoke-direct {p0, v9, p1, v0, p2}, LJ4/I2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    iput-object p0, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 182
    .line 183
    invoke-static {}, Landroid/view/ViewConfiguration;->getDoubleTapTimeout()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    int-to-long p1, p1

    .line 188
    invoke-virtual {v9, p0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 189
    .line 190
    .line 191
    return v5

    .line 192
    :cond_9
    :goto_1
    iget-object p1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 193
    .line 194
    if-eqz p1, :cond_a

    .line 195
    .line 196
    invoke-virtual {v9, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 197
    .line 198
    .line 199
    iget-object p1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 200
    .line 201
    iput-object v1, v9, LJ4/G2$b;->a:LJ4/I2;

    .line 202
    .line 203
    move-object v1, p1

    .line 204
    :cond_a
    if-eqz v1, :cond_b

    .line 205
    .line 206
    invoke-static {v9, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 207
    .line 208
    .line 209
    :cond_b
    :goto_2
    move p1, v4

    .line 210
    :goto_3
    iget-boolean v1, p0, LJ4/G2;->A:Z

    .line 211
    .line 212
    if-nez v1, :cond_e

    .line 213
    .line 214
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 215
    .line 216
    if-eq v2, v8, :cond_c

    .line 217
    .line 218
    if-ne v2, v6, :cond_d

    .line 219
    .line 220
    :cond_c
    if-eqz p1, :cond_d

    .line 221
    .line 222
    invoke-virtual {p0}, LJ4/a3;->x()V

    .line 223
    .line 224
    .line 225
    return v5

    .line 226
    :cond_d
    if-eqz v7, :cond_10

    .line 227
    .line 228
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 229
    .line 230
    iget-object p0, p0, LK4/A;->b:LK4/x;

    .line 231
    .line 232
    iget-object p0, p0, LK4/x;->a:LK4/x$c;

    .line 233
    .line 234
    iget-object p0, p0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 235
    .line 236
    invoke-virtual {p0, v0}, Landroid/media/session/MediaController;->dispatchMediaButtonEvent(Landroid/view/KeyEvent;)Z

    .line 237
    .line 238
    .line 239
    return v5

    .line 240
    :cond_e
    const-string v1, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 241
    .line 242
    invoke-virtual {p2, v1, v4}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    invoke-virtual {v0}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-gtz v1, :cond_f

    .line 251
    .line 252
    invoke-virtual {p0, v0, p1, p2}, LJ4/G2;->b(Landroid/view/KeyEvent;ZZ)Z

    .line 253
    .line 254
    .line 255
    move-result p0

    .line 256
    if-eqz p0, :cond_10

    .line 257
    .line 258
    :cond_f
    :pswitch_0
    return v5

    .line 259
    :cond_10
    :goto_4
    return v4

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final w(LJ4/q2$e;Lz3/F$a;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->k:LJ4/q2;

    .line 8
    .line 9
    invoke-interface {v0, p0, p1, p2}, LJ4/q2$b;->k(LJ4/q2;LJ4/q2$e;Lz3/F$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final x(LJ4/q2$e;LUf/l0;IJ)LZf/q;
    .locals 7

    .line 1
    invoke-virtual {p0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    iget-object v0, p0, LJ4/G2;->e:LJ4/q2$b;

    .line 6
    .line 7
    iget-object v1, p0, LJ4/G2;->k:LJ4/q2;

    .line 8
    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-wide v5, p4

    .line 12
    invoke-interface/range {v0 .. v6}, LJ4/q2$b;->h(LJ4/q2;LJ4/q2$e;LUf/l0;IJ)LZf/q;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final y()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3
    .line 4
    const-string v2, "Release "

    .line 5
    .line 6
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " [AndroidXMedia3/1.10.1] ["

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v2, LC3/d0;->e:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "] ["

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lz3/x;->a:Ljava/util/HashSet;

    .line 36
    .line 37
    const-class v2, Lz3/x;

    .line 38
    .line 39
    monitor-enter v2

    .line 40
    :try_start_0
    sget-object v3, Lz3/x;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 41
    .line 42
    monitor-exit v2

    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, "]"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LJ4/G2;->a:Ljava/lang/Object;

    .line 59
    .line 60
    monitor-enter v1

    .line 61
    :try_start_1
    iget-boolean v2, p0, LJ4/G2;->y:Z

    .line 62
    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    monitor-exit v1

    .line 66
    return-void

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    goto/16 :goto_5

    .line 69
    .line 70
    :cond_0
    const/4 v2, 0x1

    .line 71
    iput-boolean v2, p0, LJ4/G2;->y:Z

    .line 72
    .line 73
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    iget-object v1, p0, LJ4/G2;->d:LJ4/G2$b;

    .line 75
    .line 76
    iget-object v3, v1, LJ4/G2$b;->a:LJ4/I2;

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 82
    .line 83
    .line 84
    iput-object v4, v1, LJ4/G2$b;->a:LJ4/I2;

    .line 85
    .line 86
    :cond_1
    iget-object v1, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 87
    .line 88
    invoke-virtual {v1, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :try_start_2
    iget-object v1, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 92
    .line 93
    new-instance v3, LJ4/s2;

    .line 94
    .line 95
    invoke-direct {v3, p0}, LJ4/s2;-><init>(LJ4/G2;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v1, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catch_0
    move-exception v1

    .line 103
    const-string v3, "Exception thrown while closing"

    .line 104
    .line 105
    invoke-static {v3, v1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :goto_0
    iget-object v1, p0, LJ4/G2;->h:LJ4/a3;

    .line 109
    .line 110
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 111
    .line 112
    iget-object v5, v1, LJ4/a3;->f:LJ4/G2;

    .line 113
    .line 114
    iget-object v6, v1, LJ4/a3;->l:LK4/A;

    .line 115
    .line 116
    const/16 v7, 0x1f

    .line 117
    .line 118
    if-ge v3, v7, :cond_3

    .line 119
    .line 120
    iget-object v3, v1, LJ4/a3;->n:Landroid/content/ComponentName;

    .line 121
    .line 122
    if-nez v3, :cond_2

    .line 123
    .line 124
    iget-object v3, v6, LK4/A;->a:LK4/A$f;

    .line 125
    .line 126
    iget-object v3, v3, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 127
    .line 128
    invoke-virtual {v3, v4}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    new-instance v7, Landroid/content/Intent;

    .line 133
    .line 134
    iget-object v8, v5, LJ4/G2;->b:Landroid/net/Uri;

    .line 135
    .line 136
    const-string v9, "android.intent.action.MEDIA_BUTTON"

    .line 137
    .line 138
    invoke-direct {v7, v9, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    iget-object v3, v5, LJ4/G2;->f:Landroid/content/Context;

    .line 145
    .line 146
    sget v8, LJ4/a3;->z:I

    .line 147
    .line 148
    invoke-static {v3, v0, v7, v8}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    iget-object v7, v6, LK4/A;->a:LK4/A$f;

    .line 153
    .line 154
    iget-object v7, v7, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 155
    .line 156
    invoke-virtual {v7, v3}, Landroid/media/session/MediaSession;->setMediaButtonReceiver(Landroid/app/PendingIntent;)V

    .line 157
    .line 158
    .line 159
    :cond_3
    :goto_1
    iget-object v3, v1, LJ4/a3;->m:LJ4/a3$f;

    .line 160
    .line 161
    if-eqz v3, :cond_4

    .line 162
    .line 163
    iget-object v5, v5, LJ4/G2;->f:Landroid/content/Context;

    .line 164
    .line 165
    invoke-virtual {v5, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 166
    .line 167
    .line 168
    :cond_4
    iget-object v1, v1, LJ4/a3;->k:LJ4/d;

    .line 169
    .line 170
    if-eqz v1, :cond_6

    .line 171
    .line 172
    iget-object v3, v1, LJ4/d;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 173
    .line 174
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-eqz v2, :cond_5

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_5
    new-instance v2, LJ4/a;

    .line 182
    .line 183
    invoke-direct {v2, v1, v0}, LJ4/a;-><init>(Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    iget-object v0, v1, LJ4/d;->c:Ljava/util/concurrent/Executor;

    .line 187
    .line 188
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    :goto_2
    iget-object v0, v6, LK4/A;->a:LK4/A$f;

    .line 192
    .line 193
    iget-object v1, v0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 194
    .line 195
    invoke-virtual {v1}, Landroid/os/RemoteCallbackList;->kill()V

    .line 196
    .line 197
    .line 198
    iget-object v1, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 199
    .line 200
    invoke-virtual {v1, v4}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    .line 201
    .line 202
    .line 203
    iget-object v0, v0, LK4/A$d;->b:LK4/A$d$a;

    .line 204
    .line 205
    iget-object v0, v0, LK4/A$d$a;->g:Ljava/lang/ref/WeakReference;

    .line 206
    .line 207
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->clear()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1}, Landroid/media/session/MediaSession;->release()V

    .line 211
    .line 212
    .line 213
    iget-object p0, p0, LJ4/G2;->g:LJ4/i4;

    .line 214
    .line 215
    iget-object v0, p0, LJ4/i4;->h:LJ4/k;

    .line 216
    .line 217
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_8

    .line 230
    .line 231
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    check-cast v2, LJ4/q2$e;

    .line 236
    .line 237
    invoke-virtual {v0, v2}, LJ4/k;->o(LJ4/q2$e;)V

    .line 238
    .line 239
    .line 240
    iget-object v2, v2, LJ4/q2$e;->d:LJ4/q2$d;

    .line 241
    .line 242
    if-eqz v2, :cond_7

    .line 243
    .line 244
    invoke-interface {v2}, LJ4/q2$d;->B()V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_8
    iget-object v0, p0, LJ4/i4;->i:Ljava/util/Set;

    .line 249
    .line 250
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    :cond_9
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_a

    .line 259
    .line 260
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    check-cast v2, LJ4/q2$e;

    .line 265
    .line 266
    iget-object v2, v2, LJ4/q2$e;->d:LJ4/q2$d;

    .line 267
    .line 268
    if-eqz v2, :cond_9

    .line 269
    .line 270
    invoke-interface {v2}, LJ4/q2$d;->B()V

    .line 271
    .line 272
    .line 273
    goto :goto_4

    .line 274
    :cond_a
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 275
    .line 276
    .line 277
    iget-object p0, p0, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 278
    .line 279
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :goto_5
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 284
    throw p0

    .line 285
    :catchall_1
    move-exception p0

    .line 286
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 287
    throw p0
.end method

.method public final z(LJ4/q2$e;)LJ4/q2$e;
    .locals 1

    .line 1
    iget-boolean v0, p0, LJ4/G2;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LJ4/G2;->i()LJ4/q2$e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    return-object p1
.end method
