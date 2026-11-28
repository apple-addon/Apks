.class public LCk/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/n;
.implements LFi/a;
.implements LRf/q;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LFi/g;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LCk/b0;->a:Ljava/lang/Object;

    return-void

    :cond_0
    const/4 p0, 0x0

    .line 4
    invoke-static {p0}, LCk/b0;->I0(I)V

    const/4 p0, 0x0

    throw p0
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/b0;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic I0(I)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const-string v1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string v1, "@NotNull method %s.%s must not return null"

    .line 8
    .line 9
    :goto_0
    const/4 v2, 0x2

    .line 10
    if-eq p0, v0, :cond_1

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    move v3, v2

    .line 15
    :goto_1
    new-array v3, v3, [Ljava/lang/Object;

    .line 16
    .line 17
    const-string v4, "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl"

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    if-eq p0, v0, :cond_2

    .line 21
    .line 22
    const-string v6, "annotations"

    .line 23
    .line 24
    aput-object v6, v3, v5

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    aput-object v4, v3, v5

    .line 28
    .line 29
    :goto_2
    if-eq p0, v0, :cond_3

    .line 30
    .line 31
    aput-object v4, v3, v0

    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_3
    const-string v4, "getAnnotations"

    .line 35
    .line 36
    aput-object v4, v3, v0

    .line 37
    .line 38
    :goto_3
    if-eq p0, v0, :cond_4

    .line 39
    .line 40
    const-string v4, "<init>"

    .line 41
    .line 42
    aput-object v4, v3, v2

    .line 43
    .line 44
    :cond_4
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eq p0, v0, :cond_5

    .line 49
    .line 50
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :goto_4
    throw p0
.end method


# virtual methods
.method public J0()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object p0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, p0, v1}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public U(FLI/l0;LCk/T;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LV/Z;

    .line 4
    .line 5
    invoke-static {p0, p1, p2, p3}, LD1/c;->c(LO/e1;FLI/E;Lgi/c;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LFi/g;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    invoke-static {p0}, LCk/b0;->I0(I)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    throw p0
.end method

.method public n0()LCk/m;
    .locals 1

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LV/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, LCk/a0;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LCk/a0;-><init>(LV/E;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic o()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LRf/p;

    .line 4
    .line 5
    invoke-virtual {p0}, LRf/p;->o()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, LMf/t;

    .line 10
    .line 11
    check-cast p0, LMf/p;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LMf/t;-><init>(LMf/p;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public t()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LV/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, LV/Z;->h()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public u()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LV/Z;

    .line 4
    .line 5
    invoke-virtual {p0}, LV/Z;->g()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public y(II)Lkotlin/Unit;
    .locals 4

    .line 1
    iget-object p0, p0, LCk/b0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LV/Z;

    .line 4
    .line 5
    iget-object v0, p0, LV/Z;->h:LO/D;

    .line 6
    .line 7
    invoke-virtual {v0}, LO/D;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LV/Z;->e:Lz0/C0;

    .line 14
    .line 15
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LV/H;

    .line 20
    .line 21
    iget-object v0, v0, LV/H;->h:LNj/G;

    .line 22
    .line 23
    new-instance v1, LV/Y;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, p0, v2}, LV/Y;-><init>(LV/Z;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    invoke-virtual {p0, p1, p2, v0}, LV/Z;->j(IIZ)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
