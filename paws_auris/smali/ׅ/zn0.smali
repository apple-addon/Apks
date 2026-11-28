.class public abstract Lׅ/zn0;
.super Lׅ/ce;
.source "_"


# instance fields
.field public B:J


# direct methods
.method public constructor <init>(Lׅ/k30;Lׅ/x40;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lׅ/ce;-><init>(Lׅ/k30;)V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget p1, p2, Lׅ/x40;->X:I

    .line 9
    .line 10
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    iput p1, p2, Lׅ/x40;->X:I

    .line 13
    .line 14
    iget-object p1, p2, Lׅ/x40;->A:Ljava/nio/MappedByteBuffer;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/lit8 v2, v2, -0xc

    .line 27
    .line 28
    if-le p2, v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getLong()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    :cond_1
    :goto_0
    iput-wide v0, p0, Lׅ/zn0;->B:J

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final x()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-wide v0, p0, Lׅ/zn0;->B:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final y()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lׅ/zn0;->у(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Long;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    :goto_1
    invoke-virtual {p0, v0, v1}, Lׅ/zn0;->у(J)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final у(J)V
    .locals 3

    .line 1
    iget-wide v0, p0, Lׅ/zn0;->B:J

    .line 2
    .line 3
    cmp-long v2, v0, p1

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, Lׅ/zn0;->B:J

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/k30;

    .line 10
    .line 11
    invoke-virtual {p1}, Lׅ/k30;->А()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
