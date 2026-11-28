.class public final Lo1/d0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/d0$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    return p0
.end method

.method public final b(LO0/i$c;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c(Lo1/E;JLo1/u;IZ)V
    .locals 7

    .line 1
    iget-object p0, p1, Lo1/E;->i0:Lo1/b0;

    .line 2
    .line 3
    iget-object p1, p0, Lo1/b0;->d:Lo1/d0;

    .line 4
    .line 5
    sget-object p5, Lo1/d0;->s0:Lo1/d0$d;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, Lo1/d0;->j1(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 12
    .line 13
    sget-object v1, Lo1/d0;->y0:Lo1/d0$b;

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    move-object v4, p4

    .line 17
    move v6, p6

    .line 18
    invoke-virtual/range {v0 .. v6}, Lo1/d0;->x1(Lo1/d0$e;JLo1/u;IZ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final d(Lo1/E;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lo1/E;->u()Lw1/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-boolean p0, p0, Lw1/q;->d:Z

    .line 10
    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    move p1, v0

    .line 14
    :cond_0
    xor-int/lit8 p0, p1, 0x1

    .line 15
    .line 16
    return p0
.end method
