.class public final Lhk/U;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Lgk/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lhk/U$a;,
        Lhk/U$b;
    }
.end annotation


# instance fields
.field public final b:Lgk/c;

.field public final c:Lhk/a0;

.field public final d:Lhk/a;

.field public final e:Lik/c;

.field public f:I

.field public g:Lhk/U$a;

.field public final h:Lgk/i;

.field public final j:Lhk/v;


# direct methods
.method public constructor <init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "descriptor"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/16 v0, 0xf

    .line 17
    .line 18
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lhk/U;->b:Lgk/c;

    .line 22
    .line 23
    iput-object p2, p0, Lhk/U;->c:Lhk/a0;

    .line 24
    .line 25
    iput-object p3, p0, Lhk/U;->d:Lhk/a;

    .line 26
    .line 27
    iget-object p2, p1, Lgk/c;->b:Lik/c;

    .line 28
    .line 29
    iput-object p2, p0, Lhk/U;->e:Lik/c;

    .line 30
    .line 31
    const/4 p2, -0x1

    .line 32
    iput p2, p0, Lhk/U;->f:I

    .line 33
    .line 34
    iput-object p5, p0, Lhk/U;->g:Lhk/U$a;

    .line 35
    .line 36
    iget-object p1, p1, Lgk/c;->a:Lgk/i;

    .line 37
    .line 38
    iput-object p1, p0, Lhk/U;->h:Lgk/i;

    .line 39
    .line 40
    iget-boolean p1, p1, Lgk/i;->e:Z

    .line 41
    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p1, Lhk/v;

    .line 47
    .line 48
    invoke-direct {p1, p4}, Lhk/v;-><init>(Ldk/e;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    iput-object p1, p0, Lhk/U;->j:Lhk/v;

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final A()Lgk/l;
    .locals 2

    .line 1
    new-instance v0, Lhk/Q;

    .line 2
    .line 3
    iget-object v1, p0, Lhk/U;->b:Lgk/c;

    .line 4
    .line 5
    iget-object v1, v1, Lgk/c;->a:Lgk/i;

    .line 6
    .line 7
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lhk/Q;-><init>(Lgk/i;Lhk/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lhk/Q;->b()Lgk/l;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final A0()B
    .locals 5

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    long-to-int v2, v0

    .line 8
    int-to-byte v2, v2

    .line 9
    int-to-long v3, v2

    .line 10
    cmp-long v3, v0, v3

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "Failed to parse byte for input \'"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v0, 0x27

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x6

    .line 37
    invoke-static {p0, v0, v1, v2, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    throw v2
.end method

.method public final B()I
    .locals 5

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    long-to-int v2, v0

    .line 8
    int-to-long v3, v2

    .line 9
    cmp-long v3, v0, v3

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    return v2

    .line 14
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v3, "Failed to parse int for input \'"

    .line 17
    .line 18
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 v0, 0x27

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v3, 0x6

    .line 36
    invoke-static {p0, v0, v1, v2, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    throw v2
.end method

.method public final I()J
    .locals 2

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final O(Ldk/e;)I
    .locals 3

    .line 1
    const-string v0, "enumDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lhk/U;->p0()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, " at path "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lhk/U;->d:Lhk/a;

    .line 18
    .line 19
    iget-object v2, v2, Lhk/a;->b:Lhk/C;

    .line 20
    .line 21
    invoke-virtual {v2}, Lhk/C;->a()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object p0, p0, Lhk/U;->b:Lgk/c;

    .line 33
    .line 34
    invoke-static {p1, p0, v0, v1}, Lhk/B;->b(Ldk/e;Lgk/c;Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final U()S
    .locals 5

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->i()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    long-to-int v2, v0

    .line 8
    int-to-short v2, v2

    .line 9
    int-to-long v3, v2

    .line 10
    cmp-long v3, v0, v3

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "Failed to parse short for input \'"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v0, 0x27

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x6

    .line 37
    invoke-static {p0, v0, v1, v2, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    throw v2
.end method

.method public final V()F
    .locals 4

    .line 1
    iget-object v0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhk/a;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 9
    .line 10
    .line 11
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    iget-object p0, p0, Lhk/U;->b:Lgk/c;

    .line 13
    .line 14
    iget-object p0, p0, Lgk/c;->a:Lgk/i;

    .line 15
    .line 16
    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {v0, p0}, LO1/q;->t(Lhk/a;Ljava/lang/Number;)V

    .line 34
    .line 35
    .line 36
    throw v2

    .line 37
    :catch_0
    const-string p0, "Failed to parse type \'float\' for input \'"

    .line 38
    .line 39
    const/16 v3, 0x27

    .line 40
    .line 41
    invoke-static {v3, p0, v1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/4 v1, 0x6

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-static {v0, p0, v3, v2, v1}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    throw v2
.end method

.method public final X()D
    .locals 5

    .line 1
    iget-object v0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhk/a;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 9
    .line 10
    .line 11
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    iget-object p0, p0, Lhk/U;->b:Lgk/c;

    .line 13
    .line 14
    iget-object p0, p0, Lgk/c;->a:Lgk/i;

    .line 15
    .line 16
    invoke-static {v3, v4}, Ljava/lang/Double;->isInfinite(D)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    return-wide v3

    .line 29
    :cond_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {v0, p0}, LO1/q;->t(Lhk/a;Ljava/lang/Number;)V

    .line 34
    .line 35
    .line 36
    throw v2

    .line 37
    :catch_0
    const-string p0, "Failed to parse type \'double\' for input \'"

    .line 38
    .line 39
    const/16 v3, 0x27

    .line 40
    .line 41
    invoke-static {v3, p0, v1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/4 v1, 0x6

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-static {v0, p0, v3, v2, v1}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    throw v2
.end method

.method public final a()Lde/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/U;->e:Lik/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final a0(Lbk/b;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lbk/b<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lhk/U;->b:Lgk/c;

    .line 2
    .line 3
    iget-object v1, p0, Lhk/U;->d:Lhk/a;

    .line 4
    .line 5
    iget-object v2, v1, Lhk/a;->b:Lhk/C;

    .line 6
    .line 7
    const-string v3, "Expected "

    .line 8
    .line 9
    const-string v4, "deserializer"

    .line 10
    .line 11
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    :try_start_0
    instance-of v5, p1, Lfk/b;

    .line 16
    .line 17
    if-eqz v5, :cond_5

    .line 18
    .line 19
    iget-object v5, v0, Lgk/c;->a:Lgk/i;

    .line 20
    .line 21
    move-object v5, p1

    .line 22
    check-cast v5, Lfk/b;

    .line 23
    .line 24
    invoke-interface {v5}, Lbk/j;->getDescriptor()Ldk/e;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-static {v5, v0}, Lhk/S;->c(Ldk/e;Lgk/c;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    iget-object v6, p0, Lhk/U;->h:Lgk/i;

    .line 33
    .line 34
    iget-boolean v6, v6, Lgk/i;->c:Z

    .line 35
    .line 36
    invoke-virtual {v1, v5, v6}, Lhk/a;->v(Ljava/lang/String;Z)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const/4 v7, 0x0

    .line 41
    if-nez v6, :cond_4

    .line 42
    .line 43
    instance-of v1, p1, Lfk/b;

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object v1, v0, Lgk/c;->a:Lgk/i;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, Lfk/b;

    .line 51
    .line 52
    invoke-interface {v1}, Lbk/j;->getDescriptor()Ldk/e;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1, v0}, Lhk/S;->c(Ldk/e;Lgk/c;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {p0}, Lhk/U;->A()Lgk/l;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    move-object v6, p1

    .line 65
    check-cast v6, Lfk/b;

    .line 66
    .line 67
    invoke-interface {v6}, Lbk/j;->getDescriptor()Ldk/e;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-interface {v6}, Ldk/e;->h()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    instance-of v8, v5, Lgk/y;

    .line 76
    .line 77
    const/4 v9, -0x1

    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    check-cast v5, Lgk/y;

    .line 81
    .line 82
    invoke-virtual {v5, v1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Lgk/l;

    .line 87
    .line 88
    if-eqz v3, :cond_1

    .line 89
    .line 90
    invoke-static {v3}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    instance-of v6, v3, Lgk/w;

    .line 95
    .line 96
    if-eqz v6, :cond_0

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    invoke-virtual {v3}, Lgk/B;->d()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7
    :try_end_0
    .catch Lbk/d; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    goto :goto_0

    .line 104
    :catch_0
    move-exception p0

    .line 105
    goto/16 :goto_1

    .line 106
    .line 107
    :cond_1
    :goto_0
    :try_start_1
    check-cast p1, Lfk/b;

    .line 108
    .line 109
    invoke-static {p1, p0, v7}, LD0/n;->d(Lfk/b;Lek/a;Ljava/lang/String;)Lbk/b;

    .line 110
    .line 111
    .line 112
    move-result-object p0
    :try_end_1
    .catch Lbk/i; {:try_start_1 .. :try_end_1} :catch_1

    .line 113
    :try_start_2
    invoke-static {v0, v1, v5, p0}, LF2/a;->m(Lgk/c;Ljava/lang/String;Lgk/y;Lbk/b;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :catch_1
    move-exception p0

    .line 119
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Lgk/y;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p0, p1, v9}, LO1/q;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lhk/u;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    throw p0

    .line 135
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-class p1, Lgk/y;

    .line 141
    .line 142
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 143
    .line 144
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string p1, ", but had "

    .line 156
    .line 157
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string p1, " as the serialized body of "

    .line 176
    .line 177
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string p1, " at element: "

    .line 184
    .line 185
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Lhk/C;->a()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-static {p0, p1, v9}, LO1/q;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lhk/u;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    throw p0

    .line 208
    :cond_3
    invoke-interface {p1, p0}, Lbk/b;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0
    :try_end_2
    .catch Lbk/d; {:try_start_2 .. :try_end_2} :catch_0

    .line 212
    return-object p0

    .line 213
    :cond_4
    :try_start_3
    check-cast p1, Lfk/b;

    .line 214
    .line 215
    invoke-static {p1, p0, v6}, LD0/n;->d(Lfk/b;Lek/a;Ljava/lang/String;)Lbk/b;

    .line 216
    .line 217
    .line 218
    move-result-object p1
    :try_end_3
    .catch Lbk/i; {:try_start_3 .. :try_end_3} :catch_2

    .line 219
    :try_start_4
    new-instance v0, Lhk/U$a;

    .line 220
    .line 221
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 222
    .line 223
    .line 224
    iput-object v5, v0, Lhk/U$a;->a:Ljava/lang/String;

    .line 225
    .line 226
    iput-object v0, p0, Lhk/U;->g:Lhk/U$a;

    .line 227
    .line 228
    invoke-interface {p1, p0}, Lbk/b;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    return-object p0

    .line 233
    :catch_2
    move-exception p0

    .line 234
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    const/16 v0, 0xa

    .line 242
    .line 243
    invoke-static {p1, v0}, LGj/A;->h0(Ljava/lang/String;C)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    const-string v3, "."

    .line 248
    .line 249
    invoke-static {p1, v3}, LGj/A;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    const-string v3, ""

    .line 261
    .line 262
    invoke-static {v0, p0, v3}, LGj/A;->d0(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    const/4 v0, 0x2

    .line 267
    invoke-static {v1, p1, v4, p0, v0}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 268
    .line 269
    .line 270
    throw v7

    .line 271
    :cond_5
    invoke-interface {p1, p0}, Lbk/b;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p0
    :try_end_4
    .catch Lbk/d; {:try_start_4 .. :try_end_4} :catch_0

    .line 275
    return-object p0

    .line 276
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    const-string v0, "at path"

    .line 284
    .line 285
    invoke-static {p1, v0, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 286
    .line 287
    .line 288
    move-result p1

    .line 289
    if-eqz p1, :cond_6

    .line 290
    .line 291
    throw p0

    .line 292
    :cond_6
    new-instance p1, Lbk/d;

    .line 293
    .line 294
    new-instance v0, Ljava/lang/StringBuilder;

    .line 295
    .line 296
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const-string v1, " at path: "

    .line 307
    .line 308
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Lhk/C;->a()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    iget-object v1, p0, Lbk/d;->a:Ljava/util/ArrayList;

    .line 323
    .line 324
    invoke-direct {p1, v1, v0, p0}, Lbk/d;-><init>(Ljava/util/ArrayList;Ljava/lang/String;Lbk/d;)V

    .line 325
    .line 326
    .line 327
    throw p1
.end method

.method public final c(Ldk/e;)V
    .locals 4

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ldk/e;->d()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    iget-object v2, p0, Lhk/U;->b:Lgk/c;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-static {p1, v2}, Lhk/B;->c(Ldk/e;Lgk/c;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0, p1}, Lhk/U;->v0(Ldk/e;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    :cond_1
    iget-object p1, p0, Lhk/U;->d:Lhk/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Lhk/a;->B()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    iget-object p0, p0, Lhk/U;->c:Lhk/a0;

    .line 36
    .line 37
    iget-char p0, p0, Lhk/a0;->end:C

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Lhk/a;->h(C)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p1, Lhk/a;->b:Lhk/C;

    .line 43
    .line 44
    iget p1, p0, Lhk/C;->c:I

    .line 45
    .line 46
    iget-object v0, p0, Lhk/C;->b:[I

    .line 47
    .line 48
    aget v2, v0, p1

    .line 49
    .line 50
    const/4 v3, -0x2

    .line 51
    if-ne v2, v3, :cond_2

    .line 52
    .line 53
    aput v1, v0, p1

    .line 54
    .line 55
    add-int/2addr p1, v1

    .line 56
    iput p1, p0, Lhk/C;->c:I

    .line 57
    .line 58
    :cond_2
    iget p1, p0, Lhk/C;->c:I

    .line 59
    .line 60
    if-eq p1, v1, :cond_3

    .line 61
    .line 62
    add-int/2addr p1, v1

    .line 63
    iput p1, p0, Lhk/C;->c:I

    .line 64
    .line 65
    :cond_3
    return-void

    .line 66
    :cond_4
    iget-object p0, v2, Lgk/c;->a:Lgk/i;

    .line 67
    .line 68
    const-string p0, ""

    .line 69
    .line 70
    invoke-static {p1, p0}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const/4 p0, 0x0

    .line 74
    throw p0
.end method

.method public final d0()Z
    .locals 10

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->z()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-string v2, "EOF"

    .line 16
    .line 17
    const/4 v3, 0x6

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    if-eq v0, v1, :cond_7

    .line 21
    .line 22
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v6, 0x1

    .line 31
    const/16 v7, 0x22

    .line 32
    .line 33
    if-ne v1, v7, :cond_0

    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    move v1, v6

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v1, v4

    .line 40
    :goto_0
    invoke-virtual {p0, v0}, Lhk/a;->y(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-ge v0, v8, :cond_6

    .line 53
    .line 54
    const/4 v8, -0x1

    .line 55
    if-eq v0, v8, :cond_6

    .line 56
    .line 57
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    add-int/lit8 v9, v0, 0x1

    .line 62
    .line 63
    invoke-interface {v8, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    or-int/lit8 v0, v0, 0x20

    .line 68
    .line 69
    const/16 v8, 0x66

    .line 70
    .line 71
    if-eq v0, v8, :cond_2

    .line 72
    .line 73
    const/16 v8, 0x74

    .line 74
    .line 75
    if-ne v0, v8, :cond_1

    .line 76
    .line 77
    const-string v0, "rue"

    .line 78
    .line 79
    invoke-virtual {p0, v9, v0}, Lhk/a;->d(ILjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    move v0, v6

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v1, "Expected valid boolean literal prefix, but had \'"

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lhk/a;->l()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const/16 v1, 0x27

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {p0, v0, v4, v5, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    throw v5

    .line 111
    :cond_2
    const-string v0, "alse"

    .line 112
    .line 113
    invoke-virtual {p0, v9, v0}, Lhk/a;->d(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    move v0, v4

    .line 117
    :goto_1
    if-eqz v1, :cond_5

    .line 118
    .line 119
    iget v1, p0, Lhk/a;->a:I

    .line 120
    .line 121
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-eq v1, v8, :cond_4

    .line 130
    .line 131
    invoke-virtual {p0}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    iget v2, p0, Lhk/a;->a:I

    .line 136
    .line 137
    invoke-interface {v1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-ne v1, v7, :cond_3

    .line 142
    .line 143
    iget v1, p0, Lhk/a;->a:I

    .line 144
    .line 145
    add-int/2addr v1, v6

    .line 146
    iput v1, p0, Lhk/a;->a:I

    .line 147
    .line 148
    return v0

    .line 149
    :cond_3
    const-string v0, "Expected closing quotation mark"

    .line 150
    .line 151
    invoke-static {p0, v0, v4, v5, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    throw v5

    .line 155
    :cond_4
    invoke-static {p0, v2, v4, v5, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    throw v5

    .line 159
    :cond_5
    return v0

    .line 160
    :cond_6
    invoke-static {p0, v2, v4, v5, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    throw v5

    .line 164
    :cond_7
    invoke-static {p0, v2, v4, v5, v3}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    throw v5
.end method

.method public final e(Ldk/e;)Lek/a;
    .locals 9

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lhk/U;->b:Lgk/c;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lhk/b0;->b(Ldk/e;Lgk/c;)Lhk/a0;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget-object v4, p0, Lhk/U;->d:Lhk/a;

    .line 13
    .line 14
    iget-object v1, v4, Lhk/a;->b:Lhk/C;

    .line 15
    .line 16
    iget v2, v1, Lhk/C;->c:I

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    add-int/2addr v2, v5

    .line 20
    iput v2, v1, Lhk/C;->c:I

    .line 21
    .line 22
    iget-object v6, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 23
    .line 24
    array-length v7, v6

    .line 25
    if-ne v2, v7, :cond_0

    .line 26
    .line 27
    mul-int/lit8 v7, v2, 0x2

    .line 28
    .line 29
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    const-string v8, "copyOf(...)"

    .line 34
    .line 35
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iput-object v6, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 39
    .line 40
    iget-object v6, v1, Lhk/C;->b:[I

    .line 41
    .line 42
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iput-object v6, v1, Lhk/C;->b:[I

    .line 50
    .line 51
    :cond_0
    iget-object v1, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 52
    .line 53
    aput-object p1, v1, v2

    .line 54
    .line 55
    iget-char v1, v3, Lhk/a0;->begin:C

    .line 56
    .line 57
    invoke-virtual {v4, v1}, Lhk/a;->h(C)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, Lhk/a;->w()B

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    const/4 v2, 0x4

    .line 65
    if-eq v1, v2, :cond_3

    .line 66
    .line 67
    sget-object v1, Lhk/U$b;->a:[I

    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    aget v1, v1, v2

    .line 74
    .line 75
    if-eq v1, v5, :cond_2

    .line 76
    .line 77
    const/4 v2, 0x2

    .line 78
    if-eq v1, v2, :cond_2

    .line 79
    .line 80
    const/4 v2, 0x3

    .line 81
    if-eq v1, v2, :cond_2

    .line 82
    .line 83
    iget-object v1, p0, Lhk/U;->c:Lhk/a0;

    .line 84
    .line 85
    if-ne v1, v3, :cond_1

    .line 86
    .line 87
    iget-object v0, v0, Lgk/c;->a:Lgk/i;

    .line 88
    .line 89
    iget-boolean v0, v0, Lgk/i;->e:Z

    .line 90
    .line 91
    if-eqz v0, :cond_1

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_1
    new-instance v1, Lhk/U;

    .line 95
    .line 96
    iget-object v6, p0, Lhk/U;->g:Lhk/U$a;

    .line 97
    .line 98
    iget-object v2, p0, Lhk/U;->b:Lgk/c;

    .line 99
    .line 100
    move-object v5, p1

    .line 101
    invoke-direct/range {v1 .. v6}, Lhk/U;-><init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_2
    move-object v5, p1

    .line 106
    new-instance v1, Lhk/U;

    .line 107
    .line 108
    iget-object v6, p0, Lhk/U;->g:Lhk/U$a;

    .line 109
    .line 110
    iget-object v2, p0, Lhk/U;->b:Lgk/c;

    .line 111
    .line 112
    invoke-direct/range {v1 .. v6}, Lhk/U;-><init>(Lgk/c;Lhk/a0;Lhk/a;Ldk/e;Lhk/U$a;)V

    .line 113
    .line 114
    .line 115
    return-object v1

    .line 116
    :cond_3
    const-string p0, "Unexpected leading comma"

    .line 117
    .line 118
    const/4 p1, 0x6

    .line 119
    const/4 v0, 0x0

    .line 120
    const/4 v1, 0x0

    .line 121
    invoke-static {v4, p0, v0, v1, p1}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    throw v1
.end method

.method public final e0()C
    .locals 4

    .line 1
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lhk/a;->l()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    const-string v1, "Expected single char, but got \'"

    .line 21
    .line 22
    const/16 v2, 0x27

    .line 23
    .line 24
    invoke-static {v2, v1, v0}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v1, 0x6

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {p0, v0, v3, v2, v1}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    throw v2
.end method

.method public final g()Lgk/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/U;->b:Lgk/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ldk/e;",
            "I",
            "Lbk/b<",
            "+TT;>;TT;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lhk/a0;->MAP:Lhk/a0;

    .line 12
    .line 13
    iget-object v1, p0, Lhk/U;->c:Lhk/a0;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v1, v0, :cond_0

    .line 17
    .line 18
    and-int/lit8 v0, p2, 0x1

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    move v0, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v1, p0, Lhk/U;->d:Lhk/a;

    .line 26
    .line 27
    const/4 v3, -0x2

    .line 28
    iget-object v1, v1, Lhk/a;->b:Lhk/C;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v4, v1, Lhk/C;->b:[I

    .line 33
    .line 34
    iget v5, v1, Lhk/C;->c:I

    .line 35
    .line 36
    aget v4, v4, v5

    .line 37
    .line 38
    if-ne v4, v3, :cond_1

    .line 39
    .line 40
    iget-object v4, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 41
    .line 42
    sget-object v6, Lhk/C$a;->a:Lhk/C$a;

    .line 43
    .line 44
    aput-object v6, v4, v5

    .line 45
    .line 46
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Lde/f;->i0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object p1, v1, Lhk/C;->b:[I

    .line 53
    .line 54
    iget p2, v1, Lhk/C;->c:I

    .line 55
    .line 56
    aget p1, p1, p2

    .line 57
    .line 58
    if-eq p1, v3, :cond_2

    .line 59
    .line 60
    add-int/2addr p2, v2

    .line 61
    iput p2, v1, Lhk/C;->c:I

    .line 62
    .line 63
    iget-object p1, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 64
    .line 65
    array-length p3, p1

    .line 66
    if-ne p2, p3, :cond_2

    .line 67
    .line 68
    mul-int/lit8 p2, p2, 0x2

    .line 69
    .line 70
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string p3, "copyOf(...)"

    .line 75
    .line 76
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iput-object p1, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 80
    .line 81
    iget-object p1, v1, Lhk/C;->b:[I

    .line 82
    .line 83
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([II)[I

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-object p1, v1, Lhk/C;->b:[I

    .line 91
    .line 92
    :cond_2
    iget-object p1, v1, Lhk/C;->a:[Ljava/lang/Object;

    .line 93
    .line 94
    iget p2, v1, Lhk/C;->c:I

    .line 95
    .line 96
    aput-object p0, p1, p2

    .line 97
    .line 98
    iget-object p1, v1, Lhk/C;->b:[I

    .line 99
    .line 100
    aput v3, p1, p2

    .line 101
    .line 102
    :cond_3
    return-object p0
.end method

.method public final p0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lhk/U;->h:Lgk/i;

    .line 2
    .line 3
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 4
    .line 5
    iget-boolean v0, v0, Lgk/i;->c:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lhk/a;->m()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lhk/a;->j()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final s0(Ldk/e;)Lek/c;
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lhk/W;->a(Ldk/e;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance p1, Lhk/t;

    .line 13
    .line 14
    iget-object v0, p0, Lhk/U;->d:Lhk/a;

    .line 15
    .line 16
    iget-object p0, p0, Lhk/U;->b:Lgk/c;

    .line 17
    .line 18
    invoke-direct {p1, v0, p0}, Lhk/t;-><init>(Lhk/a;Lgk/c;)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    return-object p0
.end method

.method public final t0()Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lhk/U;->j:Lhk/v;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    iget-boolean v1, v1, Lhk/v;->b:Z

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lhk/U;->d:Lhk/a;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-virtual {p0, v1}, Lhk/a;->C(Z)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    return v0
.end method

.method public final v0(Ldk/e;)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "descriptor"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v2, Lhk/U$b;->a:[I

    .line 11
    .line 12
    iget-object v3, v0, Lhk/U;->c:Lhk/a0;

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    aget v2, v2, v4

    .line 19
    .line 20
    iget-object v4, v0, Lhk/U;->d:Lhk/a;

    .line 21
    .line 22
    const-string v5, "object"

    .line 23
    .line 24
    const/4 v6, 0x1

    .line 25
    const/4 v7, -0x1

    .line 26
    const/4 v8, 0x2

    .line 27
    const/4 v9, 0x4

    .line 28
    const/4 v10, 0x0

    .line 29
    const/4 v11, 0x0

    .line 30
    const/16 v12, 0x3a

    .line 31
    .line 32
    iget-object v13, v0, Lhk/U;->b:Lgk/c;

    .line 33
    .line 34
    iget-object v14, v4, Lhk/a;->b:Lhk/C;

    .line 35
    .line 36
    if-eq v2, v8, :cond_27

    .line 37
    .line 38
    const/4 v8, 0x6

    .line 39
    if-eq v2, v9, :cond_4

    .line 40
    .line 41
    invoke-virtual {v4}, Lhk/a;->B()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-virtual {v4}, Lhk/a;->c()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget v2, v0, Lhk/U;->f:I

    .line 52
    .line 53
    if-eq v2, v7, :cond_1

    .line 54
    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    const-string v0, "Expected end of the array or comma"

    .line 59
    .line 60
    invoke-static {v4, v0, v10, v11, v8}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    throw v11

    .line 64
    :cond_1
    :goto_0
    add-int/lit8 v7, v2, 0x1

    .line 65
    .line 66
    iput v7, v0, Lhk/U;->f:I

    .line 67
    .line 68
    goto/16 :goto_17

    .line 69
    .line 70
    :cond_2
    if-nez v1, :cond_3

    .line 71
    .line 72
    goto/16 :goto_17

    .line 73
    .line 74
    :cond_3
    iget-object v0, v13, Lgk/c;->a:Lgk/i;

    .line 75
    .line 76
    const-string v0, "array"

    .line 77
    .line 78
    invoke-static {v4, v0}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v11

    .line 82
    :cond_4
    invoke-virtual {v4}, Lhk/a;->B()Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    :goto_1
    invoke-virtual {v4}, Lhk/a;->c()Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    const-wide/16 v16, 0x1

    .line 91
    .line 92
    iget-object v8, v0, Lhk/U;->j:Lhk/v;

    .line 93
    .line 94
    if-eqz v9, :cond_20

    .line 95
    .line 96
    iget-object v2, v0, Lhk/U;->h:Lgk/i;

    .line 97
    .line 98
    iget-boolean v9, v2, Lgk/i;->c:Z

    .line 99
    .line 100
    if-eqz v9, :cond_5

    .line 101
    .line 102
    invoke-virtual {v4}, Lhk/a;->m()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v18

    .line 106
    :goto_2
    move/from16 v19, v7

    .line 107
    .line 108
    move-object/from16 v7, v18

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_5
    invoke-virtual {v4}, Lhk/a;->e()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v18

    .line 115
    goto :goto_2

    .line 116
    :goto_3
    invoke-virtual {v4, v12}, Lhk/a;->h(C)V

    .line 117
    .line 118
    .line 119
    invoke-static {v1, v13, v7}, Lhk/B;->a(Ldk/e;Lgk/c;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    const/4 v11, -0x3

    .line 124
    if-eq v12, v11, :cond_f

    .line 125
    .line 126
    iget-boolean v2, v2, Lgk/i;->g:Z

    .line 127
    .line 128
    if-eqz v2, :cond_b

    .line 129
    .line 130
    invoke-interface {v1, v12}, Ldk/e;->i(I)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    invoke-interface {v1, v12}, Ldk/e;->g(I)Ldk/e;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    if-eqz v2, :cond_6

    .line 139
    .line 140
    invoke-interface {v15}, Ldk/e;->b()Z

    .line 141
    .line 142
    .line 143
    move-result v21

    .line 144
    if-nez v21, :cond_6

    .line 145
    .line 146
    invoke-virtual {v4, v6}, Lhk/a;->C(Z)Z

    .line 147
    .line 148
    .line 149
    move-result v21

    .line 150
    if-eqz v21, :cond_6

    .line 151
    .line 152
    move/from16 v21, v6

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_6
    move/from16 v21, v6

    .line 156
    .line 157
    invoke-interface {v15}, Ldk/e;->getKind()Ldk/i;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    sget-object v11, Ldk/i$b;->a:Ldk/i$b;

    .line 162
    .line 163
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-eqz v6, :cond_c

    .line 168
    .line 169
    invoke-interface {v15}, Ldk/e;->b()Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-eqz v6, :cond_7

    .line 174
    .line 175
    invoke-virtual {v4, v10}, Lhk/a;->C(Z)Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-eqz v6, :cond_7

    .line 180
    .line 181
    goto :goto_7

    .line 182
    :cond_7
    invoke-virtual {v4, v9}, Lhk/a;->x(Z)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    if-nez v6, :cond_8

    .line 187
    .line 188
    goto :goto_7

    .line 189
    :cond_8
    invoke-static {v15, v13, v6}, Lhk/B;->a(Ldk/e;Lgk/c;Ljava/lang/String;)I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    iget-object v11, v13, Lgk/c;->a:Lgk/i;

    .line 194
    .line 195
    iget-boolean v11, v11, Lgk/i;->e:Z

    .line 196
    .line 197
    if-nez v11, :cond_9

    .line 198
    .line 199
    invoke-interface {v15}, Ldk/e;->b()Z

    .line 200
    .line 201
    .line 202
    move-result v11

    .line 203
    if-eqz v11, :cond_9

    .line 204
    .line 205
    move/from16 v11, v21

    .line 206
    .line 207
    :goto_4
    const/4 v15, -0x3

    .line 208
    goto :goto_5

    .line 209
    :cond_9
    move v11, v10

    .line 210
    goto :goto_4

    .line 211
    :goto_5
    if-ne v6, v15, :cond_c

    .line 212
    .line 213
    if-nez v2, :cond_a

    .line 214
    .line 215
    if-eqz v11, :cond_c

    .line 216
    .line 217
    :cond_a
    invoke-virtual {v4}, Lhk/a;->j()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    :goto_6
    invoke-virtual {v4}, Lhk/a;->B()Z

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    move v6, v10

    .line 225
    goto :goto_9

    .line 226
    :cond_b
    move/from16 v21, v6

    .line 227
    .line 228
    :cond_c
    :goto_7
    if-eqz v8, :cond_d

    .line 229
    .line 230
    iget-object v0, v8, Lhk/v;->a:Lfk/v;

    .line 231
    .line 232
    const/16 v1, 0x40

    .line 233
    .line 234
    if-ge v12, v1, :cond_e

    .line 235
    .line 236
    iget-wide v1, v0, Lfk/v;->c:J

    .line 237
    .line 238
    shl-long v4, v16, v12

    .line 239
    .line 240
    or-long/2addr v1, v4

    .line 241
    iput-wide v1, v0, Lfk/v;->c:J

    .line 242
    .line 243
    :cond_d
    :goto_8
    move v7, v12

    .line 244
    goto/16 :goto_17

    .line 245
    .line 246
    :cond_e
    ushr-int/lit8 v1, v12, 0x6

    .line 247
    .line 248
    add-int/lit8 v1, v1, -0x1

    .line 249
    .line 250
    and-int/lit8 v2, v12, 0x3f

    .line 251
    .line 252
    iget-object v0, v0, Lfk/v;->d:[J

    .line 253
    .line 254
    aget-wide v4, v0, v1

    .line 255
    .line 256
    shl-long v6, v16, v2

    .line 257
    .line 258
    or-long/2addr v4, v6

    .line 259
    aput-wide v4, v0, v1

    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_f
    move/from16 v21, v6

    .line 263
    .line 264
    move v2, v10

    .line 265
    :goto_9
    if-eqz v6, :cond_1f

    .line 266
    .line 267
    invoke-static {v1, v13}, Lhk/B;->c(Ldk/e;Lgk/c;)Z

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    if-nez v2, :cond_13

    .line 272
    .line 273
    iget-object v2, v0, Lhk/U;->g:Lhk/U$a;

    .line 274
    .line 275
    if-eqz v2, :cond_10

    .line 276
    .line 277
    iget-object v6, v2, Lhk/U$a;->a:Ljava/lang/String;

    .line 278
    .line 279
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v6

    .line 283
    if-eqz v6, :cond_10

    .line 284
    .line 285
    const/4 v6, 0x0

    .line 286
    iput-object v6, v2, Lhk/U$a;->a:Ljava/lang/String;

    .line 287
    .line 288
    goto :goto_a

    .line 289
    :cond_10
    iget v0, v14, Lhk/C;->c:I

    .line 290
    .line 291
    iget-object v1, v14, Lhk/C;->b:[I

    .line 292
    .line 293
    aget v2, v1, v0

    .line 294
    .line 295
    const/4 v3, -0x2

    .line 296
    if-ne v2, v3, :cond_11

    .line 297
    .line 298
    aput v19, v1, v0

    .line 299
    .line 300
    add-int/lit8 v0, v0, -0x1

    .line 301
    .line 302
    iput v0, v14, Lhk/C;->c:I

    .line 303
    .line 304
    :cond_11
    iget v0, v14, Lhk/C;->c:I

    .line 305
    .line 306
    move/from16 v1, v19

    .line 307
    .line 308
    if-eq v0, v1, :cond_12

    .line 309
    .line 310
    add-int/2addr v0, v1

    .line 311
    iput v0, v14, Lhk/C;->c:I

    .line 312
    .line 313
    :cond_12
    iget v0, v4, Lhk/a;->a:I

    .line 314
    .line 315
    invoke-virtual {v4, v10, v0}, Lhk/a;->A(II)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    const/4 v1, 0x6

    .line 320
    invoke-static {v0, v7, v10, v1}, LGj/A;->S(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    new-instance v1, Lhk/u;

    .line 325
    .line 326
    const-string v2, "Encountered an unknown key \'"

    .line 327
    .line 328
    const-string v3, "\' at offset "

    .line 329
    .line 330
    const-string v5, " at path: "

    .line 331
    .line 332
    invoke-static {v2, v0, v7, v3, v5}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v14}, Lhk/C;->a()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    const-string v3, "\nUse \'ignoreUnknownKeys = true\' in \'Json {}\' builder or \'@JsonIgnoreUnknownKeys\' annotation to ignore unknown keys.\nJSON input: "

    .line 344
    .line 345
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v4}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-static {v0, v3}, LO1/q;->o(ILjava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-direct {v1, v0}, Lhk/u;-><init>(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    throw v1

    .line 367
    :cond_13
    :goto_a
    new-instance v6, Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v4}, Lhk/a;->w()B

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    const/16 v7, 0x8

    .line 377
    .line 378
    if-eq v2, v7, :cond_14

    .line 379
    .line 380
    const/4 v8, 0x6

    .line 381
    if-eq v2, v8, :cond_14

    .line 382
    .line 383
    invoke-virtual {v4}, Lhk/a;->l()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    const/4 v11, 0x6

    .line 387
    goto/16 :goto_10

    .line 388
    .line 389
    :cond_14
    :goto_b
    invoke-virtual {v4}, Lhk/a;->w()B

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    move/from16 v8, v21

    .line 394
    .line 395
    if-ne v2, v8, :cond_17

    .line 396
    .line 397
    if-eqz v9, :cond_15

    .line 398
    .line 399
    invoke-virtual {v4}, Lhk/a;->l()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    goto :goto_c

    .line 403
    :cond_15
    invoke-virtual {v4}, Lhk/a;->e()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    :cond_16
    :goto_c
    const/16 v21, 0x1

    .line 407
    .line 408
    goto :goto_b

    .line 409
    :cond_17
    if-eq v2, v7, :cond_1e

    .line 410
    .line 411
    const/4 v8, 0x6

    .line 412
    if-ne v2, v8, :cond_18

    .line 413
    .line 414
    move v11, v8

    .line 415
    goto :goto_e

    .line 416
    :cond_18
    const/16 v8, 0x9

    .line 417
    .line 418
    if-ne v2, v8, :cond_1a

    .line 419
    .line 420
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    check-cast v2, Ljava/lang/Number;

    .line 425
    .line 426
    invoke-virtual {v2}, Ljava/lang/Number;->byteValue()B

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    if-ne v2, v7, :cond_19

    .line 431
    .line 432
    invoke-static {v6}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    :goto_d
    const/4 v11, 0x6

    .line 436
    goto :goto_f

    .line 437
    :cond_19
    iget v0, v4, Lhk/a;->a:I

    .line 438
    .line 439
    new-instance v1, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    const-string v2, "found ] instead of } at path: "

    .line 442
    .line 443
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    invoke-virtual {v4}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    invoke-static {v1, v2, v0}, LO1/q;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lhk/u;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    throw v0

    .line 462
    :cond_1a
    const/4 v8, 0x7

    .line 463
    if-ne v2, v8, :cond_1c

    .line 464
    .line 465
    invoke-static {v6}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    check-cast v2, Ljava/lang/Number;

    .line 470
    .line 471
    invoke-virtual {v2}, Ljava/lang/Number;->byteValue()B

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    const/4 v8, 0x6

    .line 476
    if-ne v2, v8, :cond_1b

    .line 477
    .line 478
    invoke-static {v6}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    goto :goto_d

    .line 482
    :cond_1b
    iget v0, v4, Lhk/a;->a:I

    .line 483
    .line 484
    new-instance v1, Ljava/lang/StringBuilder;

    .line 485
    .line 486
    const-string v2, "found } instead of ] at path: "

    .line 487
    .line 488
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-virtual {v4}, Lhk/a;->t()Ljava/lang/CharSequence;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    invoke-static {v1, v2, v0}, LO1/q;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lhk/u;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    throw v0

    .line 507
    :cond_1c
    const/16 v8, 0xa

    .line 508
    .line 509
    if-eq v2, v8, :cond_1d

    .line 510
    .line 511
    goto :goto_d

    .line 512
    :cond_1d
    const-string v0, "Unexpected end of input due to malformed JSON during ignoring unknown keys"

    .line 513
    .line 514
    const/4 v6, 0x0

    .line 515
    const/4 v11, 0x6

    .line 516
    invoke-static {v4, v0, v10, v6, v11}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 517
    .line 518
    .line 519
    throw v6

    .line 520
    :cond_1e
    const/4 v11, 0x6

    .line 521
    :goto_e
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    :goto_f
    invoke-virtual {v4}, Lhk/a;->f()B

    .line 529
    .line 530
    .line 531
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    if-nez v2, :cond_16

    .line 536
    .line 537
    :goto_10
    invoke-virtual {v4}, Lhk/a;->B()Z

    .line 538
    .line 539
    .line 540
    move-result v2

    .line 541
    move v8, v11

    .line 542
    const/4 v6, 0x1

    .line 543
    const/4 v7, -0x1

    .line 544
    :goto_11
    const/4 v11, 0x0

    .line 545
    const/16 v12, 0x3a

    .line 546
    .line 547
    goto/16 :goto_1

    .line 548
    .line 549
    :cond_1f
    const/4 v6, 0x1

    .line 550
    const/4 v7, -0x1

    .line 551
    const/4 v8, 0x6

    .line 552
    goto :goto_11

    .line 553
    :cond_20
    if-nez v2, :cond_26

    .line 554
    .line 555
    if-eqz v8, :cond_25

    .line 556
    .line 557
    iget-object v0, v8, Lhk/v;->a:Lfk/v;

    .line 558
    .line 559
    iget-object v1, v0, Lfk/v;->a:Ldk/e;

    .line 560
    .line 561
    invoke-interface {v1}, Ldk/e;->d()I

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    :cond_21
    iget-wide v4, v0, Lfk/v;->c:J

    .line 566
    .line 567
    const-wide/16 v6, -0x1

    .line 568
    .line 569
    cmp-long v8, v4, v6

    .line 570
    .line 571
    iget-object v9, v0, Lfk/v;->b:Lhk/v$a;

    .line 572
    .line 573
    if-eqz v8, :cond_22

    .line 574
    .line 575
    not-long v4, v4

    .line 576
    invoke-static {v4, v5}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 577
    .line 578
    .line 579
    move-result v4

    .line 580
    iget-wide v5, v0, Lfk/v;->c:J

    .line 581
    .line 582
    shl-long v7, v16, v4

    .line 583
    .line 584
    or-long/2addr v5, v7

    .line 585
    iput-wide v5, v0, Lfk/v;->c:J

    .line 586
    .line 587
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 588
    .line 589
    .line 590
    move-result-object v5

    .line 591
    invoke-virtual {v9, v1, v5}, Lhk/v$a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 592
    .line 593
    .line 594
    move-result-object v5

    .line 595
    check-cast v5, Ljava/lang/Boolean;

    .line 596
    .line 597
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 598
    .line 599
    .line 600
    move-result v5

    .line 601
    if-eqz v5, :cond_21

    .line 602
    .line 603
    move v7, v4

    .line 604
    goto/16 :goto_17

    .line 605
    .line 606
    :cond_22
    const/16 v4, 0x40

    .line 607
    .line 608
    if-le v2, v4, :cond_25

    .line 609
    .line 610
    iget-object v0, v0, Lfk/v;->d:[J

    .line 611
    .line 612
    array-length v2, v0

    .line 613
    :goto_12
    if-ge v10, v2, :cond_25

    .line 614
    .line 615
    add-int/lit8 v4, v10, 0x1

    .line 616
    .line 617
    mul-int/lit8 v5, v4, 0x40

    .line 618
    .line 619
    aget-wide v11, v0, v10

    .line 620
    .line 621
    :goto_13
    cmp-long v8, v11, v6

    .line 622
    .line 623
    if-eqz v8, :cond_24

    .line 624
    .line 625
    not-long v6, v11

    .line 626
    invoke-static {v6, v7}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 627
    .line 628
    .line 629
    move-result v6

    .line 630
    shl-long v7, v16, v6

    .line 631
    .line 632
    or-long/2addr v11, v7

    .line 633
    add-int/2addr v6, v5

    .line 634
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 635
    .line 636
    .line 637
    move-result-object v7

    .line 638
    invoke-virtual {v9, v1, v7}, Lhk/v$a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v7

    .line 642
    check-cast v7, Ljava/lang/Boolean;

    .line 643
    .line 644
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 645
    .line 646
    .line 647
    move-result v7

    .line 648
    if-eqz v7, :cond_23

    .line 649
    .line 650
    aput-wide v11, v0, v10

    .line 651
    .line 652
    move v7, v6

    .line 653
    goto :goto_17

    .line 654
    :cond_23
    const-wide/16 v6, -0x1

    .line 655
    .line 656
    goto :goto_13

    .line 657
    :cond_24
    aput-wide v11, v0, v10

    .line 658
    .line 659
    move v10, v4

    .line 660
    const-wide/16 v6, -0x1

    .line 661
    .line 662
    goto :goto_12

    .line 663
    :cond_25
    const/4 v7, -0x1

    .line 664
    goto :goto_17

    .line 665
    :cond_26
    iget-object v0, v13, Lgk/c;->a:Lgk/i;

    .line 666
    .line 667
    invoke-static {v4, v5}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    const/16 v20, 0x0

    .line 671
    .line 672
    throw v20

    .line 673
    :cond_27
    iget v1, v0, Lhk/U;->f:I

    .line 674
    .line 675
    rem-int/lit8 v2, v1, 0x2

    .line 676
    .line 677
    if-eqz v2, :cond_28

    .line 678
    .line 679
    const/4 v8, 0x1

    .line 680
    goto :goto_14

    .line 681
    :cond_28
    move v8, v10

    .line 682
    :goto_14
    if-eqz v8, :cond_29

    .line 683
    .line 684
    const/4 v2, -0x1

    .line 685
    if-eq v1, v2, :cond_2a

    .line 686
    .line 687
    invoke-virtual {v4}, Lhk/a;->B()Z

    .line 688
    .line 689
    .line 690
    move-result v10

    .line 691
    goto :goto_15

    .line 692
    :cond_29
    const/16 v1, 0x3a

    .line 693
    .line 694
    const/4 v2, -0x1

    .line 695
    invoke-virtual {v4, v1}, Lhk/a;->h(C)V

    .line 696
    .line 697
    .line 698
    :cond_2a
    :goto_15
    invoke-virtual {v4}, Lhk/a;->c()Z

    .line 699
    .line 700
    .line 701
    move-result v1

    .line 702
    if-eqz v1, :cond_2f

    .line 703
    .line 704
    if-eqz v8, :cond_2e

    .line 705
    .line 706
    iget v1, v0, Lhk/U;->f:I

    .line 707
    .line 708
    if-ne v1, v2, :cond_2c

    .line 709
    .line 710
    iget v1, v4, Lhk/a;->a:I

    .line 711
    .line 712
    if-nez v10, :cond_2b

    .line 713
    .line 714
    goto :goto_16

    .line 715
    :cond_2b
    const-string v0, "Unexpected leading comma"

    .line 716
    .line 717
    const/4 v6, 0x0

    .line 718
    invoke-static {v4, v0, v1, v6, v9}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 719
    .line 720
    .line 721
    throw v6

    .line 722
    :cond_2c
    const/4 v6, 0x0

    .line 723
    iget v1, v4, Lhk/a;->a:I

    .line 724
    .line 725
    if-eqz v10, :cond_2d

    .line 726
    .line 727
    goto :goto_16

    .line 728
    :cond_2d
    const-string v0, "Expected comma after the key-value pair"

    .line 729
    .line 730
    invoke-static {v4, v0, v1, v6, v9}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 731
    .line 732
    .line 733
    throw v6

    .line 734
    :cond_2e
    :goto_16
    iget v1, v0, Lhk/U;->f:I

    .line 735
    .line 736
    const/16 v21, 0x1

    .line 737
    .line 738
    add-int/lit8 v7, v1, 0x1

    .line 739
    .line 740
    iput v7, v0, Lhk/U;->f:I

    .line 741
    .line 742
    goto :goto_17

    .line 743
    :cond_2f
    if-nez v10, :cond_31

    .line 744
    .line 745
    move v7, v2

    .line 746
    :goto_17
    sget-object v0, Lhk/a0;->MAP:Lhk/a0;

    .line 747
    .line 748
    if-eq v3, v0, :cond_30

    .line 749
    .line 750
    iget-object v0, v14, Lhk/C;->b:[I

    .line 751
    .line 752
    iget v1, v14, Lhk/C;->c:I

    .line 753
    .line 754
    aput v7, v0, v1

    .line 755
    .line 756
    :cond_30
    return v7

    .line 757
    :cond_31
    iget-object v0, v13, Lgk/c;->a:Lgk/i;

    .line 758
    .line 759
    invoke-static {v4, v5}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 760
    .line 761
    .line 762
    const/16 v20, 0x0

    .line 763
    .line 764
    throw v20
.end method
