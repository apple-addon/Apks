.class public Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lja/l<",
        "+",
        "Ljava/lang/Throwable;",
        ">;",
        "Lja/l<",
        "*>;>;"
    }
.end annotation


# instance fields
.field private count:I

.field private delay:J

.field private increaseDelay:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x3

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->count:I

    const-wide/16 v0, 0xbb8

    .line 3
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->delay:J

    .line 4
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->increaseDelay:J

    return-void
.end method

.method public constructor <init>(IJ)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0xbb8

    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->increaseDelay:J

    .line 7
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->count:I

    .line 8
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->delay:J

    return-void
.end method

.method public constructor <init>(IJJ)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->count:I

    .line 11
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->delay:J

    .line 12
    iput-wide p4, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->increaseDelay:J

    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->count:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->delay:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->increaseDelay:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public apply(Lja/l;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->count:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    .line 3
    invoke-static {v1, v0}, Lja/l;->H4(II)Lja/l;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)V

    invoke-virtual {p1, v0, v1}, Lja/l;->D8(Lorg/reactivestreams/Publisher;Lra/c;)Lja/l;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)V

    .line 4
    invoke-virtual {p1, v0}, Lja/l;->l2(Lra/o;)Lja/l;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lja/l;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->apply(Lja/l;)Lja/l;

    move-result-object p1

    return-object p1
.end method
