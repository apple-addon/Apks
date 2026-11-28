.class public LV3/p;
.super LV3/u;
.source "SourceFile"


# instance fields
.field public final a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV3/u;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LV3/p;->a:J

    .line 5
    .line 6
    return-void
.end method

.method public static u1(J)LV3/p;
    .locals 1

    .line 1
    new-instance v0, LV3/p;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LV3/p;-><init>(J)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public E0()F
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    long-to-float v0, v0

    .line 4
    return v0
.end method

.method public M0()I
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    return v1
.end method

.method public V(Z)Z
    .locals 4

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p1, v0, v2

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public V0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public W0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public d0()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LA3/j;->x(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public d1()J
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public e1()Ljava/lang/Number;
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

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

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, LV3/p;

    .line 10
    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    check-cast p1, LV3/p;

    .line 14
    .line 15
    iget-wide v2, p1, LV3/p;->a:J

    .line 16
    .line 17
    iget-wide v4, p0, LV3/p;->a:J

    .line 18
    .line 19
    cmp-long p1, v2, v4

    .line 20
    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v0, 0x0

    .line 25
    :goto_0
    return v0

    .line 26
    :cond_3
    return v1
.end method

.method public h0()Ljava/math/BigInteger;
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    long-to-int v2, v0

    .line 4
    const/16 v3, 0x20

    .line 5
    .line 6
    shr-long/2addr v0, v3

    .line 7
    long-to-int v1, v0

    .line 8
    xor-int v0, v2, v1

    .line 9
    .line 10
    return v0
.end method

.method public i()Lcom/fasterxml/jackson/core/l$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/l$b;->b:Lcom/fasterxml/jackson/core/l$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lcom/fasterxml/jackson/core/i;->s3(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k0()Z
    .locals 5

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    const-wide/32 v2, -0x80000000

    .line 4
    .line 5
    .line 6
    cmp-long v4, v0, v2

    .line 7
    .line 8
    if-ltz v4, :cond_0

    .line 9
    .line 10
    const-wide/32 v2, 0x7fffffff

    .line 11
    .line 12
    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-gtz v4, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public l()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m0()Ljava/math/BigDecimal;
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/math/BigDecimal;->valueOf(J)Ljava/math/BigDecimal;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n1()S
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    int-to-short v0, v1

    .line 5
    return v0
.end method

.method public o0()D
    .locals 2

    .line 1
    iget-wide v0, p0, LV3/p;->a:J

    .line 2
    .line 3
    long-to-double v0, v0

    .line 4
    return-wide v0
.end method
