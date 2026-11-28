.class public final Ly9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 5

    .line 1
    iget-object p0, p1, Lok/f;->e:Ljk/A;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p0, Ljk/D;->f:Ljk/t;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljk/t;->g()Ljava/util/TreeMap;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    iget-object v1, p0, Ljk/D;->g:Ljk/F;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Ljk/F;->c()Ljk/w;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    iget-object v2, v2, Ljk/w;->c:Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v0

    .line 28
    :goto_0
    const-string v3, "xml"

    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    invoke-static {v2, v3, v4}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const-string v3, ""

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v3, v1

    .line 49
    :cond_2
    :goto_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1, p1, v3, v0}, Lxb/c;->b(Llb/b;Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;)LNj/r0;

    .line 54
    .line 55
    .line 56
    return-object p0
.end method
