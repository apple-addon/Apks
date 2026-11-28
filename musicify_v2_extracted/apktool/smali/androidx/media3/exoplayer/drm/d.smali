.class public Landroidx/media3/exoplayer/drm/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/l;


# instance fields
.field protected drmConfiguration:Lz3/w$e;

.field protected drmHttpDataSourceFactory:LF3/f$a;

.field protected drmLoadErrorHandlingPolicy:LV3/i;

.field protected final lock:Ljava/lang/Object;

.field protected manager:Landroidx/media3/exoplayer/drm/k;

.field protected userAgent:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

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
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/d;->lock:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public createManager(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Lz3/w$e;->b()Landroid/os/Bundle;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/d;->drmHttpDataSourceFactory:LF3/f$a;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, LF3/p$a;

    .line 15
    .line 16
    invoke-direct {v1}, LF3/p$a;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/d;->userAgent:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v2, v1, LF3/p$a;->b:Ljava/lang/String;

    .line 22
    .line 23
    :goto_0
    new-instance v4, Landroidx/media3/exoplayer/drm/u;

    .line 24
    .line 25
    iget-object v2, p1, Lz3/w$e;->b:Landroid/net/Uri;

    .line 26
    .line 27
    const/4 v10, 0x0

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    move-object v2, v10

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    :goto_1
    iget-boolean v3, p1, Lz3/w$e;->f:Z

    .line 37
    .line 38
    invoke-direct {v4, v2, v3, v1}, Landroidx/media3/exoplayer/drm/u;-><init>(Ljava/lang/String;ZLF3/f$a;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p1, Lz3/w$e;->c:LUf/G;

    .line 42
    .line 43
    iget-object v2, v1, LUf/G;->a:LUf/L;

    .line 44
    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {v1}, LUf/G;->c()LUf/m0$a;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    iput-object v2, v1, LUf/G;->a:LUf/L;

    .line 52
    .line 53
    :cond_2
    invoke-virtual {v2}, LUf/C;->r()LUf/z0;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_3

    .line 62
    .line 63
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Ljava/util/Map$Entry;

    .line 68
    .line 69
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/lang/String;

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-object v5, v4, Landroidx/media3/exoplayer/drm/u;->b:Ljava/util/HashMap;

    .line 88
    .line 89
    monitor-enter v5

    .line 90
    :try_start_0
    iget-object v6, v4, Landroidx/media3/exoplayer/drm/u;->b:Ljava/util/HashMap;

    .line 91
    .line 92
    invoke-virtual {v6, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    monitor-exit v5

    .line 96
    goto :goto_2

    .line 97
    :catchall_0
    move-exception v0

    .line 98
    move-object p0, v0

    .line 99
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    throw p0

    .line 101
    :cond_3
    new-instance v5, Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 104
    .line 105
    .line 106
    sget v1, Lz3/k;->a:I

    .line 107
    .line 108
    new-instance v1, LV3/h;

    .line 109
    .line 110
    const/4 v2, -0x1

    .line 111
    invoke-direct {v1, v2}, LV3/h;-><init>(I)V

    .line 112
    .line 113
    .line 114
    iget-object v3, p1, Lz3/w$e;->a:Ljava/util/UUID;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    iget-boolean v6, p1, Lz3/w$e;->d:Z

    .line 120
    .line 121
    iget-boolean v8, p1, Lz3/w$e;->e:Z

    .line 122
    .line 123
    iget-object v2, p1, Lz3/w$e;->g:LUf/E;

    .line 124
    .line 125
    invoke-static {v2}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    array-length v7, v2

    .line 130
    const/4 v9, 0x0

    .line 131
    move v11, v9

    .line 132
    :goto_3
    if-ge v11, v7, :cond_6

    .line 133
    .line 134
    aget v12, v2, v11

    .line 135
    .line 136
    const/4 v13, 0x2

    .line 137
    if-eq v12, v13, :cond_5

    .line 138
    .line 139
    if-ne v12, v0, :cond_4

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_4
    move v12, v9

    .line 143
    goto :goto_5

    .line 144
    :cond_5
    :goto_4
    move v12, v0

    .line 145
    :goto_5
    invoke-static {v12}, LF3/m;->n(Z)V

    .line 146
    .line 147
    .line 148
    add-int/2addr v11, v0

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    invoke-virtual {v2}, [I->clone()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    move-object v7, v0

    .line 155
    check-cast v7, [I

    .line 156
    .line 157
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/d;->drmLoadErrorHandlingPolicy:LV3/i;

    .line 158
    .line 159
    if-eqz p0, :cond_7

    .line 160
    .line 161
    move-object v9, p0

    .line 162
    goto :goto_6

    .line 163
    :cond_7
    move-object v9, v1

    .line 164
    :goto_6
    new-instance v2, Landroidx/media3/exoplayer/drm/b;

    .line 165
    .line 166
    invoke-direct/range {v2 .. v9}, Landroidx/media3/exoplayer/drm/b;-><init>(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/x;Ljava/util/HashMap;Z[IZLV3/i;)V

    .line 167
    .line 168
    .line 169
    iget-object p0, p1, Lz3/w$e;->h:[B

    .line 170
    .line 171
    if-eqz p0, :cond_8

    .line 172
    .line 173
    array-length p1, p0

    .line 174
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    :cond_8
    iget-object p0, v2, Landroidx/media3/exoplayer/drm/b;->m:Ljava/util/ArrayList;

    .line 179
    .line 180
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    invoke-static {p0}, LF3/m;->y(Z)V

    .line 185
    .line 186
    .line 187
    iput-object v10, v2, Landroidx/media3/exoplayer/drm/b;->v:[B

    .line 188
    .line 189
    return-object v2
.end method

.method public get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lz3/w;->b:Lz3/w$g;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Lz3/w;->b:Lz3/w$g;

    .line 10
    .line 11
    iget-object p1, p1, Lz3/w$g;->c:Lz3/w$e;

    .line 12
    .line 13
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    sget-object p0, Landroidx/media3/exoplayer/drm/k;->a:Landroidx/media3/exoplayer/drm/k$a;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/d;->lock:Ljava/lang/Object;

    .line 22
    .line 23
    monitor-enter v0

    .line 24
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/drm/d;->drmConfiguration:Lz3/w$e;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Lz3/w$e;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/d;->drmConfiguration:Lz3/w$e;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/drm/d;->createManager(Lz3/w$e;)Landroidx/media3/exoplayer/drm/k;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/d;->manager:Landroidx/media3/exoplayer/drm/k;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/d;->manager:Landroidx/media3/exoplayer/drm/k;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    monitor-exit v0

    .line 49
    return-object p0

    .line 50
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p0
.end method

.method public setDrmHttpDataSourceFactory(LF3/f$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/d;->drmHttpDataSourceFactory:LF3/f$a;

    .line 2
    .line 3
    return-void
.end method

.method public setDrmLoadErrorHandlingPolicy(LV3/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/d;->drmLoadErrorHandlingPolicy:LV3/i;

    .line 2
    .line 3
    return-void
.end method

.method public setDrmUserAgent(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/d;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
