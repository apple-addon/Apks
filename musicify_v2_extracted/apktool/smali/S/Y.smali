.class public interface abstract LS/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS/W0;


# virtual methods
.method public a(Lm1/y0;)I
    .locals 0

    .line 1
    invoke-interface {p0}, LS/Y;->i()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lm1/y0;->Q()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lm1/y0;->T()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public b(I[I[ILm1/d0;)V
    .locals 7

    .line 1
    invoke-interface {p0}, LS/Y;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, LS/Y;->m()LS/e$e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {p4}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    move v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v6, p3

    .line 18
    move-object v2, p4

    .line 19
    invoke-interface/range {v1 .. v6}, LS/e$e;->c(LO1/c;I[ILO1/n;[I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    move v3, p1

    .line 24
    move-object v4, p2

    .line 25
    move-object v6, p3

    .line 26
    move-object v2, p4

    .line 27
    invoke-interface {p0}, LS/Y;->n()LS/e$m;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0, v2, v3, v4, v6}, LS/e$m;->b(LO1/c;I[I[I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public c(IIIZ)J
    .locals 1

    .line 1
    invoke-interface {p0}, LS/Y;->i()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    sget-object p0, LS/Y0;->a:LS/a1;

    .line 9
    .line 10
    if-nez p4, :cond_0

    .line 11
    .line 12
    invoke-static {p1, p2, v0, p3}, LO1/b;->a(IIII)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0

    .line 17
    :cond_0
    invoke-static {p1, p2, v0, p3}, LO1/a$a;->b(IIII)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    return-wide p0

    .line 22
    :cond_1
    sget-object p0, LS/x;->a:LS/z;

    .line 23
    .line 24
    if-nez p4, :cond_2

    .line 25
    .line 26
    invoke-static {v0, p3, p1, p2}, LO1/b;->a(IIII)J

    .line 27
    .line 28
    .line 29
    move-result-wide p0

    .line 30
    return-wide p0

    .line 31
    :cond_2
    invoke-static {v0, p3, p1, p2}, LO1/a$a;->a(IIII)J

    .line 32
    .line 33
    .line 34
    move-result-wide p0

    .line 35
    return-wide p0
.end method

.method public d(Lm1/y0;)I
    .locals 0

    .line 1
    invoke-interface {p0}, LS/Y;->i()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lm1/y0;->T()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-virtual {p1}, Lm1/y0;->Q()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public e([Lm1/y0;Lm1/d0;I[III[IIII)Lm1/b0;
    .locals 14

    .line 1
    invoke-interface {p0}, LS/Y;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move/from16 v0, p5

    .line 8
    .line 9
    move/from16 v1, p6

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v1, p5

    .line 13
    .line 14
    move/from16 v0, p6

    .line 15
    .line 16
    :goto_0
    invoke-interface {p0}, LS/Y;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    sget-object v2, LO1/n;->Ltr:LO1/n;

    .line 23
    .line 24
    :goto_1
    move-object v11, v2

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    invoke-interface/range {p2 .. p2}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    goto :goto_1

    .line 31
    :goto_2
    new-instance v3, LS/X;

    .line 32
    .line 33
    move-object v9, p0

    .line 34
    move-object v8, p1

    .line 35
    move/from16 v12, p3

    .line 36
    .line 37
    move-object/from16 v13, p4

    .line 38
    .line 39
    move/from16 v10, p6

    .line 40
    .line 41
    move-object/from16 v4, p7

    .line 42
    .line 43
    move/from16 v5, p8

    .line 44
    .line 45
    move/from16 v6, p9

    .line 46
    .line 47
    move/from16 v7, p10

    .line 48
    .line 49
    invoke-direct/range {v3 .. v13}, LS/X;-><init>([IIII[Lm1/y0;LS/Y;ILO1/n;I[I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 53
    .line 54
    move-object/from16 p1, p2

    .line 55
    .line 56
    invoke-interface {p1, v0, v1, p0, v3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public abstract f()LS/F;
.end method

.method public abstract i()Z
.end method

.method public abstract m()LS/e$e;
.end method

.method public abstract n()LS/e$m;
.end method
