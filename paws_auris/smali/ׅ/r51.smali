.class public final Lׅ/r51;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:J

.field public X:Lׅ/p51;

.field public x:Z

.field public final y:Ljava/util/concurrent/CountDownLatch;

.field public final А:J

.field public final В:Ljava/lang/String;

.field public final Х:Z

.field public final х:Ljava/lang/String;


# direct methods
.method public constructor <init>(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p5, p0, Lׅ/r51;->В:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p1, p0, Lׅ/r51;->B:J

    .line 7
    .line 8
    iput-wide p3, p0, Lׅ/r51;->А:J

    .line 9
    .line 10
    iput-object p6, p0, Lׅ/r51;->A:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p7, p0, Lׅ/r51;->х:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p8, p0, Lׅ/r51;->Х:Z

    .line 15
    .line 16
    sget-object p1, Lׅ/qc0;->B:Lׅ/qc0;

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/r51;->X:Lׅ/p51;

    .line 19
    .line 20
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    invoke-direct {p1, p2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lׅ/r51;->y:Ljava/util/concurrent/CountDownLatch;

    .line 27
    .line 28
    return-void
.end method
