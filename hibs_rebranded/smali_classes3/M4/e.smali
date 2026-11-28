.class public LM4/e;
.super LM4/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM4/e$a;
    }
.end annotation


# instance fields
.field public k:[LM4/e$a;

.field public l:[LM4/s;

.field public m:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN4/g;LO4/e;[LM4/e$a;)V
    .locals 11

    .line 1
    invoke-direct {p0, p1, p2}, LM4/s;-><init>(LN4/g;LO4/e;)V

    const/16 v0, 0x8

    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    const-class v1, LM4/r;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-class v1, LM4/i;

    const/4 v3, 0x1

    aput-object v1, v0, v3

    const-class v1, LM4/f;

    const/4 v4, 0x2

    aput-object v1, v0, v4

    const-class v1, LM4/b;

    const/4 v4, 0x3

    aput-object v1, v0, v4

    const-class v1, LM4/c;

    const/4 v4, 0x4

    aput-object v1, v0, v4

    const-class v1, LM4/q;

    const/4 v4, 0x5

    aput-object v1, v0, v4

    const-class v1, LM4/n;

    const/4 v4, 0x6

    aput-object v1, v0, v4

    const-class v1, LM4/o;

    const/4 v4, 0x7

    aput-object v1, v0, v4

    iput-object v0, p0, LM4/e;->m:[Ljava/lang/Class;

    .line 3
    iput-object p3, p0, LM4/e;->k:[LM4/e$a;

    .line 4
    array-length v0, p3

    .line 5
    new-array v1, v0, [LM4/s;

    iput-object v1, p0, LM4/e;->l:[LM4/s;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    .line 6
    :try_start_0
    iget-object v4, p0, LM4/e;->l:[LM4/s;

    aget-object v5, p3, v1

    invoke-virtual {v5}, LM4/e$a;->d()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, LM4/e;->b0(Ljava/lang/String;)LM4/s;

    move-result-object v5

    aput-object v5, v4, v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    .line 7
    :goto_1
    iget-object v4, p0, LM4/e;->l:[LM4/s;

    aget-object v4, v4, v1

    if-eqz v4, :cond_1

    .line 8
    new-instance v4, LN4/g;

    invoke-direct {v4}, LN4/g;-><init>()V

    .line 9
    new-instance v5, LO4/e;

    invoke-direct {v5}, LO4/e;-><init>()V

    .line 10
    aget-object v6, p3, v1

    invoke-virtual {v6}, LM4/e$a;->c()[I

    move-result-object v6

    array-length v7, v6

    const/4 v8, 0x0

    :goto_2
    if-ge v8, v7, :cond_0

    aget v9, v6, v8

    .line 11
    invoke-virtual {p1, v9}, LN4/g;->f(I)LN4/h;

    move-result-object v10

    invoke-virtual {v4, v10}, LN4/g;->c(LN4/h;)V

    .line 12
    invoke-virtual {p2, v9}, LO4/b;->p(I)LO4/d;

    move-result-object v9

    invoke-virtual {v5, v9}, LO4/b;->b(LO4/d;)V

    add-int/2addr v8, v3

    goto :goto_2

    .line 13
    :cond_0
    invoke-virtual {p2}, LO4/e;->Z0()D

    move-result-wide v6

    invoke-virtual {v5, v6, v7}, LO4/e;->u2(D)V

    .line 14
    invoke-virtual {p2}, LO4/e;->j1()F

    move-result v6

    invoke-virtual {v5, v6}, LO4/e;->I2(F)V

    .line 15
    iget-object v6, p0, LM4/e;->l:[LM4/s;

    aget-object v6, v6, v1

    invoke-virtual {v6, v4, v5}, LM4/s;->P(LN4/g;LO4/e;)V

    add-int/2addr v1, v3

    goto :goto_0

    .line 16
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Unknown chart type "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object p3, p3, v1

    invoke-virtual {p3}, LM4/e$a;->d()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    return-void
.end method

.method public constructor <init>(LN4/g;LO4/e;[LM4/e$a;[LM4/s;)V
    .locals 1

    .line 17
    invoke-direct {p0, p1, p2}, LM4/s;-><init>(LN4/g;LO4/e;)V

    const/16 p1, 0x8

    .line 18
    new-array p1, p1, [Ljava/lang/Class;

    const-class p2, LM4/r;

    const/4 v0, 0x0

    aput-object p2, p1, v0

    const-class p2, LM4/i;

    const/4 v0, 0x1

    aput-object p2, p1, v0

    const-class p2, LM4/f;

    const/4 v0, 0x2

    aput-object p2, p1, v0

    const-class p2, LM4/b;

    const/4 v0, 0x3

    aput-object p2, p1, v0

    const-class p2, LM4/c;

    const/4 v0, 0x4

    aput-object p2, p1, v0

    const-class p2, LM4/q;

    const/4 v0, 0x5

    aput-object p2, p1, v0

    const-class p2, LM4/n;

    const/4 v0, 0x6

    aput-object p2, p1, v0

    const-class p2, LM4/o;

    const/4 v0, 0x7

    aput-object p2, p1, v0

    iput-object p1, p0, LM4/e;->m:[Ljava/lang/Class;

    .line 19
    iput-object p3, p0, LM4/e;->k:[LM4/e$a;

    .line 20
    iput-object p4, p0, LM4/e;->l:[LM4/s;

    return-void
.end method


# virtual methods
.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Combined"

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LM4/e;->k:[LM4/e$a;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LM4/e$a;->a(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, LM4/e;->k:[LM4/e$a;

    .line 16
    .line 17
    aget-object v0, v1, v0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LM4/e$a;->b(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Unknown series with index "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0
.end method

.method public final Z(I)LM4/s;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LM4/e;->k:[LM4/e$a;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LM4/e$a;->a(I)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LM4/e;->l:[LM4/s;

    .line 16
    .line 17
    aget-object p1, p1, v0

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "Unknown series with index "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public final b0(Ljava/lang/String;)LM4/s;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/InstantiationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM4/e;->m:[Ljava/lang/Class;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-object v3, p0, LM4/e;->m:[Ljava/lang/Class;

    .line 11
    .line 12
    aget-object v3, v3, v2

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, LM4/s;

    .line 19
    .line 20
    invoke-virtual {v3}, LM4/s;->B()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    move-object v1, v3

    .line 31
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-object v1
.end method

.method public f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V
    .locals 7

    .line 1
    invoke-virtual {p0, p5}, LM4/e;->Z(I)LM4/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p5}, LM4/e;->Y(I)I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move v4, p4

    .line 13
    move-object v6, p6

    .line 14
    invoke-virtual/range {v0 .. v6}, LM4/a;->f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public m(I)I
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LM4/e;->Z(I)LM4/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, LM4/e;->Y(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {v0, p1}, LM4/a;->m(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;FII)[",
            "LM4/d;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p4}, LM4/e;->Z(I)LM4/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p4}, LM4/e;->Y(I)I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move v5, p5

    .line 13
    invoke-virtual/range {v0 .. v5}, LM4/s;->r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public u(LN4/h;Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FILO4/e$a;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN4/h;",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FI",
            "LO4/e$a;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move/from16 v1, p7

    .line 3
    .line 4
    invoke-virtual {p0, v1}, LM4/e;->Z(I)LM4/s;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {p0}, LM4/s;->H()Landroid/graphics/Rect;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v2, v3}, LM4/s;->R(Landroid/graphics/Rect;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, v0, LM4/s;->a:LN4/g;

    .line 16
    .line 17
    invoke-virtual {v3, v1}, LN4/g;->f(I)LN4/h;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, LN4/h;->s()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {p0, v3}, LM4/s;->A(I)[D

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-virtual {v2, v3, v4}, LM4/s;->O([DI)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, LM4/e;->Y(I)I

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    move-object v1, v2

    .line 38
    move-object v2, p1

    .line 39
    move-object v3, p2

    .line 40
    move-object v4, p3

    .line 41
    move-object v5, p4

    .line 42
    move-object/from16 v6, p5

    .line 43
    .line 44
    move/from16 v7, p6

    .line 45
    .line 46
    move-object/from16 v9, p8

    .line 47
    .line 48
    move/from16 v10, p9

    .line 49
    .line 50
    invoke-virtual/range {v1 .. v10}, LM4/s;->u(LN4/h;Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FILO4/e$a;I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FII)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p6}, LM4/e;->Z(I)LM4/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LM4/s;->H()Landroid/graphics/Rect;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LM4/s;->R(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LM4/s;->a:LN4/g;

    .line 13
    .line 14
    invoke-virtual {v1, p6}, LN4/g;->f(I)LN4/h;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, LN4/h;->s()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0, v1}, LM4/s;->A(I)[D

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v1, v2}, LM4/s;->O([DI)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p6}, LM4/e;->Y(I)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    move-object v1, p1

    .line 35
    move-object v2, p2

    .line 36
    move-object v3, p3

    .line 37
    move-object v4, p4

    .line 38
    move v5, p5

    .line 39
    move v7, p7

    .line 40
    invoke-virtual/range {v0 .. v7}, LM4/s;->v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
