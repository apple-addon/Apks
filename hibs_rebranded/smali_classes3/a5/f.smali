.class public La5/f;
.super LY4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La5/f$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY4/a<",
        "Lcom/auraudio/music/database/entity/local/MetaMediaInfo;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    invoke-direct {p0, v0}, LY4/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public synthetic constructor <init>(La5/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La5/f;-><init>()V

    return-void
.end method

.method public static e()La5/f;
    .locals 1

    .line 1
    invoke-static {}, La5/f$b;->a()La5/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/String;)J
    .locals 5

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
    sget-object v3, Lcom/auraudio/music/database/entity/local/g;->o:LS9/m;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-virtual {v2, v3, p1, v4}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    :try_start_2
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 29
    .line 30
    .line 31
    return-wide v0

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    iput-wide v3, v2, Lcom/auraudio/music/database/entity/BaseModel;->deleted_at:J

    .line 39
    .line 40
    iget-object v3, p0, LY4/a;->b:LS9/a;

    .line 41
    .line 42
    invoke-virtual {v3, v2}, LS9/a;->G(Ljava/lang/Object;)J

    .line 43
    .line 44
    .line 45
    move-result-wide v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    :try_start_4
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 47
    .line 48
    .line 49
    return-wide v2

    .line 50
    :catchall_0
    move-exception v2

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    :try_start_5
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_6
    invoke-virtual {v2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    :goto_0
    throw v2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 62
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    return-wide v0
.end method

.method public c()J
    .locals 4

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/local/g;->k0:LS9/m;

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-virtual {v0, v1, v2, v3}, Lio/objectbox/query/QueryBuilder;->Z(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lio/objectbox/query/Query;->L2()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-virtual {v0}, Lio/objectbox/query/Query;->close()V

    .line 26
    .line 27
    .line 28
    return-wide v1
.end method

.method public d(Ljava/lang/String;)J
    .locals 3

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/local/g;->o:LS9/m;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lio/objectbox/query/Query;->L2()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V

    .line 23
    .line 24
    .line 25
    return-wide v0
.end method

.method public f(Ljava/lang/String;Lcom/hiby/music/sdk/MediaInfo;)J
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, La5/f;->h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-wide/16 p1, 0x0

    .line 8
    .line 9
    return-wide p1

    .line 10
    :cond_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 11
    .line 12
    invoke-direct {v0, p2}, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->uri:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    iput-wide p1, v0, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 22
    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    const-wide/32 v1, 0xf731400

    .line 28
    .line 29
    .line 30
    add-long/2addr p1, v1

    .line 31
    iput-wide p1, v0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->expired_at:J

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, v0, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 35
    .line 36
    invoke-virtual {p0}, La5/f;->c()J

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LY4/a;->b:LS9/a;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, LS9/a;->G(Ljava/lang/Object;)J

    .line 42
    .line 43
    .line 44
    move-result-wide p1

    .line 45
    return-wide p1
.end method

.method public g()Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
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
    sget-object v1, Lcom/auraudio/music/database/entity/local/g;->k:LS9/m;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lio/objectbox/query/QueryBuilder;->B0(LS9/m;)Lio/objectbox/query/QueryBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :try_start_1
    invoke-virtual {v0}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    invoke-virtual {v0}, Lio/objectbox/query/Query;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    .line 25
    .line 26
    return-object v1

    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto :goto_1

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    :try_start_3
    invoke-virtual {v0}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    :try_start_4
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    throw v1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 41
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    return-object v0
.end method

.method public h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
    .locals 3

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->L()Lio/objectbox/query/QueryBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/auraudio/music/database/entity/local/g;->o:LS9/m;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    :try_start_1
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_1
    move-exception p1

    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    :goto_0
    throw v0
.end method

.method public i(Ljava/lang/String;Lcom/hiby/music/sdk/MediaInfo;)J
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, La5/f;->h(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaMediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const-wide/16 p1, 0x0

    .line 8
    .line 9
    return-wide p1

    .line 10
    :cond_0
    invoke-virtual {p1, p2}, Lcom/auraudio/music/database/entity/local/MetaMediaInfo;->b(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p1, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 18
    .line 19
    invoke-virtual {p0}, La5/f;->c()J

    .line 20
    .line 21
    .line 22
    iget-object p2, p0, LY4/a;->b:LS9/a;

    .line 23
    .line 24
    invoke-virtual {p2, p1}, LS9/a;->G(Ljava/lang/Object;)J

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method
