.class public final LJ4/x;
.super LJ4/B;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/x$a;
    }
.end annotation


# virtual methods
.method public final d(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)LJ4/B$b;
    .locals 8

    .line 1
    iget-object v0, p2, LJ4/w4;->a:LJ4/w4$a;

    .line 2
    .line 3
    invoke-interface {v0}, LJ4/w4$a;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, LJ4/A;

    .line 10
    .line 11
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-object v3, p0

    .line 15
    move-object v2, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v5, p3

    .line 18
    move-object v6, p4

    .line 19
    move-object v7, p5

    .line 20
    invoke-direct/range {v1 .. v7}, LJ4/A;-><init>(Landroid/content/Context;LJ4/x;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)V

    .line 21
    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_0
    move-object p5, p4

    .line 25
    move-object p4, p3

    .line 26
    move-object p3, p2

    .line 27
    move-object p2, p0

    .line 28
    new-instance p0, LJ4/y;

    .line 29
    .line 30
    invoke-direct/range {p0 .. p5}, LJ4/y;-><init>(Landroid/content/Context;LJ4/x;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method
