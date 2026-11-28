.class public final Lׅ/qe2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/concurrent/atomic/AtomicInteger;

.field public B:J

.field public А:J

.field public final В:J

.field public final х:I


# direct methods
.method public constructor <init>(Lׅ/k30;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Lׅ/k30;->В:I

    .line 5
    .line 6
    iput p1, p0, Lׅ/qe2;->х:I

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Lׅ/qe2;->В:J

    .line 13
    .line 14
    iput-wide v0, p0, Lׅ/qe2;->B:J

    .line 15
    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/qe2;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    .line 24
    return-void
.end method
