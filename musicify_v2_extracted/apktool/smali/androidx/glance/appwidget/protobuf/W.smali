.class public final Landroidx/glance/appwidget/protobuf/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/glance/appwidget/protobuf/g0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/glance/appwidget/protobuf/S;

.field public final b:Landroidx/glance/appwidget/protobuf/m0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/m0<",
            "**>;"
        }
    .end annotation
.end field

.field public final c:Z

.field public final d:Landroidx/glance/appwidget/protobuf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/q<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/glance/appwidget/protobuf/m0;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/S;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/glance/appwidget/protobuf/m0<",
            "**>;",
            "Landroidx/glance/appwidget/protobuf/q<",
            "*>;",
            "Landroidx/glance/appwidget/protobuf/S;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 5
    .line 6
    invoke-virtual {p2, p3}, Landroidx/glance/appwidget/protobuf/q;->e(Landroidx/glance/appwidget/protobuf/S;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput-boolean p1, p0, Landroidx/glance/appwidget/protobuf/W;->c:Z

    .line 11
    .line 12
    iput-object p2, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 13
    .line 14
    iput-object p3, p0, Landroidx/glance/appwidget/protobuf/W;->a:Landroidx/glance/appwidget/protobuf/S;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/glance/appwidget/protobuf/h0;->a:Ljava/lang/Class;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p2}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/glance/appwidget/protobuf/m0;->k(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1, v1}, Landroidx/glance/appwidget/protobuf/m0;->o(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/W;->c:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 25
    .line 26
    invoke-static {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/h0;->k(Landroidx/glance/appwidget/protobuf/q;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->j(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->d()Z

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->a:Landroidx/glance/appwidget/protobuf/S;

    .line 2
    .line 3
    instance-of v0, p0, Landroidx/glance/appwidget/protobuf/x;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Landroidx/glance/appwidget/protobuf/x;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x;->o()Landroidx/glance/appwidget/protobuf/x;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/S;->newBuilderForType()Landroidx/glance/appwidget/protobuf/x$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->e()Landroidx/glance/appwidget/protobuf/x;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final e(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v5, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {v5, p1}, Landroidx/glance/appwidget/protobuf/m0;->f(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 8
    .line 9
    invoke-virtual {v3, p1}, Landroidx/glance/appwidget/protobuf/q;->d(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    :goto_0
    :try_start_0
    invoke-virtual {p2}, Landroidx/glance/appwidget/protobuf/k;->a()I

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    const v1, 0x7fffffff

    .line 18
    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v5, p1, v6}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    move-object v0, p0

    .line 27
    move-object v1, p2

    .line 28
    move-object v2, p3

    .line 29
    :try_start_1
    invoke-virtual/range {v0 .. v6}, Landroidx/glance/appwidget/protobuf/W;->k(Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/t;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    move-object p2, v1

    .line 37
    move-object p3, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v5, p1, v6}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    invoke-virtual {v5, p1, v6}, Landroidx/glance/appwidget/protobuf/m0;->n(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public final f(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/glance/appwidget/protobuf/t0;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/t;->f()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1, p2}, Landroidx/glance/appwidget/protobuf/m0;->q(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/t0;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Landroidx/glance/appwidget/protobuf/t$b;

    .line 38
    .line 39
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/t$b;->h()Landroidx/glance/appwidget/protobuf/s0;

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0
.end method

.method public final g(Landroidx/glance/appwidget/protobuf/x;)I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/n0;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Landroidx/glance/appwidget/protobuf/W;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    mul-int/lit8 v0, v0, 0x35

    .line 22
    .line 23
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    add-int/2addr p0, v0

    .line 30
    return p0

    .line 31
    :cond_0
    return v0
.end method

.method public final h(Ljava/lang/Object;[BIILandroidx/glance/appwidget/protobuf/e$a;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;[BII",
            "Landroidx/glance/appwidget/protobuf/e$a;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    const/4 v7, 0x3

    .line 10
    move-object/from16 v1, p1

    .line 11
    .line 12
    check-cast v1, Landroidx/glance/appwidget/protobuf/x;

    .line 13
    .line 14
    iget-object v3, v1, Landroidx/glance/appwidget/protobuf/x;->unknownFields:Landroidx/glance/appwidget/protobuf/n0;

    .line 15
    .line 16
    sget-object v5, Landroidx/glance/appwidget/protobuf/n0;->f:Landroidx/glance/appwidget/protobuf/n0;

    .line 17
    .line 18
    if-ne v3, v5, :cond_0

    .line 19
    .line 20
    new-instance v3, Landroidx/glance/appwidget/protobuf/n0;

    .line 21
    .line 22
    invoke-direct {v3}, Landroidx/glance/appwidget/protobuf/n0;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v3, v1, Landroidx/glance/appwidget/protobuf/x;->unknownFields:Landroidx/glance/appwidget/protobuf/n0;

    .line 26
    .line 27
    :cond_0
    move-object v5, v3

    .line 28
    move-object/from16 v1, p1

    .line 29
    .line 30
    check-cast v1, Landroidx/glance/appwidget/protobuf/x$c;

    .line 31
    .line 32
    iget-object v3, v1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 33
    .line 34
    iget-boolean v8, v3, Landroidx/glance/appwidget/protobuf/t;->b:Z

    .line 35
    .line 36
    if-eqz v8, :cond_1

    .line 37
    .line 38
    invoke-virtual {v3}, Landroidx/glance/appwidget/protobuf/t;->a()Landroidx/glance/appwidget/protobuf/t;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iput-object v3, v1, Landroidx/glance/appwidget/protobuf/x$c;->extensions:Landroidx/glance/appwidget/protobuf/t;

    .line 43
    .line 44
    :cond_1
    const/4 v8, 0x0

    .line 45
    move/from16 v1, p3

    .line 46
    .line 47
    move-object v3, v8

    .line 48
    :goto_0
    if-ge v1, v4, :cond_c

    .line 49
    .line 50
    move-object v9, v3

    .line 51
    invoke-static {v2, v1, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget v1, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 56
    .line 57
    const/16 v10, 0xb

    .line 58
    .line 59
    iget-object v11, v0, Landroidx/glance/appwidget/protobuf/W;->a:Landroidx/glance/appwidget/protobuf/S;

    .line 60
    .line 61
    iget-object v12, v0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 62
    .line 63
    const/4 v13, 0x2

    .line 64
    iget-object v14, v6, Landroidx/glance/appwidget/protobuf/e$a;->d:Landroidx/glance/appwidget/protobuf/p;

    .line 65
    .line 66
    if-eq v1, v10, :cond_4

    .line 67
    .line 68
    and-int/lit8 v10, v1, 0x7

    .line 69
    .line 70
    if-ne v10, v13, :cond_3

    .line 71
    .line 72
    ushr-int/lit8 v9, v1, 0x3

    .line 73
    .line 74
    invoke-virtual {v12, v14, v11, v9}, Landroidx/glance/appwidget/protobuf/q;->b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    if-nez v9, :cond_2

    .line 79
    .line 80
    invoke-static/range {v1 .. v6}, Landroidx/glance/appwidget/protobuf/e;->e(I[BIILandroidx/glance/appwidget/protobuf/n0;Landroidx/glance/appwidget/protobuf/e$a;)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    :goto_1
    move-object v3, v9

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    sget-object v0, Landroidx/glance/appwidget/protobuf/d0;->c:Landroidx/glance/appwidget/protobuf/d0;

    .line 87
    .line 88
    throw v8

    .line 89
    :cond_3
    invoke-static {v1, v2, v3, v4, v6}, Landroidx/glance/appwidget/protobuf/e;->l(I[BIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    const/4 v1, 0x0

    .line 95
    move-object v10, v8

    .line 96
    :goto_2
    if-ge v3, v4, :cond_a

    .line 97
    .line 98
    invoke-static {v2, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    iget v15, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 103
    .line 104
    move-object/from16 p1, v8

    .line 105
    .line 106
    ushr-int/lit8 v8, v15, 0x3

    .line 107
    .line 108
    and-int/lit8 v7, v15, 0x7

    .line 109
    .line 110
    if-eq v8, v13, :cond_7

    .line 111
    .line 112
    const/4 v13, 0x3

    .line 113
    if-eq v8, v13, :cond_5

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_5
    if-nez v9, :cond_6

    .line 117
    .line 118
    const/4 v8, 0x2

    .line 119
    if-ne v7, v8, :cond_8

    .line 120
    .line 121
    invoke-static {v2, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->a([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    iget-object v7, v6, Landroidx/glance/appwidget/protobuf/e$a;->c:Ljava/lang/Object;

    .line 126
    .line 127
    move-object v10, v7

    .line 128
    check-cast v10, Landroidx/glance/appwidget/protobuf/i;

    .line 129
    .line 130
    :goto_3
    move-object/from16 v8, p1

    .line 131
    .line 132
    const/4 v7, 0x3

    .line 133
    const/4 v13, 0x2

    .line 134
    goto :goto_2

    .line 135
    :cond_6
    sget-object v0, Landroidx/glance/appwidget/protobuf/d0;->c:Landroidx/glance/appwidget/protobuf/d0;

    .line 136
    .line 137
    throw p1

    .line 138
    :cond_7
    if-nez v7, :cond_8

    .line 139
    .line 140
    invoke-static {v2, v3, v6}, Landroidx/glance/appwidget/protobuf/e;->g([BILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    iget v1, v6, Landroidx/glance/appwidget/protobuf/e$a;->a:I

    .line 145
    .line 146
    invoke-virtual {v12, v14, v11, v1}, Landroidx/glance/appwidget/protobuf/q;->b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    goto :goto_3

    .line 151
    :cond_8
    :goto_4
    const/16 v7, 0xc

    .line 152
    .line 153
    if-ne v15, v7, :cond_9

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_9
    invoke-static {v15, v2, v3, v4, v6}, Landroidx/glance/appwidget/protobuf/e;->l(I[BIILandroidx/glance/appwidget/protobuf/e$a;)I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    goto :goto_3

    .line 161
    :cond_a
    move-object/from16 p1, v8

    .line 162
    .line 163
    :goto_5
    const/16 v16, 0x3

    .line 164
    .line 165
    if-eqz v10, :cond_b

    .line 166
    .line 167
    shl-int/lit8 v1, v1, 0x3

    .line 168
    .line 169
    const/4 v8, 0x2

    .line 170
    or-int/2addr v1, v8

    .line 171
    invoke-virtual {v5, v1, v10}, Landroidx/glance/appwidget/protobuf/n0;->c(ILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_b
    move-object/from16 v8, p1

    .line 175
    .line 176
    move v1, v3

    .line 177
    move-object v3, v9

    .line 178
    move/from16 v7, v16

    .line 179
    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_c
    if-ne v1, v4, :cond_d

    .line 183
    .line 184
    return-void

    .line 185
    :cond_d
    invoke-static {}, Landroidx/glance/appwidget/protobuf/A;->f()Landroidx/glance/appwidget/protobuf/A;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    throw v0
.end method

.method public final i(Landroidx/glance/appwidget/protobuf/a;)I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/glance/appwidget/protobuf/m0;->i(Ljava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Landroidx/glance/appwidget/protobuf/W;->c:Z

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 22
    .line 23
    iget-object p1, p0, Landroidx/glance/appwidget/protobuf/j0;->a:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v1, 0x0

    .line 30
    if-gtz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0;->d()Ljava/util/Set;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Ljava/util/Map$Entry;

    .line 52
    .line 53
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/t;->c(Ljava/util/Map$Entry;)I

    .line 54
    .line 55
    .line 56
    throw v1

    .line 57
    :cond_1
    const/4 p1, 0x0

    .line 58
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/j0;->c(I)Ljava/util/Map$Entry;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/t;->c(Ljava/util/Map$Entry;)I

    .line 63
    .line 64
    .line 65
    throw v1

    .line 66
    :cond_2
    :goto_0
    return v0
.end method

.method public final j(Landroidx/glance/appwidget/protobuf/x;Landroidx/glance/appwidget/protobuf/x;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/W;->b:Landroidx/glance/appwidget/protobuf/m0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, p2}, Landroidx/glance/appwidget/protobuf/m0;->g(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/n0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Landroidx/glance/appwidget/protobuf/n0;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/W;->c:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->d:Landroidx/glance/appwidget/protobuf/q;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2}, Landroidx/glance/appwidget/protobuf/q;->c(Ljava/lang/Object;)Landroidx/glance/appwidget/protobuf/t;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1, p0}, Landroidx/glance/appwidget/protobuf/t;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method public final k(Landroidx/glance/appwidget/protobuf/k;Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/q;Landroidx/glance/appwidget/protobuf/t;Landroidx/glance/appwidget/protobuf/m0;Ljava/lang/Object;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget p4, p1, Landroidx/glance/appwidget/protobuf/k;->b:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/16 v2, 0xb

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/W;->a:Landroidx/glance/appwidget/protobuf/S;

    .line 8
    .line 9
    if-eq p4, v2, :cond_2

    .line 10
    .line 11
    and-int/lit8 v2, p4, 0x7

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    if-ne v2, v3, :cond_1

    .line 15
    .line 16
    ushr-int/lit8 p4, p4, 0x3

    .line 17
    .line 18
    invoke-virtual {p3, p2, p0, p4}, Landroidx/glance/appwidget/protobuf/q;->b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p5, v0, p1, p6}, Landroidx/glance/appwidget/protobuf/m0;->l(ILandroidx/glance/appwidget/protobuf/k;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_0
    invoke-virtual {p3, p0}, Landroidx/glance/appwidget/protobuf/q;->h(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :cond_1
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/k;->w()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_2
    move v3, v0

    .line 39
    move-object p4, v1

    .line 40
    move-object v2, p4

    .line 41
    :cond_3
    :goto_0
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/k;->a()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const v5, 0x7fffffff

    .line 46
    .line 47
    .line 48
    if-ne v4, v5, :cond_4

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    iget v4, p1, Landroidx/glance/appwidget/protobuf/k;->b:I

    .line 52
    .line 53
    const/16 v5, 0x10

    .line 54
    .line 55
    if-ne v4, v5, :cond_5

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroidx/glance/appwidget/protobuf/k;->v(I)V

    .line 58
    .line 59
    .line 60
    iget-object p4, p1, Landroidx/glance/appwidget/protobuf/k;->a:Landroidx/glance/appwidget/protobuf/j;

    .line 61
    .line 62
    invoke-virtual {p4}, Landroidx/glance/appwidget/protobuf/j;->x()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    invoke-virtual {p3, p2, p0, v3}, Landroidx/glance/appwidget/protobuf/q;->b(Landroidx/glance/appwidget/protobuf/p;Landroidx/glance/appwidget/protobuf/S;I)Landroidx/glance/appwidget/protobuf/x$e;

    .line 67
    .line 68
    .line 69
    move-result-object p4

    .line 70
    goto :goto_0

    .line 71
    :cond_5
    const/16 v5, 0x1a

    .line 72
    .line 73
    if-ne v4, v5, :cond_7

    .line 74
    .line 75
    if-nez p4, :cond_6

    .line 76
    .line 77
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/k;->e()Landroidx/glance/appwidget/protobuf/i;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_0

    .line 82
    :cond_6
    invoke-virtual {p3, p4}, Landroidx/glance/appwidget/protobuf/q;->h(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    throw v1

    .line 86
    :cond_7
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/k;->w()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_3

    .line 91
    .line 92
    :goto_1
    iget p0, p1, Landroidx/glance/appwidget/protobuf/k;->b:I

    .line 93
    .line 94
    const/16 p1, 0xc

    .line 95
    .line 96
    if-ne p0, p1, :cond_a

    .line 97
    .line 98
    const/4 p0, 0x1

    .line 99
    if-eqz v2, :cond_9

    .line 100
    .line 101
    if-nez p4, :cond_8

    .line 102
    .line 103
    invoke-virtual {p5, p6, v3, v2}, Landroidx/glance/appwidget/protobuf/m0;->d(Ljava/lang/Object;ILandroidx/glance/appwidget/protobuf/i;)V

    .line 104
    .line 105
    .line 106
    return p0

    .line 107
    :cond_8
    invoke-virtual {p3, p4}, Landroidx/glance/appwidget/protobuf/q;->i(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v1

    .line 111
    :cond_9
    return p0

    .line 112
    :cond_a
    new-instance p0, Landroidx/glance/appwidget/protobuf/A;

    .line 113
    .line 114
    const-string p1, "Protocol message end-group tag did not match expected tag."

    .line 115
    .line 116
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p0
.end method
