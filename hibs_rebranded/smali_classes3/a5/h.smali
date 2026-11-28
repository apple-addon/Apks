.class public La5/h;
.super LY4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La5/h$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY4/a<",
        "Lcom/auraudio/music/database/entity/local/SmbFav;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/auraudio/music/database/entity/local/SmbFav;

    invoke-direct {p0, v0}, LY4/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public synthetic constructor <init>(La5/h$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La5/h;-><init>()V

    return-void
.end method

.method public static b(Lcom/auraudio/music/database/entity/local/SmbFav;Lcom/auraudio/music/database/entity/local/SmbFav;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->ipAddress:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->username:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->password:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->path:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->port:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/auraudio/music/database/entity/local/SmbFav;->domain:Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method

.method public static g()La5/h;
    .locals 1

    .line 1
    invoke-static {}, La5/h$b;->a()La5/h;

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
    sget-object v3, Lcom/auraudio/music/database/entity/local/h;->h:LS9/m;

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
    check-cast p2, Lcom/auraudio/music/database/entity/local/SmbFav;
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
    :cond_0
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    iput-wide v2, p2, Lcom/auraudio/music/database/entity/BaseModel;->deleted_at:J

    .line 36
    .line 37
    iget-object v2, p0, LY4/a;->b:LS9/a;

    .line 38
    .line 39
    invoke-virtual {v2, p2}, LS9/a;->G(Ljava/lang/Object;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 43
    :try_start_4
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 44
    .line 45
    .line 46
    return-wide v2

    .line 47
    :catchall_0
    move-exception p2

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    :try_start_5
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    :try_start_6
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_0
    throw p2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 59
    :catch_0
    return-wide v0
.end method

.method public e()V
    .locals 1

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
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lio/objectbox/query/Query;->L2()J

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lio/objectbox/query/Query;->close()V

    .line 15
    .line 16
    .line 17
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
    sget-object v1, Lcom/auraudio/music/database/entity/local/h;->h:LS9/m;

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
    :catchall_0
    move-exception p2

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    :try_start_3
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    :try_start_4
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_0
    throw p2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 37
    :catch_0
    const-wide/16 p1, 0x0

    .line 38
    .line 39
    return-wide p1
.end method

.method public h(Lcom/auraudio/music/database/entity/local/SmbFav;)J
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    invoke-virtual {p0, v1, v2, v0}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-wide v1

    .line 12
    :cond_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/SmbFav;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, p1}, La5/h;->b(Lcom/auraudio/music/database/entity/local/SmbFav;Lcom/auraudio/music/database/entity/local/SmbFav;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    iput-wide v1, v0, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, v0, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 28
    .line 29
    iget-object p1, p0, LY4/a;->b:LS9/a;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, LS9/a;->G(Ljava/lang/Object;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0
.end method

.method public i(Lcom/auraudio/music/database/entity/local/SmbFav;)J
    .locals 5

    .line 1
    iget-wide v0, p1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_1

    .line 8
    .line 9
    iget-object v0, p1, Lcom/auraudio/music/database/entity/local/SmbFav;->name:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v2, v3, v0}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-wide v2

    .line 18
    :cond_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 19
    .line 20
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/SmbFav;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    iput-boolean v1, v0, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v4, 0x0

    .line 28
    invoke-virtual {p0, v0, v1, v4}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    if-nez v0, :cond_2

    .line 33
    .line 34
    return-wide v2

    .line 35
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    iput-wide v1, v0, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 40
    .line 41
    invoke-static {v0, p1}, La5/h;->b(Lcom/auraudio/music/database/entity/local/SmbFav;Lcom/auraudio/music/database/entity/local/SmbFav;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LY4/a;->b:LS9/a;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, LS9/a;->G(Ljava/lang/Object;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    return-wide v0
.end method

.method public j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;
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
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    cmp-long v3, p1, v1

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    sget-object v1, Lcom/auraudio/music/database/entity/local/h;->h:LS9/m;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1, p2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    if-eqz p3, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/auraudio/music/database/entity/local/h;->o:LS9/m;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    invoke-virtual {v0, p1, p3, p2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_1
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 37
    .line 38
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V

    .line 39
    .line 40
    .line 41
    return-object p2
.end method

.method public k(II)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/database/entity/local/SmbFav;",
            ">;"
        }
    .end annotation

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
    sget-object v1, Lcom/auraudio/music/database/entity/local/h;->l:LS9/m;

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

    .line 17
    int-to-long v1, p1

    .line 18
    int-to-long p1, p2

    .line 19
    invoke-virtual {v0, v1, v2, p1, p2}, Lio/objectbox/query/Query;->B0(JJ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0}, Lio/objectbox/query/Query;->close()V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public l(JLcom/auraudio/music/database/entity/local/SmbFav;)J
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, La5/h;->j(JLjava/lang/String;)Lcom/auraudio/music/database/entity/local/SmbFav;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const-wide/16 p1, 0x0

    .line 9
    .line 10
    return-wide p1

    .line 11
    :cond_0
    invoke-static {p1, p3}, La5/h;->b(Lcom/auraudio/music/database/entity/local/SmbFav;Lcom/auraudio/music/database/entity/local/SmbFav;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 15
    .line 16
    .line 17
    move-result-wide p2

    .line 18
    iput-wide p2, p1, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 19
    .line 20
    iget-object p2, p0, LY4/a;->b:LS9/a;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, LS9/a;->G(Ljava/lang/Object;)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method
