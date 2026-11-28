.class public Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/meta/MetaGetter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MetaGetTask"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;
    }
.end annotation


# static fields
.field private static final MAX_RETRY_TIMES:I = 0x3


# instance fields
.field private createdAt:J

.field private getMediaInfoImpl:Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;

.field private ignoreDb:Z

.field private isForce:Z

.field private lastAt:J

.field private metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

.field private retryTimes:I

.field private uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 5
    iput-boolean p2, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->ignoreDb:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZZ)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;-><init>(Ljava/lang/String;Z)V

    .line 7
    iput-boolean p3, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->isForce:Z

    return-void
.end method

.method public static synthetic access$1100(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->ignoreDb:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1200(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->isForce:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->getMediaInfoImpl:Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$602(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->lastAt:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$708(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->retryTimes:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->retryTimes:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$800(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->createdAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$802(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->createdAt:J

    .line 2
    .line 3
    return-wide p1
.end method


# virtual methods
.method public allowRetry()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->retryTimes:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    check-cast p1, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public getCreatedAt()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->createdAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLastAt()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->lastAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRetryTimes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->retryTimes:I

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public setCreatedAt(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->createdAt:J

    .line 2
    .line 3
    return-void
.end method

.method public setGetMediaInfoImpl(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->getMediaInfoImpl:Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask$IGetMediaInfo;

    .line 2
    .line 3
    return-void
.end method

.method public setLastAt(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->lastAt:J

    .line 2
    .line 3
    return-void
.end method

.method public setRetryTimes(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->retryTimes:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MetaGetTask{uri=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;->uri:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const/16 v1, 0x7d

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method
