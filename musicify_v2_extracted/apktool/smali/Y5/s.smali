.class public final LY5/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/Object;Lz0/n;)LY5/b;
    .locals 8

    .line 1
    const v0, 0xe138316

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 5
    .line 6
    .line 7
    sget-object v3, LY5/b;->W:LY5/b$a;

    .line 8
    .line 9
    sget-object v5, Lm1/k$a;->b:Lm1/k$a$e;

    .line 10
    .line 11
    sget-object v0, LY5/q;->a:Lz0/E1;

    .line 12
    .line 13
    invoke-static {v0, p1}, LY5/p;->a(Lz0/E1;Lz0/n;)LX5/g;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v6, 0x1

    .line 19
    move-object v1, p0

    .line 20
    move-object v7, p1

    .line 21
    invoke-static/range {v1 .. v7}, LY5/f;->a(Ljava/lang/Object;LX5/g;Loi/l;Loi/l;Lm1/k;ILz0/n;)LY5/b;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {v7}, Lz0/n;->N()V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method
