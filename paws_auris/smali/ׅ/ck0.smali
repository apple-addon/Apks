.class public final Lׅ/ck0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:J

.field public B:I

.field public А:J

.field public В:I

.field public final synthetic х:Lׅ/dk0;


# direct methods
.method public constructor <init>(Lׅ/dk0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ck0;->х:Lׅ/dk0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(J)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lׅ/ck0;->A:J

    .line 3
    .line 4
    add-long/2addr v0, p1

    .line 5
    iput-wide v0, p0, Lׅ/ck0;->A:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method
