.class public Lcom/hiby/music/sdk/vieweffect/vu/VUData;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final MAX_RECYCLED:I = 0xa

.field private static final gRecyclerLock:Ljava/lang/Object;

.field private static gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

.field private static gRecyclerUsed:I

.field private static logger:Lorg/apache/log4j/Logger;


# instance fields
.field public delta:J

.field public ldata:I

.field private mNext:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

.field protected mRecycled:Z

.field public pts:J

.field public rdata:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/Object;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerLock:Ljava/lang/Object;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    sput v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerUsed:I

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    sput-object v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(IIJJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->ldata:I

    .line 4
    iput p2, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->rdata:I

    .line 5
    iput-wide p3, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->pts:J

    .line 6
    iput-wide p5, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->delta:J

    return-void
.end method

.method private static obtain()Lcom/hiby/music/sdk/vieweffect/vu/VUData;
    .locals 3

    .line 6
    sget-object v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerLock:Ljava/lang/Object;

    monitor-enter v0

    .line 7
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    if-nez v1, :cond_0

    .line 8
    new-instance v1, Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    invoke-direct {v1}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;-><init>()V

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    .line 9
    :cond_0
    iget-object v2, v1, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->mNext:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    sput-object v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 10
    sget v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerUsed:I

    add-int/lit8 v2, v2, -0x1

    sput v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerUsed:I

    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    .line 12
    iput-object v0, v1, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->mNext:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 13
    invoke-virtual {v1}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->prepareForReuse()V

    return-object v1

    .line 14
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static obtain(IIJJ)Lcom/hiby/music/sdk/vieweffect/vu/VUData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->obtain()Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    move-result-object v0

    .line 2
    iput p0, v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->ldata:I

    .line 3
    iput p1, v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->rdata:I

    .line 4
    iput-wide p2, v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->pts:J

    .line 5
    iput-wide p4, v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->delta:J

    return-object v0
.end method


# virtual methods
.method public prepareForReuse()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->mRecycled:Z

    .line 3
    .line 4
    return-void
.end method

.method public final recycle()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->mRecycled:Z

    .line 3
    .line 4
    sget-object v1, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerLock:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter v1

    .line 7
    :try_start_0
    sget v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerUsed:I

    .line 8
    .line 9
    const/16 v3, 0xa

    .line 10
    .line 11
    if-ge v2, v3, :cond_0

    .line 12
    .line 13
    add-int/2addr v2, v0

    .line 14
    sput v2, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerUsed:I

    .line 15
    .line 16
    sget-object v0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->mNext:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 19
    .line 20
    sput-object p0, Lcom/hiby/music/sdk/vieweffect/vu/VUData;->gRecyclerTop:Lcom/hiby/music/sdk/vieweffect/vu/VUData;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    monitor-exit v1

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw v0
.end method
