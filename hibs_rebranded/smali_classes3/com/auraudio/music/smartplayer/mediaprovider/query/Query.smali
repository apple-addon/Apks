.class public Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sId:J


# instance fields
.field private mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field private mDistinction:Z

.field protected mInfoClz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mQueryId:J

.field private mQueryTag:Ljava/lang/String;

.field protected mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    sput-wide v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->sId:J

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->generateId()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    .line 6
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->generateId()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    return-void
.end method

.method private static declared-synchronized generateId()J
    .locals 5

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-wide v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->sId:J

    .line 5
    .line 6
    const-wide/16 v3, 0x1

    .line 7
    .line 8
    add-long/2addr v3, v1

    .line 9
    sput-wide v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->sId:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-wide v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    monitor-exit v0

    .line 15
    throw v1
.end method


# virtual methods
.method public addAndSetCurrentWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->addAndSetCurrentWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->currentWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->and()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mDistinction:Z

    .line 12
    .line 13
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mDistinction:Z

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 16
    .line 17
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->generateId()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->clone()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 32
    .line 33
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;)Ljava/util/LinkedList;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 54
    .line 55
    iput-object v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-object v0
.end method

.method public distinct()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mDistinction:Z

    .line 3
    .line 4
    return-void
.end method

.method public done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TE;>;"
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public getDataClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public getQueryId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getQueryTag()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryTag:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public or()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->currentWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->or()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->currentWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->orderBy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public queryTag(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mQueryTag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query$WhereContainer;->currentWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
