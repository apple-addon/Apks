.class public LZ4/f;
.super LY4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ4/f$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY4/a<",
        "Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;

    invoke-direct {p0, v0}, LY4/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public synthetic constructor <init>(LZ4/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ4/f;-><init>()V

    return-void
.end method

.method public static b(Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->id:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->path:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->path:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->album:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->album:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumArtist:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->albumArtist:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->name:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->childCount:Ljava/lang/Integer;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->childCount:Ljava/lang/Integer;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->namespace:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;->namespace:Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method

.method public static h()LZ4/f;
    .locals 1

    .line 1
    invoke-static {}, LZ4/f$b;->a()LZ4/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public c()J
    .locals 2

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->e()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d(J)J
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    :try_start_0
    iget-object v2, p0, LY4/a;->b:LS9/a;

    .line 4
    .line 5
    invoke-virtual {v2}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v3, Lcom/auraudio/music/database/entity/jellyfin/f;->l:LS9/m;

    .line 10
    .line 11
    invoke-virtual {v2, v3, p1, p2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    if-nez p2, :cond_0

    .line 26
    .line 27
    :try_start_2
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 28
    .line 29
    .line 30
    return-wide v0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :try_start_3
    iget-object v2, p0, LY4/a;->b:LS9/a;

    .line 34
    .line 35
    invoke-virtual {v2, p2}, LS9/a;->U(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    const-wide/16 v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-wide v2, v0

    .line 45
    :goto_0
    :try_start_4
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 46
    .line 47
    .line 48
    return-wide v2

    .line 49
    :catchall_0
    move-exception p2

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    :try_start_5
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    :try_start_6
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_1
    throw p2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 61
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-wide v0
.end method

.method public e(Ljava/lang/String;)V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/jellyfin/f;->O:LS9/m;

    .line 8
    .line 9
    sget-object v2, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->L2()J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    :try_start_2
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    :try_start_3
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_1
    move-exception p1

    .line 34
    :try_start_4
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 38
    :catch_0
    :goto_1
    return-void
.end method

.method public f(J)J
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/jellyfin/f;->l:LS9/m;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, p2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->L2()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    :try_start_2
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 22
    .line 23
    .line 24
    return-wide v0

    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :catchall_0
    move-exception p2

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    :try_start_3
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_1
    move-exception p1

    .line 35
    :try_start_4
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    throw p2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 39
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    const-wide/16 p1, 0x0

    .line 43
    .line 44
    return-wide p1
.end method

.method public g(Ljava/lang/String;)J
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/jellyfin/f;->l:LS9/m;

    .line 8
    .line 9
    sget-object v2, Lio/objectbox/query/QueryBuilder$b;->a:Lio/objectbox/query/QueryBuilder$b;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->L2()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    :try_start_2
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    .line 25
    .line 26
    return-wide v0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    :try_start_3
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    :try_start_4
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    throw v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 41
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 v0, 0x0

    .line 45
    .line 46
    return-wide v0
.end method

.method public i(Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;)J
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p1}, LZ4/f;->b(Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LY4/a;->b:LS9/a;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LS9/a;->G(Ljava/lang/Object;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public j(IILjava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/database/entity/jellyfin/PlaylistsItem;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/jellyfin/f;->O:LS9/m;

    .line 8
    .line 9
    sget-object v2, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p3, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    sget-object v0, Lcom/auraudio/music/database/entity/jellyfin/f;->h:LS9/m;

    .line 16
    .line 17
    invoke-virtual {p3, v0}, Lio/objectbox/query/QueryBuilder;->z0(LS9/m;)Lio/objectbox/query/QueryBuilder;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 22
    .line 23
    .line 24
    move-result-object p3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    int-to-long v0, p1

    .line 26
    int-to-long p1, p2

    .line 27
    :try_start_1
    invoke-virtual {p3, v0, v1, p1, p2}, Lio/objectbox/query/Query;->B0(JJ)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    :try_start_2
    invoke-virtual {p3}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    if-eqz p3, :cond_0

    .line 39
    .line 40
    :try_start_3
    invoke-virtual {p3}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_1
    move-exception p2

    .line 45
    :try_start_4
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 49
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    new-instance p1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    return-object p1
.end method
