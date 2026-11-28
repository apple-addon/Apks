.class public Lcom/maxmpz/audioplayer/decoder/ScanDecode;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public В:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->native_create()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В:J

    .line 9
    .line 10
    return-void
.end method

.method private static native native_create()J
.end method

.method private static native native_release(J)V
.end method

.method private static native native_scan(JLjava/lang/String;III[B)[F
.end method


# virtual methods
.method public final B(Ljava/lang/String;III[B)[F
    .locals 7

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    move v5, p4

    .line 13
    move-object v6, p5

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->native_scan(JLjava/lang/String;III[B)[F

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public final finalize()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final В()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->native_release(J)V

    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/decoder/ScanDecode;->В:J

    .line 13
    .line 14
    :cond_0
    return-void
.end method
