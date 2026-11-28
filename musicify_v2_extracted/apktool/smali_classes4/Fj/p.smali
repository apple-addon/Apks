.class public LFj/p;
.super Lcom/apple/android/music/library3/librarypin/q;
.source "MusicApp"


# direct methods
.method public static t(Ljava/util/Iterator;)LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "+TT;>;)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LFj/p$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LFj/p$a;-><init>(Ljava/util/Iterator;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LFj/p;->u(LFj/i;)LFj/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static u(LFj/i;)LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LFj/i<",
            "+TT;>;)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, LFj/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LFj/a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LFj/a;-><init>(LFj/i;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final v(LFj/i;Loi/l;)LFj/f;
    .locals 3

    .line 1
    instance-of v0, p0, LFj/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LFj/x;

    .line 6
    .line 7
    new-instance v0, LFj/f;

    .line 8
    .line 9
    iget-object v1, p0, LFj/x;->a:LFj/i;

    .line 10
    .line 11
    iget-object p0, p0, LFj/x;->b:Loi/l;

    .line 12
    .line 13
    invoke-direct {v0, v1, p0, p1}, LFj/f;-><init>(LFj/i;Loi/l;Loi/l;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, LFj/f;

    .line 18
    .line 19
    new-instance v1, LK/o;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v1, v2}, LK/o;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, p0, v1, p1}, LFj/f;-><init>(LFj/i;Loi/l;Loi/l;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public static w(Loi/a;)LFj/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/a<",
            "+TT;>;)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "nextFunction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LFj/g;

    .line 7
    .line 8
    new-instance v1, LFj/n;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, v2}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, LFj/g;-><init>(Loi/a;Loi/l;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LFj/p;->u(LFj/i;)LFj/i;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static x(Loi/l;Ljava/lang/Object;)LFj/i;
    .locals 3

    .line 1
    const-string v0, "nextFunction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    sget-object p0, LFj/d;->a:LFj/d;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, LFj/g;

    .line 12
    .line 13
    new-instance v1, LFj/m;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p1, v2}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0, v1, p0}, LFj/g;-><init>(Loi/a;Loi/l;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
