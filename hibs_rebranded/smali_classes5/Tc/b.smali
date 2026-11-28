.class public final LTc/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;)LTc/G;
    .locals 1
    .param p0    # LRc/T;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LRc/V;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build LRc/d1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "LRc/T;",
            "Ljc/g;",
            "I",
            "LRc/V;",
            "Lyc/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;",
            "Lyc/p<",
            "-",
            "LTc/c<",
            "TE;>;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "LTc/G<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1}, LRc/M;->d(LRc/T;Ljc/g;)Ljc/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    const/4 v0, 0x6

    .line 7
    invoke-static {p2, p1, p1, v0, p1}, LTc/o;->d(ILTc/i;Lyc/l;ILjava/lang/Object;)LTc/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p3}, LRc/V;->d()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    new-instance p2, LTc/z;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1, p5}, LTc/z;-><init>(Ljc/g;LTc/l;Lyc/p;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p2, LTc/a;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p2, p0, p1, v0}, LTc/a;-><init>(Ljc/g;LTc/l;Z)V

    .line 27
    .line 28
    .line 29
    :goto_0
    if-eqz p4, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2, p4}, LRc/U0;->l1(Lyc/l;)LRc/o0;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p2, p3, p2, p5}, LRc/a;->D1(LRc/V;Ljava/lang/Object;Lyc/p;)V

    .line 35
    .line 36
    .line 37
    return-object p2
.end method

.method public static synthetic b(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;ILjava/lang/Object;)LTc/G;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    sget-object p1, Ljc/i;->a:Ljc/i;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v2, p2

    .line 16
    :goto_0
    and-int/lit8 p1, p6, 0x4

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p3, LRc/V;->a:LRc/V;

    .line 21
    .line 22
    :cond_2
    move-object v3, p3

    .line 23
    and-int/lit8 p1, p6, 0x8

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    :cond_3
    move-object v4, p4

    .line 29
    move-object v0, p0

    .line 30
    move-object v5, p5

    .line 31
    invoke-static/range {v0 .. v5}, LTc/b;->a(LRc/T;Ljc/g;ILRc/V;Lyc/l;Lyc/p;)LTc/G;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
