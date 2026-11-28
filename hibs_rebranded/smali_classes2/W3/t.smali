.class public abstract LW3/t;
.super LW3/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 5
    invoke-direct {p0}, LW3/d;-><init>()V

    return-void
.end method

.method public constructor <init>(LO3/s;La4/b;LG3/j;)V
    .locals 8

    .line 3
    invoke-virtual {p1}, LO3/s;->m()Lv3/u$b;

    move-result-object v7

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 4
    invoke-direct/range {v0 .. v7}, LW3/t;-><init>(LO3/s;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;Lv3/u$b;)V

    return-void
.end method

.method public constructor <init>(LO3/s;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;Lv3/u$b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/s;",
            "La4/b;",
            "LG3/j;",
            "LG3/o<",
            "*>;",
            "LS3/h;",
            "LG3/j;",
            "Lv3/u$b;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object/from16 v7, p7

    .line 2
    invoke-direct/range {v0 .. v8}, LW3/t;-><init>(LO3/s;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;Lv3/u$b;[Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LO3/s;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;Lv3/u$b;[Ljava/lang/Class;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/s;",
            "La4/b;",
            "LG3/j;",
            "LG3/o<",
            "*>;",
            "LS3/h;",
            "LG3/j;",
            "Lv3/u$b;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 6
    invoke-virtual {p1}, LO3/s;->B()LO3/h;

    move-result-object v2

    .line 7
    invoke-static/range {p7 .. p7}, LW3/t;->T(Lv3/u$b;)Z

    move-result v8

    invoke-static/range {p7 .. p7}, LW3/t;->U(Lv3/u$b;)Ljava/lang/Object;

    move-result-object v9

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v10, p8

    .line 8
    invoke-direct/range {v0 .. v10}, LW3/d;-><init>(LO3/s;LO3/h;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;ZLjava/lang/Object;[Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LW3/t;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1}, LW3/d;-><init>(LW3/d;)V

    return-void
.end method

.method public constructor <init>(LW3/t;LG3/y;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, LW3/d;-><init>(LW3/d;LG3/y;)V

    return-void
.end method

.method public static T(Lv3/u$b;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lv3/u$b;->i()Lv3/u$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v1, Lv3/u$a;->a:Lv3/u$a;

    .line 10
    .line 11
    if-eq p0, v1, :cond_1

    .line 12
    .line 13
    sget-object v1, Lv3/u$a;->g:Lv3/u$a;

    .line 14
    .line 15
    if-eq p0, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_1
    return v0
.end method

.method public static U(Lv3/u$b;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lv3/u$b;->i()Lv3/u$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v0, Lv3/u$a;->a:Lv3/u$a;

    .line 11
    .line 12
    if-eq p0, v0, :cond_2

    .line 13
    .line 14
    sget-object v0, Lv3/u$a;->b:Lv3/u$a;

    .line 15
    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    sget-object v0, Lv3/u$a;->g:Lv3/u$a;

    .line 19
    .line 20
    if-ne p0, v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object p0, LW3/d;->t:Ljava/lang/Object;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method


# virtual methods
.method public abstract V(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract W(LI3/i;LO3/b;LO3/s;LG3/j;)LW3/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            "LO3/s;",
            "LG3/j;",
            ")",
            "LW3/t;"
        }
    .end annotation
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LW3/t;->V(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 21
    .line 22
    if-nez v1, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, LW3/d;->o:LX3/k;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v2, v1, p3}, LW3/d;->r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object v1, v3

    .line 42
    :cond_3
    :goto_1
    iget-object v2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 43
    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    sget-object v3, LW3/d;->t:Ljava/lang/Object;

    .line 47
    .line 48
    if-ne v3, v2, :cond_4

    .line 49
    .line 50
    invoke-virtual {v1, p3, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0, p1, p2, p3}, LW3/d;->p(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_5
    if-ne v0, p1, :cond_6

    .line 71
    .line 72
    invoke-virtual {p0, p1, p2, p3, v1}, LW3/d;->s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_6

    .line 77
    .line 78
    return-void

    .line 79
    :cond_6
    iget-object p1, p0, LW3/d;->n:LS3/h;

    .line 80
    .line 81
    if-nez p1, :cond_7

    .line 82
    .line 83
    invoke-virtual {v1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_7
    invoke-virtual {v1, v0, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 88
    .line 89
    .line 90
    :goto_2
    return-void
.end method

.method public n(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LW3/t;->V(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LW3/d;->m:LG3/o;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :cond_1
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, LW3/d;->o:LX3/k;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0, v2, v1, p3}, LW3/d;->r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move-object v1, v3

    .line 45
    :cond_3
    :goto_0
    iget-object v2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 46
    .line 47
    if-eqz v2, :cond_5

    .line 48
    .line 49
    sget-object v3, LW3/d;->t:Ljava/lang/Object;

    .line 50
    .line 51
    if-ne v3, v2, :cond_4

    .line 52
    .line 53
    invoke-virtual {v1, p3, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_5

    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    if-ne v0, p1, :cond_6

    .line 68
    .line 69
    invoke-virtual {p0, p1, p2, p3, v1}, LW3/d;->s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_6

    .line 74
    .line 75
    return-void

    .line 76
    :cond_6
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, LW3/d;->n:LS3/h;

    .line 82
    .line 83
    if-nez p1, :cond_7

    .line 84
    .line 85
    invoke-virtual {v1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_7
    invoke-virtual {v1, v0, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 90
    .line 91
    .line 92
    :goto_1
    return-void
.end method
