.class public final Laa/e;
.super LX9/t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Laa/e$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LX9/t;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static A(LX9/i;J)V
    .locals 1

    .line 1
    long-to-int p2, p1

    .line 2
    const/4 p1, 0x0

    .line 3
    const/4 v0, 0x3

    .line 4
    invoke-virtual {p0, v0, p2, p1}, LX9/i;->k(III)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static B(LX9/i;J)V
    .locals 1

    .line 1
    long-to-int p2, p1

    .line 2
    const/4 p1, 0x0

    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, v0, p2, p1}, LX9/i;->k(III)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static C(LX9/i;J)V
    .locals 1

    .line 1
    long-to-int p2, p1

    .line 2
    const/4 p1, 0x0

    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0, p2, p1}, LX9/i;->k(III)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static D(LX9/i;F)V
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    invoke-virtual {p0, v0, p1, v1, v2}, LX9/i;->i(IFD)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static E(LX9/i;J)V
    .locals 6

    .line 1
    const/4 v1, 0x6

    .line 2
    const-wide/16 v4, 0x0

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v2, p1

    .line 6
    invoke-virtual/range {v0 .. v5}, LX9/i;->l(IJJ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static F(LX9/i;JJJJIFJ)I
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, v0}, LX9/i;->h0(I)V

    .line 3
    .line 4
    .line 5
    invoke-static {p0, p11, p12}, Laa/e;->E(LX9/i;J)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p10}, Laa/e;->D(LX9/i;F)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p7, p8}, Laa/e;->A(LX9/i;J)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, p5, p6}, Laa/e;->B(LX9/i;J)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, p3, p4}, Laa/e;->C(LX9/i;J)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0, p1, p2}, Laa/e;->y(LX9/i;J)V

    .line 21
    .line 22
    .line 23
    invoke-static {p0, p9}, Laa/e;->z(LX9/i;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Laa/e;->I(LX9/i;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public static I(LX9/i;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, LX9/i;->E()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static K(Ljava/nio/ByteBuffer;)Laa/e;
    .locals 1

    .line 1
    new-instance v0, Laa/e;

    .line 2
    .line 3
    invoke-direct {v0}, Laa/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Laa/e;->L(Ljava/nio/ByteBuffer;Laa/e;)Laa/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static L(Ljava/nio/ByteBuffer;Laa/e;)Laa/e;
    .locals 2

    .line 1
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    add-int/2addr v0, v1

    .line 19
    invoke-virtual {p1, v0, p0}, Laa/e;->v(ILjava/nio/ByteBuffer;)Laa/e;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static P(LX9/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p0, v0}, LX9/i;->h0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static u()V
    .locals 0

    .line 1
    invoke-static {}, LX9/g;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(ILjava/nio/ByteBuffer;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, LX9/t;->c(ILjava/nio/ByteBuffer;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static y(LX9/i;J)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    long-to-int p2, p1

    .line 3
    invoke-virtual {p0, v0, p2, v0}, LX9/i;->k(III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static z(LX9/i;I)V
    .locals 2

    .line 1
    int-to-short p1, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {p0, v1, p1, v0}, LX9/i;->p(ISI)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public G()J
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    iget v2, p0, LX9/t;->a:I

    .line 11
    .line 12
    add-int/2addr v0, v2

    .line 13
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-long v0, v0

    .line 18
    const-wide v2, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr v0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    :goto_0
    return-wide v0
.end method

.method public H()I
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/t;->a:I

    .line 12
    .line 13
    add-int/2addr v0, v2

    .line 14
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getShort(I)S

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v1, 0xffff

    .line 19
    .line 20
    .line 21
    and-int/2addr v0, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    return v0
.end method

.method public J()J
    .locals 4

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/t;->a:I

    .line 12
    .line 13
    add-int/2addr v0, v2

    .line 14
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    int-to-long v0, v0

    .line 19
    const-wide v2, 0xffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    and-long/2addr v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    :goto_0
    return-wide v0
.end method

.method public M()J
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/t;->a:I

    .line 12
    .line 13
    add-int/2addr v0, v2

    .line 14
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    int-to-long v0, v0

    .line 19
    const-wide v2, 0xffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    and-long/2addr v0, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    :goto_0
    return-wide v0
.end method

.method public N()J
    .locals 4

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    iget v2, p0, LX9/t;->a:I

    .line 11
    .line 12
    add-int/2addr v0, v2

    .line 13
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-long v0, v0

    .line 18
    const-wide v2, 0xffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    and-long/2addr v0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    :goto_0
    return-wide v0
.end method

.method public O()F
    .locals 3

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/t;->a:I

    .line 12
    .line 13
    add-int/2addr v0, v2

    .line 14
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getFloat(I)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public Q()J
    .locals 3

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LX9/t;->d(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LX9/t;->b:Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    iget v2, p0, LX9/t;->a:I

    .line 12
    .line 13
    add-int/2addr v0, v2

    .line 14
    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->getLong(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    :goto_0
    return-wide v0
.end method

.method public v(ILjava/nio/ByteBuffer;)Laa/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Laa/e;->w(ILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public w(ILjava/nio/ByteBuffer;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LX9/t;->g(ILjava/nio/ByteBuffer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
