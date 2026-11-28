.class public final LJ4/A1$b;
.super LJ4/q2;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/A1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/A1$b$b;,
        LJ4/A1$b$a;
    }
.end annotation


# virtual methods
.method public final b()LJ4/G2;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 2
    .line 3
    check-cast p0, LJ4/b2;

    .line 4
    .line 5
    return-object p0
.end method

.method public final f(ILJ4/A1$a;)V
    .locals 5

    .line 1
    const-string v0, "__RECENTS_ROOT__"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    xor-int/2addr v1, v2

    .line 9
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, v1

    .line 17
    :goto_0
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 21
    .line 22
    check-cast p0, LJ4/b2;

    .line 23
    .line 24
    iget-object v2, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 25
    .line 26
    iget-object v2, v2, LJ4/q2;->a:LJ4/G2;

    .line 27
    .line 28
    invoke-virtual {v2}, LJ4/G2;->h()LUf/l0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_1
    iget v3, v2, LUf/l0;->d:I

    .line 33
    .line 34
    if-ge v1, v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2, v1}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, LJ4/q2$e;

    .line 41
    .line 42
    iget-boolean v4, p0, LJ4/G2;->A:Z

    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, v3}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, LJ4/G2;->k()LJ4/q2$e;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_1
    new-instance v4, LJ4/X1;

    .line 60
    .line 61
    invoke-direct {v4, p0, v0, p1, p2}, LJ4/X1;-><init>(LJ4/b2;Ljava/lang/String;ILJ4/A1$a;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v3, v4}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    return-void
.end method
