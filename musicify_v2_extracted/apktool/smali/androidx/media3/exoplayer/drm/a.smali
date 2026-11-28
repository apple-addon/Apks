.class public final Landroidx/media3/exoplayer/drm/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/a$e;,
        Landroidx/media3/exoplayer/drm/a$a;,
        Landroidx/media3/exoplayer/drm/a$b;,
        Landroidx/media3/exoplayer/drm/a$c;,
        Landroidx/media3/exoplayer/drm/a$d;,
        Landroidx/media3/exoplayer/drm/a$f;
    }
.end annotation


# instance fields
.field public A:Landroidx/media3/exoplayer/drm/p$b;

.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/p$b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/AbstractCollection;

.field public final c:Landroidx/media3/exoplayer/drm/p;

.field public final d:Landroidx/media3/exoplayer/drm/a$a;

.field public final e:Landroidx/media3/exoplayer/drm/a$b;

.field public final f:Z

.field public final g:Z

.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final i:LC3/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/p<",
            "Landroidx/media3/exoplayer/drm/j$a;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LV3/i;

.field public final k:LJ3/R0;

.field public final l:Landroidx/media3/exoplayer/drm/x;

.field public final m:Ljava/util/UUID;

.field public final n:Landroid/os/Looper;

.field public final o:Landroidx/media3/exoplayer/drm/a$e;

.field public final p:Ljava/lang/Object;

.field public q:I

.field public r:I

.field public s:Landroid/os/HandlerThread;

.field public t:Landroidx/media3/exoplayer/drm/a$c;

.field public u:LH3/b;

.field public v:Landroidx/media3/exoplayer/drm/f$a;

.field public w:[B

.field public x:[B

.field public y:Landroidx/media3/exoplayer/drm/p$a;

.field public z:Landroidx/media3/exoplayer/drm/v$a;


# direct methods
.method public constructor <init>(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p;Landroidx/media3/exoplayer/drm/a$a;Landroidx/media3/exoplayer/drm/a$b;Ljava/util/List;ZZ[BLjava/util/HashMap;Landroidx/media3/exoplayer/drm/x;Landroid/os/Looper;LV3/i;LJ3/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 5
    .line 6
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/a;->d:Landroidx/media3/exoplayer/drm/a$a;

    .line 7
    .line 8
    iput-object p4, p0, Landroidx/media3/exoplayer/drm/a;->e:Landroidx/media3/exoplayer/drm/a$b;

    .line 9
    .line 10
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 11
    .line 12
    iput-boolean p6, p0, Landroidx/media3/exoplayer/drm/a;->f:Z

    .line 13
    .line 14
    iput-boolean p7, p0, Landroidx/media3/exoplayer/drm/a;->g:Z

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    const/4 p2, 0x2

    .line 18
    if-eqz p8, :cond_1

    .line 19
    .line 20
    new-instance p3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string p4, "DefaultDrmSession() offlineLicenseKeySetId: "

    .line 23
    .line 24
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget p4, LC3/d0;->a:I

    .line 28
    .line 29
    invoke-static {p8, p2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p4, " hasSchemaData: "

    .line 37
    .line 38
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    if-eqz p5, :cond_0

    .line 42
    .line 43
    const/4 p4, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p4, 0x0

    .line 46
    :goto_0
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-static {p3}, LC3/x;->b(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object p8, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 57
    .line 58
    check-cast p5, Ljava/util/AbstractCollection;

    .line 59
    .line 60
    iput-object p5, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 61
    .line 62
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->a:Ljava/util/List;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 66
    .line 67
    new-instance p1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string p3, "DefaultDrmSession() numOfSchemeDatas: "

    .line 70
    .line 71
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->a:Ljava/util/List;

    .line 93
    .line 94
    :goto_1
    iput-object p9, p0, Landroidx/media3/exoplayer/drm/a;->h:Ljava/util/HashMap;

    .line 95
    .line 96
    iput-object p10, p0, Landroidx/media3/exoplayer/drm/a;->l:Landroidx/media3/exoplayer/drm/x;

    .line 97
    .line 98
    new-instance p1, LC3/p;

    .line 99
    .line 100
    invoke-direct {p1}, LC3/p;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 104
    .line 105
    iput-object p12, p0, Landroidx/media3/exoplayer/drm/a;->j:LV3/i;

    .line 106
    .line 107
    iput-object p13, p0, Landroidx/media3/exoplayer/drm/a;->k:LJ3/R0;

    .line 108
    .line 109
    iput p2, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 110
    .line 111
    iput-object p11, p0, Landroidx/media3/exoplayer/drm/a;->n:Landroid/os/Looper;

    .line 112
    .line 113
    new-instance p1, Landroidx/media3/exoplayer/drm/a$e;

    .line 114
    .line 115
    invoke-direct {p1, p0, p11}, Landroidx/media3/exoplayer/drm/a$e;-><init>(Landroidx/media3/exoplayer/drm/a;Landroid/os/Looper;)V

    .line 116
    .line 117
    .line 118
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->o:Landroidx/media3/exoplayer/drm/a$e;

    .line 119
    .line 120
    new-instance p1, Ljava/lang/Object;

    .line 121
    .line 122
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 123
    .line 124
    .line 125
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 126
    .line 127
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 5
    .line 6
    return-object p0
.end method

.method public final b()LH3/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->u:LH3/b;

    .line 5
    .line 6
    return-object p0
.end method

.method public final c(Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "acquire() IN currReferenceCount: "

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v1, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-gez v0, :cond_0

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "acquire() Session reference count less than zero: "

    .line 31
    .line 32
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget v2, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iput v1, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 48
    .line 49
    :cond_0
    const/4 v0, 0x1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 53
    .line 54
    iget-object v3, v2, LC3/p;->a:Ljava/lang/Object;

    .line 55
    .line 56
    monitor-enter v3

    .line 57
    :try_start_0
    new-instance v4, Ljava/util/ArrayList;

    .line 58
    .line 59
    iget-object v5, v2, LC3/p;->d:Ljava/util/List;

    .line 60
    .line 61
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    iput-object v4, v2, LC3/p;->d:Ljava/util/List;

    .line 72
    .line 73
    iget-object v4, v2, LC3/p;->b:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Ljava/lang/Integer;

    .line 80
    .line 81
    if-nez v4, :cond_1

    .line 82
    .line 83
    new-instance v5, Ljava/util/HashSet;

    .line 84
    .line 85
    iget-object v6, v2, LC3/p;->c:Ljava/util/Set;

    .line 86
    .line 87
    invoke-direct {v5, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iput-object v5, v2, LC3/p;->c:Ljava/util/Set;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_0
    move-exception p0

    .line 101
    goto :goto_2

    .line 102
    :cond_1
    :goto_0
    iget-object v2, v2, LC3/p;->b:Ljava/util/HashMap;

    .line 103
    .line 104
    if-eqz v4, :cond_2

    .line 105
    .line 106
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    add-int/2addr v4, v0

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    move v4, v0

    .line 113
    :goto_1
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-virtual {v2, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    monitor-exit v3

    .line 121
    goto :goto_3

    .line 122
    :goto_2
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    throw p0

    .line 124
    :cond_3
    :goto_3
    iget v2, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 125
    .line 126
    add-int/2addr v2, v0

    .line 127
    iput v2, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 128
    .line 129
    if-ne v2, v0, :cond_5

    .line 130
    .line 131
    iget p1, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 132
    .line 133
    const/4 v2, 0x2

    .line 134
    if-ne p1, v2, :cond_4

    .line 135
    .line 136
    move v1, v0

    .line 137
    :cond_4
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 138
    .line 139
    .line 140
    new-instance p1, Landroid/os/HandlerThread;

    .line 141
    .line 142
    const-string v1, "ExoPlayer:DrmRequestHandler"

    .line 143
    .line 144
    invoke-direct {p1, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->s:Landroid/os/HandlerThread;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 150
    .line 151
    .line 152
    new-instance p1, Landroidx/media3/exoplayer/drm/a$c;

    .line 153
    .line 154
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->s:Landroid/os/HandlerThread;

    .line 155
    .line 156
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-direct {p1, p0, v1}, Landroidx/media3/exoplayer/drm/a$c;-><init>(Landroidx/media3/exoplayer/drm/a;Landroid/os/Looper;)V

    .line 161
    .line 162
    .line 163
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->j()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_6

    .line 170
    .line 171
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/drm/a;->f(Z)V

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_5
    if-eqz p1, :cond_6

    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_6

    .line 182
    .line 183
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 184
    .line 185
    invoke-virtual {v1, p1}, LC3/p;->d(Landroidx/media3/exoplayer/drm/j$a;)I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-ne v1, v0, :cond_6

    .line 190
    .line 191
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/drm/j$a;->c(I)V

    .line 194
    .line 195
    .line 196
    :cond_6
    :goto_4
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->e:Landroidx/media3/exoplayer/drm/a$b;

    .line 197
    .line 198
    check-cast p1, Landroidx/media3/exoplayer/drm/b$f;

    .line 199
    .line 200
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/b$f;->a:Landroidx/media3/exoplayer/drm/b;

    .line 201
    .line 202
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 203
    .line 204
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    cmp-long v0, v0, v2

    .line 210
    .line 211
    if-eqz v0, :cond_7

    .line 212
    .line 213
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->o:Ljava/util/Set;

    .line 214
    .line 215
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_7
    return-void
.end method

.method public final d(Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const-string v1, "release() IN sessionId: "

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 12
    .line 13
    invoke-static {v1}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, " referenceCount: "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v1, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 38
    .line 39
    if-gtz v0, :cond_0

    .line 40
    .line 41
    const-string p0, "release() called on a session that\'s already fully released."

    .line 42
    .line 43
    invoke-static {p0}, LC3/x;->d(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    const/4 v1, 0x1

    .line 48
    sub-int/2addr v0, v1

    .line 49
    iput v0, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    if-nez v0, :cond_1

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    iput v0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 56
    .line 57
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->o:Landroidx/media3/exoplayer/drm/a$e;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 63
    .line 64
    monitor-enter v0

    .line 65
    :try_start_0
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iput-boolean v1, v0, Landroidx/media3/exoplayer/drm/a$c;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 69
    .line 70
    monitor-exit v0

    .line 71
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 72
    .line 73
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->s:Landroid/os/HandlerThread;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 76
    .line 77
    .line 78
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->s:Landroid/os/HandlerThread;

    .line 79
    .line 80
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->u:LH3/b;

    .line 81
    .line 82
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->v:Landroidx/media3/exoplayer/drm/f$a;

    .line 83
    .line 84
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 85
    .line 86
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 87
    .line 88
    monitor-enter v3

    .line 89
    :try_start_1
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 90
    .line 91
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->A:Landroidx/media3/exoplayer/drm/p$b;

    .line 93
    .line 94
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 95
    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 99
    .line 100
    invoke-interface {v3, v0}, Landroidx/media3/exoplayer/drm/p;->closeSession([B)V

    .line 101
    .line 102
    .line 103
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 108
    throw p0

    .line 109
    :catchall_1
    move-exception p0

    .line 110
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 111
    throw p0

    .line 112
    :cond_1
    :goto_0
    if-eqz p1, :cond_4

    .line 113
    .line 114
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 115
    .line 116
    iget-object v3, v0, LC3/p;->a:Ljava/lang/Object;

    .line 117
    .line 118
    monitor-enter v3

    .line 119
    :try_start_4
    iget-object v4, v0, LC3/p;->b:Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    check-cast v4, Ljava/lang/Integer;

    .line 126
    .line 127
    if-nez v4, :cond_2

    .line 128
    .line 129
    monitor-exit v3

    .line 130
    goto :goto_2

    .line 131
    :catchall_2
    move-exception p0

    .line 132
    goto :goto_3

    .line 133
    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    .line 134
    .line 135
    iget-object v6, v0, LC3/p;->d:Ljava/util/List;

    .line 136
    .line 137
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v5, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    iput-object v5, v0, LC3/p;->d:Ljava/util/List;

    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    if-ne v5, v1, :cond_3

    .line 154
    .line 155
    iget-object v4, v0, LC3/p;->b:Ljava/util/HashMap;

    .line 156
    .line 157
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    new-instance v4, Ljava/util/HashSet;

    .line 161
    .line 162
    iget-object v5, v0, LC3/p;->c:Ljava/util/Set;

    .line 163
    .line 164
    invoke-direct {v4, v5}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    iput-object v4, v0, LC3/p;->c:Ljava/util/Set;

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_3
    iget-object v0, v0, LC3/p;->b:Ljava/util/HashMap;

    .line 178
    .line 179
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 180
    .line 181
    .line 182
    move-result v4

    .line 183
    sub-int/2addr v4, v1

    .line 184
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-virtual {v0, p1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    :goto_1
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 192
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 193
    .line 194
    invoke-virtual {v0, p1}, LC3/p;->d(Landroidx/media3/exoplayer/drm/j$a;)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_4

    .line 199
    .line 200
    invoke-virtual {p1}, Landroidx/media3/exoplayer/drm/j$a;->e()V

    .line 201
    .line 202
    .line 203
    goto :goto_4

    .line 204
    :goto_3
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 205
    throw p0

    .line 206
    :cond_4
    :goto_4
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->e:Landroidx/media3/exoplayer/drm/a$b;

    .line 207
    .line 208
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 209
    .line 210
    check-cast p1, Landroidx/media3/exoplayer/drm/b$f;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    new-instance v3, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    const-string v4, "onReferenceCountDecremented() session: "

    .line 218
    .line 219
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/b$f;->a:Landroidx/media3/exoplayer/drm/b;

    .line 233
    .line 234
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    if-ne v0, v1, :cond_5

    .line 240
    .line 241
    iget v5, p1, Landroidx/media3/exoplayer/drm/b;->p:I

    .line 242
    .line 243
    if-lez v5, :cond_5

    .line 244
    .line 245
    iget-wide v5, p1, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 246
    .line 247
    cmp-long v5, v5, v3

    .line 248
    .line 249
    if-eqz v5, :cond_5

    .line 250
    .line 251
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->o:Ljava/util/Set;

    .line 252
    .line 253
    invoke-interface {v0, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 257
    .line 258
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    new-instance v1, LX3/x;

    .line 262
    .line 263
    const/4 v2, 0x1

    .line 264
    invoke-direct {v1, p0, v2}, LX3/x;-><init>(Ljava/lang/Object;I)V

    .line 265
    .line 266
    .line 267
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 268
    .line 269
    .line 270
    move-result-wide v2

    .line 271
    iget-wide v4, p1, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 272
    .line 273
    add-long/2addr v2, v4

    .line 274
    invoke-virtual {v0, v1, p0, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 275
    .line 276
    .line 277
    goto :goto_5

    .line 278
    :cond_5
    if-nez v0, :cond_9

    .line 279
    .line 280
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 281
    .line 282
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->r:Landroidx/media3/exoplayer/drm/a;

    .line 286
    .line 287
    if-ne v0, p0, :cond_6

    .line 288
    .line 289
    iput-object v2, p1, Landroidx/media3/exoplayer/drm/b;->r:Landroidx/media3/exoplayer/drm/a;

    .line 290
    .line 291
    :cond_6
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->s:Landroidx/media3/exoplayer/drm/a;

    .line 292
    .line 293
    if-ne v0, p0, :cond_7

    .line 294
    .line 295
    iput-object v2, p1, Landroidx/media3/exoplayer/drm/b;->s:Landroidx/media3/exoplayer/drm/a;

    .line 296
    .line 297
    :cond_7
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->i:Landroidx/media3/exoplayer/drm/b$e;

    .line 298
    .line 299
    iget-object v5, v0, Landroidx/media3/exoplayer/drm/b$e;->a:Ljava/util/HashSet;

    .line 300
    .line 301
    invoke-virtual {v5, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    iget-object v6, v0, Landroidx/media3/exoplayer/drm/b$e;->b:Landroidx/media3/exoplayer/drm/a;

    .line 305
    .line 306
    if-ne v6, p0, :cond_8

    .line 307
    .line 308
    iput-object v2, v0, Landroidx/media3/exoplayer/drm/b$e;->b:Landroidx/media3/exoplayer/drm/a;

    .line 309
    .line 310
    invoke-virtual {v5}, Ljava/util/HashSet;->isEmpty()Z

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-nez v2, :cond_8

    .line 315
    .line 316
    invoke-virtual {v5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    check-cast v2, Landroidx/media3/exoplayer/drm/a;

    .line 325
    .line 326
    iput-object v2, v0, Landroidx/media3/exoplayer/drm/b$e;->b:Landroidx/media3/exoplayer/drm/a;

    .line 327
    .line 328
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 329
    .line 330
    .line 331
    const-string v0, "provision()"

    .line 332
    .line 333
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    iget-object v0, v2, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 337
    .line 338
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/p;->getProvisionRequest()Landroidx/media3/exoplayer/drm/p$b;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    iput-object v0, v2, Landroidx/media3/exoplayer/drm/a;->A:Landroidx/media3/exoplayer/drm/p$b;

    .line 343
    .line 344
    iget-object v2, v2, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 345
    .line 346
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2, v1, v0, v1}, Landroidx/media3/exoplayer/drm/a$c;->a(ILjava/lang/Object;Z)V

    .line 350
    .line 351
    .line 352
    :cond_8
    iget-wide v0, p1, Landroidx/media3/exoplayer/drm/b;->l:J

    .line 353
    .line 354
    cmp-long v0, v0, v3

    .line 355
    .line 356
    if-eqz v0, :cond_9

    .line 357
    .line 358
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 364
    .line 365
    .line 366
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/b;->o:Ljava/util/Set;

    .line 367
    .line 368
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    :cond_9
    :goto_5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/drm/b;->k()V

    .line 372
    .line 373
    .line 374
    new-instance p1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    const-string v0, "release() OUT referenceCount: "

    .line 377
    .line 378
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    iget p0, p0, Landroidx/media3/exoplayer/drm/a;->r:I

    .line 382
    .line 383
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p0

    .line 390
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    return-void
.end method

.method public final e(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 10
    .line 11
    invoke-interface {p0, p1, v0}, Landroidx/media3/exoplayer/drm/p;->j(Ljava/lang/String;[B)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final f(Z)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3
    .line 4
    const-string v2, "doLicense() isPlaceholderSession: "

    .line 5
    .line 6
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-boolean v2, p0, Landroidx/media3/exoplayer/drm/a;->g:Z

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v2, " allowRetry: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-boolean v1, p0, Landroidx/media3/exoplayer/drm/a;->g:Z

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x0

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 43
    .line 44
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/p;->d()[B

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    array-length v1, v1

    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    :cond_1
    :try_start_0
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 54
    .line 55
    sget v1, LC3/d0;->a:I

    .line 56
    .line 57
    const/4 v1, 0x3

    .line 58
    invoke-virtual {p1, v1, v2, v0}, Landroidx/media3/exoplayer/drm/a$c;->a(ILjava/lang/Object;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catch_0
    move-exception p1

    .line 63
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_6

    .line 67
    .line 68
    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 69
    .line 70
    sget v3, LC3/d0;->a:I

    .line 71
    .line 72
    new-instance v3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v4, "doLicense() mode: 0 sessionId: "

    .line 75
    .line 76
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v1}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v4, " state: "

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget v4, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v3, "doLicense() MODE_PLAYBACK | MODE_QUERY"

    .line 104
    .line 105
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 109
    .line 110
    if-nez v3, :cond_3

    .line 111
    .line 112
    const-string v2, "doLicense() posting keyRequest type KEY_TYPE_STREAMING"

    .line 113
    .line 114
    invoke-static {v2}, LC3/x;->b(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1, v0, p1}, Landroidx/media3/exoplayer/drm/a;->k([BIZ)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    iget v3, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 122
    .line 123
    const/4 v4, 0x4

    .line 124
    if-eq v3, v4, :cond_4

    .line 125
    .line 126
    new-instance v3, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v5, "restoreKeys() sessionId: "

    .line 129
    .line 130
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 134
    .line 135
    invoke-static {v5}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v5, " offlineLicenseKeySetId: "

    .line 143
    .line 144
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 148
    .line 149
    invoke-static {v5}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-static {v3}, LC3/x;->b(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :try_start_1
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 164
    .line 165
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 166
    .line 167
    iget-object v6, p0, Landroidx/media3/exoplayer/drm/a;->x:[B

    .line 168
    .line 169
    invoke-interface {v3, v5, v6}, Landroidx/media3/exoplayer/drm/p;->restoreKeys([B[B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_1 .. :try_end_1} :catch_1

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :catch_1
    move-exception v3

    .line 174
    new-instance v5, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v6, "restoreKeys() error: "

    .line 177
    .line 178
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-static {v5}, LC3/x;->d(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v0, v3}, Landroidx/media3/exoplayer/drm/a;->h(ILjava/lang/Throwable;)V

    .line 196
    .line 197
    .line 198
    const/4 v0, 0x0

    .line 199
    :goto_0
    if-eqz v0, :cond_c

    .line 200
    .line 201
    :cond_4
    sget-object v0, Lz3/k;->e:Ljava/util/UUID;

    .line 202
    .line 203
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 204
    .line 205
    invoke-virtual {v0, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_5

    .line 210
    .line 211
    const-wide v2, 0x7fffffffffffffffL

    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 218
    .line 219
    .line 220
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 221
    .line 222
    if-nez v0, :cond_6

    .line 223
    .line 224
    move-object v0, v2

    .line 225
    goto :goto_1

    .line 226
    :cond_6
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 227
    .line 228
    invoke-interface {v3, v0}, Landroidx/media3/exoplayer/drm/p;->queryKeyStatus([B)Ljava/util/Map;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    :goto_1
    if-nez v0, :cond_7

    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_7
    new-instance v2, Landroid/util/Pair;

    .line 236
    .line 237
    const-string v3, "LicenseDurationRemaining"

    .line 238
    .line 239
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    :try_start_2
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    check-cast v3, Ljava/lang/String;

    .line 249
    .line 250
    if-eqz v3, :cond_8

    .line 251
    .line 252
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 253
    .line 254
    .line 255
    move-result-wide v7
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 256
    goto :goto_2

    .line 257
    :catch_2
    :cond_8
    move-wide v7, v5

    .line 258
    :goto_2
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    const-string v7, "PlaybackDurationRemaining"

    .line 263
    .line 264
    :try_start_3
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    check-cast v0, Ljava/lang/String;

    .line 269
    .line 270
    if-eqz v0, :cond_9

    .line 271
    .line 272
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 273
    .line 274
    .line 275
    move-result-wide v5
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 276
    :catch_3
    :cond_9
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-direct {v2, v3, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    :goto_3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    iget-object v0, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v0, Ljava/lang/Long;

    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 291
    .line 292
    .line 293
    move-result-wide v5

    .line 294
    iget-object v0, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v0, Ljava/lang/Long;

    .line 297
    .line 298
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 299
    .line 300
    .line 301
    move-result-wide v2

    .line 302
    invoke-static {v5, v6, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 303
    .line 304
    .line 305
    move-result-wide v2

    .line 306
    :goto_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    const-string v5, "doLicense() state: "

    .line 309
    .line 310
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    iget v5, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 314
    .line 315
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    const-string v5, " licenseDurationRemainingSec: "

    .line 319
    .line 320
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    const-wide/16 v5, 0x3c

    .line 334
    .line 335
    cmp-long v0, v2, v5

    .line 336
    .line 337
    const/4 v5, 0x2

    .line 338
    if-gtz v0, :cond_a

    .line 339
    .line 340
    new-instance v0, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    const-string v4, "Offline license has expired or will expire soon. Remaining seconds: "

    .line 343
    .line 344
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    const-string v0, "doLicense() posting keyRequest type KEY_TYPE_OFFLINE"

    .line 358
    .line 359
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, v1, v5, p1}, Landroidx/media3/exoplayer/drm/a;->k([BIZ)V

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :cond_a
    const-wide/16 v0, 0x0

    .line 367
    .line 368
    cmp-long p1, v2, v0

    .line 369
    .line 370
    if-gtz p1, :cond_b

    .line 371
    .line 372
    const-string p1, "doLicense() KeysExpiredException ERROR_SOURCE_LICENSE_ACQUISITION"

    .line 373
    .line 374
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    new-instance p1, Landroidx/media3/exoplayer/drm/w;

    .line 378
    .line 379
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p0, v5, p1}, Landroidx/media3/exoplayer/drm/a;->h(ILjava/lang/Throwable;)V

    .line 383
    .line 384
    .line 385
    return-void

    .line 386
    :cond_b
    iput v4, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 387
    .line 388
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 389
    .line 390
    iget-object p1, p0, LC3/p;->a:Ljava/lang/Object;

    .line 391
    .line 392
    monitor-enter p1

    .line 393
    :try_start_4
    iget-object p0, p0, LC3/p;->c:Ljava/util/Set;

    .line 394
    .line 395
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 396
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 401
    .line 402
    .line 403
    move-result p1

    .line 404
    if-eqz p1, :cond_c

    .line 405
    .line 406
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    check-cast p1, Landroidx/media3/exoplayer/drm/j$a;

    .line 411
    .line 412
    invoke-virtual {p1}, Landroidx/media3/exoplayer/drm/j$a;->b()V

    .line 413
    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_c
    :goto_6
    return-void

    .line 417
    :catchall_0
    move-exception p0

    .line 418
    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 419
    throw p0
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget p0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method public final getError()Landroidx/media3/exoplayer/drm/f$a;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->v:Landroidx/media3/exoplayer/drm/f$a;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getState()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget p0, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 5
    .line 6
    return p0
.end method

.method public final h(ILjava/lang/Throwable;)V
    .locals 5

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/f$a;

    .line 2
    .line 3
    instance-of v1, p2, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    move-object p1, p2

    .line 9
    check-cast p1, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, LC3/d0;->x(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {p1}, LC3/d0;->w(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    instance-of v1, p2, Landroid/media/MediaDrmResetException;

    .line 25
    .line 26
    const/16 v3, 0x1776

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    :goto_0
    move p1, v3

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    instance-of v1, p2, Landroid/media/NotProvisionedException;

    .line 33
    .line 34
    const/16 v4, 0x1772

    .line 35
    .line 36
    if-nez v1, :cond_9

    .line 37
    .line 38
    invoke-static {p2}, Landroidx/media3/exoplayer/drm/m;->a(Ljava/lang/Throwable;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    instance-of v1, p2, Landroid/media/DeniedByServerException;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    const/16 p1, 0x1777

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/z;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    const/16 p1, 0x1771

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/b$c;

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    const/16 p1, 0x1773

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_5
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/w;

    .line 67
    .line 68
    if-eqz v1, :cond_6

    .line 69
    .line 70
    const/16 p1, 0x1778

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_6
    if-ne p1, v2, :cond_7

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_7
    const/4 v1, 0x2

    .line 77
    if-ne p1, v1, :cond_8

    .line 78
    .line 79
    const/16 p1, 0x1774

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_8
    const/4 v1, 0x3

    .line 83
    if-ne p1, v1, :cond_a

    .line 84
    .line 85
    :cond_9
    :goto_1
    move p1, v4

    .line 86
    goto :goto_2

    .line 87
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 88
    .line 89
    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 90
    .line 91
    .line 92
    throw p0

    .line 93
    :goto_2
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/drm/f$a;-><init>(ILjava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/a;->v:Landroidx/media3/exoplayer/drm/f$a;

    .line 97
    .line 98
    const-string p1, "DRM session error"

    .line 99
    .line 100
    invoke-static {p1, p2}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    instance-of p1, p2, Ljava/lang/Exception;

    .line 104
    .line 105
    if-eqz p1, :cond_b

    .line 106
    .line 107
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 108
    .line 109
    iget-object v0, p1, LC3/p;->a:Ljava/lang/Object;

    .line 110
    .line 111
    monitor-enter v0

    .line 112
    :try_start_0
    iget-object p1, p1, LC3/p;->c:Ljava/util/Set;

    .line 113
    .line 114
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_d

    .line 124
    .line 125
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Landroidx/media3/exoplayer/drm/j$a;

    .line 130
    .line 131
    move-object v1, p2

    .line 132
    check-cast v1, Ljava/lang/Exception;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/drm/j$a;->d(Ljava/lang/Exception;)V

    .line 135
    .line 136
    .line 137
    goto :goto_3

    .line 138
    :catchall_0
    move-exception p0

    .line 139
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    throw p0

    .line 141
    :cond_b
    instance-of p1, p2, Ljava/lang/Error;

    .line 142
    .line 143
    if-eqz p1, :cond_f

    .line 144
    .line 145
    invoke-static {p2}, Landroidx/media3/exoplayer/drm/m;->b(Ljava/lang/Throwable;)Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_d

    .line 150
    .line 151
    invoke-static {p2}, Landroidx/media3/exoplayer/drm/m;->a(Ljava/lang/Throwable;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_c

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_c
    check-cast p2, Ljava/lang/Error;

    .line 159
    .line 160
    throw p2

    .line 161
    :cond_d
    :goto_4
    iget p1, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 162
    .line 163
    const/4 p2, 0x4

    .line 164
    if-eq p1, p2, :cond_e

    .line 165
    .line 166
    iput v2, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 167
    .line 168
    :cond_e
    return-void

    .line 169
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 170
    .line 171
    const-string p1, "Unexpected Throwable subclass"

    .line 172
    .line 173
    invoke-direct {p0, p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    throw p0
.end method

.method public final i(Ljava/lang/Throwable;Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "onKeysError() msg: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, " thrownByExoMediaDrm: "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    instance-of v0, p1, Landroid/media/NotProvisionedException;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-static {p1}, Landroidx/media3/exoplayer/drm/m;->a(Ljava/lang/Throwable;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    if-eqz p2, :cond_1

    .line 42
    .line 43
    const/4 p2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 p2, 0x2

    .line 46
    :goto_0
    invoke-virtual {p0, p2, p1}, Landroidx/media3/exoplayer/drm/a;->h(ILjava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->d:Landroidx/media3/exoplayer/drm/a$a;

    .line 51
    .line 52
    check-cast p1, Landroidx/media3/exoplayer/drm/b$e;

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/drm/b$e;->b(Landroidx/media3/exoplayer/drm/a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final j()Z
    .locals 5

    .line 1
    const-string v0, "openInternal() OUT sessionId: "

    .line 2
    .line 3
    const-string v1, "openInternal() IN"

    .line 4
    .line 5
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string p0, "openInternal() already opened"

    .line 16
    .line 17
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 22
    .line 23
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/p;->openSession()[B

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 28
    .line 29
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 30
    .line 31
    iget-object v4, p0, Landroidx/media3/exoplayer/drm/a;->k:LJ3/R0;

    .line 32
    .line 33
    invoke-interface {v3, v1, v4}, Landroidx/media3/exoplayer/drm/p;->c([BLJ3/R0;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 37
    .line 38
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 39
    .line 40
    invoke-interface {v1, v3}, Landroidx/media3/exoplayer/drm/p;->h([B)LH3/b;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, Landroidx/media3/exoplayer/drm/a;->u:LH3/b;

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    iput v1, p0, Landroidx/media3/exoplayer/drm/a;->q:I

    .line 48
    .line 49
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->i:LC3/p;

    .line 50
    .line 51
    iget-object v4, v3, LC3/p;->a:Ljava/lang/Object;

    .line 52
    .line 53
    monitor-enter v4
    :try_end_0
    .catch Landroid/media/NotProvisionedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    :try_start_1
    iget-object v3, v3, LC3/p;->c:Ljava/util/Set;

    .line 55
    .line 56
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :try_start_2
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_1

    .line 66
    .line 67
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Landroidx/media3/exoplayer/drm/j$a;

    .line 72
    .line 73
    invoke-virtual {v4, v1}, Landroidx/media3/exoplayer/drm/j$a;->c(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 83
    .line 84
    invoke-static {v0}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v0, "we good STATE_OPENED"

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catch Landroid/media/NotProvisionedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_2 .. :try_end_2} :catch_0

    .line 106
    .line 107
    .line 108
    return v2

    .line 109
    :catch_0
    move-exception v0

    .line 110
    goto :goto_1

    .line 111
    :catch_1
    move-exception v0

    .line 112
    goto :goto_2

    .line 113
    :catchall_0
    move-exception v0

    .line 114
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    :try_start_4
    throw v0
    :try_end_4
    .catch Landroid/media/NotProvisionedException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_4 .. :try_end_4} :catch_0

    .line 116
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string v3, "openInternal() Exception msg: "

    .line 119
    .line 120
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1}, LC3/x;->d(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v0}, Landroidx/media3/exoplayer/drm/m;->a(Ljava/lang/Throwable;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_2

    .line 142
    .line 143
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->d:Landroidx/media3/exoplayer/drm/a$a;

    .line 144
    .line 145
    check-cast v0, Landroidx/media3/exoplayer/drm/b$e;

    .line 146
    .line 147
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/drm/b$e;->b(Landroidx/media3/exoplayer/drm/a;)V

    .line 148
    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_2
    invoke-virtual {p0, v2, v0}, Landroidx/media3/exoplayer/drm/a;->h(ILjava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    const-string v2, "openInternal() NotProvisionedException msg: "

    .line 158
    .line 159
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {v0}, LC3/x;->d(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->d:Landroidx/media3/exoplayer/drm/a$a;

    .line 177
    .line 178
    check-cast v0, Landroidx/media3/exoplayer/drm/b$e;

    .line 179
    .line 180
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/drm/b$e;->b(Landroidx/media3/exoplayer/drm/a;)V

    .line 181
    .line 182
    .line 183
    :goto_3
    const-string p0, "openInternal() OUT not good"

    .line 184
    .line 185
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    const/4 p0, 0x0

    .line 189
    return p0
.end method

.method public final k([BIZ)V
    .locals 10

    .line 1
    const-string v0, " mode: 0"

    .line 2
    .line 3
    const-string v1, "postKeyRequest() sessionId: "

    .line 4
    .line 5
    const-string v2, "postKeyRequest() sessionId: "

    .line 6
    .line 7
    const-string v3, "postKeyRequest() sessionId: "

    .line 8
    .line 9
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 15
    .line 16
    invoke-static {v3}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v3, " type: "

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/a;->t:Landroidx/media3/exoplayer/drm/a$c;

    .line 42
    .line 43
    const/4 v3, 0x2

    .line 44
    invoke-virtual {v0, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_0

    .line 49
    .line 50
    new-instance p1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 56
    .line 57
    invoke-static {p2}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p2, " already have MSG_KEYS request in progress"

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catch_0
    move-exception v0

    .line 78
    move-object p1, v0

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->o:Landroidx/media3/exoplayer/drm/a$e;

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Landroid/os/Handler;->hasMessages(I)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    new-instance p1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 95
    .line 96
    invoke-static {p2}, LC3/d0;->a0([B)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p2, " already have MSG_KEYS response in progress"

    .line 104
    .line 105
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/a;->p:Ljava/lang/Object;

    .line 117
    .line 118
    monitor-enter v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    :try_start_1
    new-instance v2, Landroidx/media3/exoplayer/drm/v$a;

    .line 120
    .line 121
    invoke-direct {v2}, Landroidx/media3/exoplayer/drm/v$a;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object v2, p0, Landroidx/media3/exoplayer/drm/a;->z:Landroidx/media3/exoplayer/drm/v$a;

    .line 125
    .line 126
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 127
    .line 128
    if-eqz v2, :cond_2

    .line 129
    .line 130
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_2
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/a;->a:Ljava/util/List;

    .line 135
    .line 136
    if-eqz v2, :cond_3

    .line 137
    .line 138
    invoke-static {v2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 139
    .line 140
    .line 141
    :cond_3
    :goto_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 142
    :try_start_2
    iget-object v4, p0, Landroidx/media3/exoplayer/drm/a;->c:Landroidx/media3/exoplayer/drm/p;

    .line 143
    .line 144
    iget-object v5, p0, Landroidx/media3/exoplayer/drm/a;->w:[B

    .line 145
    .line 146
    iget-object v7, p0, Landroidx/media3/exoplayer/drm/a;->a:Ljava/util/List;

    .line 147
    .line 148
    iget-object v9, p0, Landroidx/media3/exoplayer/drm/a;->h:Ljava/util/HashMap;

    .line 149
    .line 150
    move-object v6, p1

    .line 151
    move v8, p2

    .line 152
    invoke-interface/range {v4 .. v9}, Landroidx/media3/exoplayer/drm/p;->b([B[BLjava/util/List;ILjava/util/HashMap;)Landroidx/media3/exoplayer/drm/p$a;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 157
    .line 158
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 159
    .line 160
    if-eqz p1, :cond_4

    .line 161
    .line 162
    const-string p1, "postKeyRequest() decorating with offlineSchemeData"

    .line 163
    .line 164
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->m:Ljava/util/UUID;

    .line 168
    .line 169
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 170
    .line 171
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/drm/t;->k(Ljava/util/UUID;Ljava/util/List;)Lz3/p$b;

    .line 172
    .line 173
    .line 174
    new-instance p1, Landroidx/media3/exoplayer/drm/p$a;

    .line 175
    .line 176
    iget-object p2, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 177
    .line 178
    iget-object v1, p2, Landroidx/media3/exoplayer/drm/p$a;->a:[B

    .line 179
    .line 180
    iget-object v2, p2, Landroidx/media3/exoplayer/drm/p$a;->b:Ljava/lang/String;

    .line 181
    .line 182
    iget p2, p2, Landroidx/media3/exoplayer/drm/p$a;->c:I

    .line 183
    .line 184
    iget-object v4, p0, Landroidx/media3/exoplayer/drm/a;->b:Ljava/util/AbstractCollection;

    .line 185
    .line 186
    invoke-direct {p1, p2, v2, v4, v1}, Landroidx/media3/exoplayer/drm/p$a;-><init>(ILjava/lang/String;Ljava/util/List;[B)V

    .line 187
    .line 188
    .line 189
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 190
    .line 191
    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/drm/a;->y:Landroidx/media3/exoplayer/drm/p$a;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, v3, p1, p3}, Landroidx/media3/exoplayer/drm/a$c;->a(ILjava/lang/Object;Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_2 .. :try_end_2} :catch_0

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :catchall_0
    move-exception v0

    .line 201
    move-object p1, v0

    .line 202
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 203
    :try_start_4
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_4 .. :try_end_4} :catch_0

    .line 204
    :goto_1
    const/4 p2, 0x1

    .line 205
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/drm/a;->i(Ljava/lang/Throwable;Z)V

    .line 206
    .line 207
    .line 208
    return-void
.end method

.method public final l()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/a;->n:Landroid/os/Looper;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: "

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, "\nExpected thread: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, v0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method

.method public final playClearSamplesWithoutKeys()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/a;->l()V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Landroidx/media3/exoplayer/drm/a;->f:Z

    .line 5
    .line 6
    return p0
.end method
