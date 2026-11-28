.class public La5/g;
.super LY4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La5/g$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY4/a<",
        "Lcom/auraudio/music/database/entity/local/MetaFileModel;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;

    invoke-direct {p0, v0}, LY4/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public synthetic constructor <init>(La5/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La5/g;-><init>()V

    return-void
.end method

.method public static c(Lcom/auraudio/music/database/entity/local/MetaFileModel;Lcom/auraudio/music/database/entity/local/MetaFileModel;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/database/entity/local/MetaFileModel;->filePath:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p0, p1, Lcom/auraudio/music/database/entity/local/MetaFileModel;->filePath:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public static f()La5/g;
    .locals 1

    .line 1
    invoke-static {}, La5/g$b;->a()La5/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS9/a;->V()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()J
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

.method public e(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, La5/g;->i(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 8
    .line 9
    iget-wide v1, p1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, LS9/a;->T(J)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return-object p1
.end method

.method public g(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    .locals 1

    .line 1
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS9/a;->G(Ljava/lang/Object;)J

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public h(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, La5/g;->j(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, La5/g;->g(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p1, v0}, La5/g;->c(Lcom/auraudio/music/database/entity/local/MetaFileModel;Lcom/auraudio/music/database/entity/local/MetaFileModel;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    iput-wide v1, v0, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 20
    .line 21
    iget-object p1, p0, LY4/a;->b:LS9/a;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LS9/a;->G(Ljava/lang/Object;)J

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public i(Ljava/lang/String;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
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
    sget-object v1, Lcom/auraudio/music/database/entity/local/f;->o:LS9/m;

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
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 23
    .line 24
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->j()V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method

.method public j(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    .locals 6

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
    iget-wide v1, p1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v1, v3

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    sget-object p1, Lcom/auraudio/music/database/entity/local/f;->h:LS9/m;

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1, v2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/MetaFileModel;->filePath:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/music/database/entity/local/f;->o:LS9/m;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 40
    .line 41
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method

.method public k(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, La5/g;->j(Lcom/auraudio/music/database/entity/local/MetaFileModel;)Lcom/auraudio/music/database/entity/local/MetaFileModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {p1, v0}, La5/g;->c(Lcom/auraudio/music/database/entity/local/MetaFileModel;Lcom/auraudio/music/database/entity/local/MetaFileModel;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iput-wide v2, v0, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 17
    .line 18
    iget-object v0, p0, LY4/a;->b:LS9/a;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LS9/a;->G(Ljava/lang/Object;)J

    .line 21
    .line 22
    .line 23
    return-object v1
.end method
