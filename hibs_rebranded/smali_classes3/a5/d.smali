.class public La5/d;
.super LY4/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La5/d$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY4/a<",
        "Lcom/auraudio/music/database/entity/local/AudioModel;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-class v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    invoke-direct {p0, v0}, LY4/a;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public synthetic constructor <init>(La5/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, La5/d;-><init>()V

    return-void
.end method

.method public static b(Lcom/auraudio/music/database/entity/local/AudioModel;Lcom/auraudio/music/database/entity/local/AudioModel;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcEncoding:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcEncoding:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p0, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public static c()La5/d;
    .locals 1

    .line 1
    invoke-static {}, La5/d$b;->a()La5/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public d(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;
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

.method public e(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, La5/d;->f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, La5/d;->d(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-static {p1, v0}, La5/d;->b(Lcom/auraudio/music/database/entity/local/AudioModel;Lcom/auraudio/music/database/entity/local/AudioModel;)V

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

.method public f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;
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
    sget-object p1, Lcom/auraudio/music/database/entity/local/d;->h:LS9/m;

    .line 16
    .line 17
    invoke-virtual {v0, p1, v1, v2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    sget-object v3, Lcom/auraudio/music/database/entity/local/d;->o:LS9/m;

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/music/database/entity/local/d;->q:LS9/m;

    .line 36
    .line 37
    invoke-virtual {v0, v1, p1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lio/objectbox/query/QueryBuilder;->g()Lio/objectbox/query/Query;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lio/objectbox/query/Query;->I0()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 49
    .line 50
    invoke-virtual {p1}, Lio/objectbox/query/Query;->close()V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public g(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, La5/d;->f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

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
    invoke-static {p1, v0}, La5/d;->b(Lcom/auraudio/music/database/entity/local/AudioModel;Lcom/auraudio/music/database/entity/local/AudioModel;)V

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
