.class public LX3/s;
.super LW3/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final u:La4/s;


# direct methods
.method public constructor <init>(LW3/d;La4/s;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LW3/d;-><init>(LW3/d;)V

    .line 2
    iput-object p2, p0, LX3/s;->u:La4/s;

    return-void
.end method

.method public constructor <init>(LX3/s;La4/s;LA3/m;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p3}, LW3/d;-><init>(LW3/d;LA3/m;)V

    .line 4
    iput-object p2, p0, LX3/s;->u:La4/s;

    return-void
.end method


# virtual methods
.method public L()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic N(La4/s;)LW3/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX3/s;->U(La4/s;)LX3/s;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public T(La4/s;LA3/m;)LX3/s;
    .locals 1

    .line 1
    new-instance v0, LX3/s;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LX3/s;-><init>(LX3/s;La4/s;LA3/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public U(La4/s;)LX3/s;
    .locals 2

    .line 1
    iget-object v0, p0, LW3/d;->c:LA3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LA3/m;->getValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, La4/s;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LX3/s;->u:La4/s;

    .line 12
    .line 13
    invoke-static {p1, v1}, La4/s;->a(La4/s;La4/s;)La4/s;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v1, LA3/m;

    .line 18
    .line 19
    invoke-direct {v1, v0}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, LX3/s;->T(La4/s;LA3/m;)LX3/s;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LW3/d;->getType()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2, v0, p0}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LX3/s;->u:La4/s;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LG3/o;->isUnwrappingSerializer()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, LX3/s$a;

    .line 22
    .line 23
    invoke-direct {v1, p0, p2, p1}, LX3/s$a;-><init>(LX3/s;LG3/E;LQ3/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LW3/d;->getType()LG3/j;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, v1, p1}, LG3/o;->acceptJsonFormatVisitor(LQ3/g;LG3/j;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-super {p0, p1, p2}, LW3/d;->h(LQ3/l;LG3/E;)V

    .line 35
    .line 36
    .line 37
    :goto_0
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
    invoke-virtual {p0, p1}, LW3/d;->y(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, LW3/d;->l:LG3/o;

    .line 9
    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, LW3/d;->o:LX3/k;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, LX3/k;->n(Ljava/lang/Class;)LG3/o;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v2, v1, p3}, LX3/s;->r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object v1, v3

    .line 30
    :cond_2
    :goto_0
    iget-object v2, p0, LW3/d;->q:Ljava/lang/Object;

    .line 31
    .line 32
    if-eqz v2, :cond_4

    .line 33
    .line 34
    sget-object v3, LW3/d;->t:Ljava/lang/Object;

    .line 35
    .line 36
    if-ne v3, v2, :cond_3

    .line 37
    .line 38
    invoke-virtual {v1, p3, v0}, LG3/o;->isEmpty(LG3/E;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_4

    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    if-ne v0, p1, :cond_5

    .line 53
    .line 54
    invoke-virtual {p0, p1, p2, p3, v1}, LW3/d;->s(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LG3/o;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    return-void

    .line 61
    :cond_5
    invoke-virtual {v1}, LG3/o;->isUnwrappingSerializer()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_6

    .line 66
    .line 67
    iget-object p1, p0, LW3/d;->c:LA3/m;

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->l3(Lcom/fasterxml/jackson/core/u;)V

    .line 70
    .line 71
    .line 72
    :cond_6
    iget-object p1, p0, LW3/d;->n:LS3/h;

    .line 73
    .line 74
    if-nez p1, :cond_7

    .line 75
    .line 76
    invoke-virtual {v1, v0, p2, p3}, LG3/o;->serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_7
    invoke-virtual {v1, v0, p2, p3, p1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void
.end method

.method public q(LV3/v;LG3/m;)V
    .locals 3

    .line 1
    const-string v0, "properties"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, LG3/m;->G0(Ljava/lang/String;)LG3/m;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p2}, LG3/m;->s0()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/Map$Entry;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p0, LX3/s;->u:La4/s;

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {v2, v1}, La4/s;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :cond_0
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LG3/m;

    .line 44
    .line 45
    invoke-virtual {p1, v1, v0}, LV3/v;->q2(Ljava/lang/String;LG3/m;)LG3/m;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void
.end method

.method public r(LX3/k;Ljava/lang/Class;LG3/E;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/k;",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/E;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LW3/d;->g:LG3/j;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3, p1, p2}, LG3/e;->k(LG3/j;Ljava/lang/Class;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p3, p1, p0}, LG3/E;->g0(LG3/j;LG3/d;)LG3/o;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p3, p2, p0}, LG3/E;->i0(Ljava/lang/Class;LG3/d;)LG3/o;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    iget-object p3, p0, LX3/s;->u:La4/s;

    .line 19
    .line 20
    invoke-virtual {p1}, LG3/o;->isUnwrappingSerializer()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    instance-of v0, p1, LX3/t;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, LX3/t;

    .line 32
    .line 33
    iget-object v0, v0, LX3/t;->m:La4/s;

    .line 34
    .line 35
    invoke-static {p3, v0}, La4/s;->a(La4/s;La4/s;)La4/s;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    :cond_1
    invoke-virtual {p1, p3}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object p3, p0, LW3/d;->o:LX3/k;

    .line 44
    .line 45
    invoke-virtual {p3, p2, p1}, LX3/k;->m(Ljava/lang/Class;LG3/o;)LX3/k;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, LW3/d;->o:LX3/k;

    .line 50
    .line 51
    return-object p1
.end method

.method public v(LG3/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LX3/s;->u:La4/s;

    .line 4
    .line 5
    invoke-virtual {p1}, LG3/o;->isUnwrappingSerializer()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    instance-of v1, p1, LX3/t;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, LX3/t;

    .line 17
    .line 18
    iget-object v1, v1, LX3/t;->m:La4/s;

    .line 19
    .line 20
    invoke-static {v0, v1}, La4/s;->a(La4/s;La4/s;)La4/s;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    invoke-virtual {p1, v0}, LG3/o;->unwrappingSerializer(La4/s;)LG3/o;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_1
    invoke-super {p0, p1}, LW3/d;->v(LG3/o;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
