.class public final LU/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LU/d;


# instance fields
.field public a:Lz0/A0;

.field public b:Lz0/A0;


# virtual methods
.method public final a()LO0/i;
    .locals 3

    .line 1
    iget-object p0, p0, LU/e;->b:Lz0/A0;

    .line 2
    .line 3
    new-instance v0, LU/P;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-direct {v0, v2, p0, v1}, LU/P;-><init>(Lz0/A0;Lz0/A0;I)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final c(LO0/i;LI/l0;LI/l0;LI/l0;)LO0/i;
    .locals 0

    .line 1
    new-instance p0, LW/i;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LW/i;-><init>(LI/l0;LI/l0;LI/l0;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final d()LO0/i;
    .locals 3

    .line 1
    iget-object p0, p0, LU/e;->a:Lz0/A0;

    .line 2
    .line 3
    new-instance v0, LU/P;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-direct {v0, p0, v2, v1}, LU/P;-><init>(Lz0/A0;Lz0/A0;I)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
