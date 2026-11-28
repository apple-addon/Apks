.class public Lwd/a;
.super Lwd/l;
.source "MusicApp"


# virtual methods
.method public bridge synthetic a(Lod/c;)Lvd/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lwd/a;->g(Lod/c;)Lwd/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public c()Lhd/A$a;
    .locals 0

    .line 1
    sget-object p0, Lhd/A$a;->WRAPPER_ARRAY:Lhd/A$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Lod/c;)Lwd/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lwd/l;->b:Lod/c;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lwd/a;

    .line 7
    .line 8
    iget-object p0, p0, Lwd/l;->a:Lvd/b;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1}, Lwd/l;-><init>(Lvd/b;Lod/c;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
