.class public LC/b;
.super LB/c;
.source "SourceFile"


# instance fields
.field public e:F

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LB/e;)V
    .locals 1

    .line 1
    sget-object v0, LB/e$e;->d:LB/e$e;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, LB/c;-><init>(LB/e;LB/e$e;)V

    .line 4
    .line 5
    .line 6
    const/high16 p1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    iput p1, p0, LC/b;->e:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public b()V
    .locals 4

    .line 1
    iget-object v0, p0, LB/c;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, LB/c;->a:LB/e;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, LB/e;->e(Ljava/lang/Object;)LB/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LB/a;->o()LB/a;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, LC/b;->f:Ljava/lang/Object;

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1, v2}, LB/a;->W(Ljava/lang/Object;)LB/a;

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v2, p0, LC/b;->g:Ljava/lang/Object;

    .line 35
    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1, v2}, LB/a;->V(Ljava/lang/Object;)LB/a;

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    sget-object v2, LB/e;->i:Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, LB/a;->W(Ljava/lang/Object;)LB/a;

    .line 45
    .line 46
    .line 47
    :goto_1
    iget-object v2, p0, LC/b;->h:Ljava/lang/Object;

    .line 48
    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    invoke-virtual {v1, v2}, LB/a;->j(Ljava/lang/Object;)LB/a;

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    iget-object v2, p0, LC/b;->i:Ljava/lang/Object;

    .line 56
    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    invoke-virtual {v1, v2}, LB/a;->i(Ljava/lang/Object;)LB/a;

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    sget-object v2, LB/e;->i:Ljava/lang/Integer;

    .line 64
    .line 65
    invoke-virtual {v1, v2}, LB/a;->i(Ljava/lang/Object;)LB/a;

    .line 66
    .line 67
    .line 68
    :goto_2
    iget v2, p0, LC/b;->e:F

    .line 69
    .line 70
    const/high16 v3, 0x3f000000    # 0.5f

    .line 71
    .line 72
    cmpl-float v3, v2, v3

    .line 73
    .line 74
    if-eqz v3, :cond_0

    .line 75
    .line 76
    invoke-virtual {v1, v2}, LB/a;->Y(F)LB/a;

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    return-void
.end method

.method public f(F)V
    .locals 0

    .line 1
    iput p1, p0, LC/b;->e:F

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/b;->i:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public h(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/b;->h:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public i(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public j(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/b;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
