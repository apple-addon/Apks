.class public LV3/d;
.super LV3/A;
.source "SourceFile"


# static fields
.field public static final b:LV3/d;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LV3/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [B

    .line 5
    .line 6
    invoke-direct {v0, v1}, LV3/d;-><init>([B)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LV3/d;->b:LV3/d;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0}, LV3/A;-><init>()V

    .line 2
    iput-object p1, p0, LV3/d;->a:[B

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 2

    .line 3
    invoke-direct {p0}, LV3/A;-><init>()V

    if-nez p2, :cond_0

    .line 4
    array-length v0, p1

    if-ne p3, v0, :cond_0

    .line 5
    iput-object p1, p0, LV3/d;->a:[B

    goto :goto_0

    .line 6
    :cond_0
    new-array v0, p3, [B

    iput-object v0, p0, LV3/d;->a:[B

    const/4 v1, 0x0

    .line 7
    invoke-static {p1, p2, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :goto_0
    return-void
.end method

.method public static t1([B)LV3/d;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    array-length v0, p0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    sget-object p0, LV3/d;->b:LV3/d;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_1
    new-instance v0, LV3/d;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LV3/d;-><init>([B)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static u1([BII)LV3/d;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    sget-object p0, LV3/d;->b:LV3/d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    new-instance v0, LV3/d;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2}, LV3/d;-><init>([BII)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public H0()LV3/o;
    .locals 1

    .line 1
    sget-object v0, LV3/o;->b:LV3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public d0()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/b;->a()Lcom/fasterxml/jackson/core/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LV3/d;->a:[B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Lcom/fasterxml/jackson/core/a;->i([BZ)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v0

    .line 9
    :cond_1
    instance-of v1, p1, LV3/d;

    .line 10
    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    return v0

    .line 14
    :cond_2
    check-cast p1, LV3/d;

    .line 15
    .line 16
    iget-object p1, p1, LV3/d;->a:[B

    .line 17
    .line 18
    iget-object v0, p0, LV3/d;->a:[B

    .line 19
    .line 20
    invoke-static {p1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LV3/d;->a:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    :goto_0
    return v0
.end method

.method public i0()[B
    .locals 1

    .line 1
    iget-object v0, p0, LV3/d;->a:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LG3/E;->j0()LG3/C;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, LI3/i;->n()Lcom/fasterxml/jackson/core/a;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p0, LV3/d;->a:[B

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    array-length v2, v0

    .line 13
    invoke-virtual {p1, p2, v0, v1, v2}, Lcom/fasterxml/jackson/core/i;->z2(Lcom/fasterxml/jackson/core/a;[BII)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public l()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->p:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    return-object v0
.end method
