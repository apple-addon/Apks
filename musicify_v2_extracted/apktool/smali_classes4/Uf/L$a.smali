.class public LUf/L$a;
.super LUf/C$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/C$a<",
        "TE;>;"
    }
.end annotation


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)LUf/C$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LUf/L$a;->g(Ljava/lang/Object;)LUf/L$a;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public g(Ljava/lang/Object;)LUf/L$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "LUf/L$a<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public h()LUf/L;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/L<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, LUf/C$a;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v2, p0, LUf/C$a;->a:[Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {v0, v2}, LUf/L;->u(I[Ljava/lang/Object;)LUf/L;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iput v2, p0, LUf/C$a;->b:I

    .line 19
    .line 20
    iput-boolean v1, p0, LUf/C$a;->c:Z

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object p0, p0, LUf/C$a;->a:[Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    aget-object p0, p0, v0

    .line 27
    .line 28
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget v0, LUf/L;->c:I

    .line 32
    .line 33
    new-instance v0, LUf/w0;

    .line 34
    .line 35
    invoke-direct {v0, p0}, LUf/w0;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    sget p0, LUf/L;->c:I

    .line 40
    .line 41
    sget-object p0, LUf/o0;->k:LUf/o0;

    .line 42
    .line 43
    return-object p0
.end method
