.class public final Lzd/f;
.super Lzd/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "[B>;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# virtual methods
.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    array-length p0, p1

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    iget-object p0, p3, Lod/w;->a:Lod/u;

    .line 4
    .line 5
    iget-object p0, p0, Lqd/f;->b:Lqd/a;

    .line 6
    .line 7
    iget-object p0, p0, Lqd/a;->f:Lcom/fasterxml/jackson/core/a;

    .line 8
    .line 9
    array-length p3, p1

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p2, p0, p1, v0, p3}, Lcom/fasterxml/jackson/core/f;->j(Lcom/fasterxml/jackson/core/a;[BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    sget-object p0, Lcom/fasterxml/jackson/core/k;->VALUE_EMBEDDED_OBJECT:Lcom/fasterxml/jackson/core/k;

    .line 4
    .line 5
    invoke-virtual {p4, p1, p0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p4, p2, p0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p3, p3, Lod/w;->a:Lod/u;

    .line 14
    .line 15
    iget-object p3, p3, Lqd/f;->b:Lqd/a;

    .line 16
    .line 17
    iget-object p3, p3, Lqd/a;->f:Lcom/fasterxml/jackson/core/a;

    .line 18
    .line 19
    array-length v0, p1

    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p2, p3, p1, v1, v0}, Lcom/fasterxml/jackson/core/f;->j(Lcom/fasterxml/jackson/core/a;[BII)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p4, p2, p0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 25
    .line 26
    .line 27
    return-void
.end method
