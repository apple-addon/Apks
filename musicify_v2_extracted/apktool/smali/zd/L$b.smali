.class public final Lzd/L$b;
.super Lzd/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lzd/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "[C>;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# virtual methods
.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    check-cast p1, [C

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
    check-cast p1, [C

    .line 2
    .line 3
    sget-object p0, Lod/v;->WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lod/v;

    .line 4
    .line 5
    iget-object p3, p3, Lod/w;->a:Lod/u;

    .line 6
    .line 7
    invoke-virtual {p3, p0}, Lod/u;->j(Lod/v;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    array-length p0, p1

    .line 15
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->e0()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    array-length p0, p1

    .line 22
    :goto_0
    if-ge p3, p0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p2, p1, p3, v0}, Lcom/fasterxml/jackson/core/f;->z0([CII)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 p3, p3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->l()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    array-length p0, p1

    .line 36
    invoke-virtual {p2, p1, p3, p0}, Lcom/fasterxml/jackson/core/f;->z0([CII)V

    .line 37
    .line 38
    .line 39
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
    check-cast p1, [C

    .line 2
    .line 3
    sget-object p0, Lod/v;->WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lod/v;

    .line 4
    .line 5
    iget-object p3, p3, Lod/w;->a:Lod/u;

    .line 6
    .line 7
    invoke-virtual {p3, p0}, Lod/u;->j(Lod/v;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lcom/fasterxml/jackson/core/k;->START_ARRAY:Lcom/fasterxml/jackson/core/k;

    .line 15
    .line 16
    invoke-virtual {p4, p1, p0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p4, p2, p0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    array-length v0, p1

    .line 25
    :goto_0
    if-ge p3, v0, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {p2, p1, p3, v1}, Lcom/fasterxml/jackson/core/f;->z0([CII)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 p3, p3, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object p0, Lcom/fasterxml/jackson/core/k;->VALUE_STRING:Lcom/fasterxml/jackson/core/k;

    .line 35
    .line 36
    invoke-virtual {p4, p1, p0}, Lvd/d;->d(Ljava/lang/Object;Lcom/fasterxml/jackson/core/k;)Lmd/a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p4, p2, p0}, Lvd/d;->e(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    array-length v0, p1

    .line 45
    invoke-virtual {p2, p1, p3, v0}, Lcom/fasterxml/jackson/core/f;->z0([CII)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {p4, p2, p0}, Lvd/d;->f(Lcom/fasterxml/jackson/core/f;Lmd/a;)Lmd/a;

    .line 49
    .line 50
    .line 51
    return-void
.end method
