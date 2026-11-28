.class public abstract LO4/S;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/S$a;,
        LO4/S$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "LO4/G;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public a:LO4/w$a;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a()LO4/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TD;"
        }
    .end annotation
.end method

.method public final b()LO4/U;
    .locals 1

    .line 1
    iget-object p0, p0, LO4/S;->a:LO4/w$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "You cannot access the Navigator\'s state until the Navigator is attached"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public c(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)LO4/G;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TD;",
            "Landroid/os/Bundle;",
            "LO4/L;",
            "LO4/S$a;",
            ")",
            "LO4/G;"
        }
    .end annotation

    .line 1
    return-object p1
.end method

.method public d(Ljava/util/List;LO4/L;LO4/S$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LO4/s;",
            ">;",
            "LO4/L;",
            "LO4/S$a;",
            ")V"
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-static {p1}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, LL0/i;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, p0, p2, p3, v1}, LL0/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, LFj/q;

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    invoke-direct {p2, p3}, LFj/q;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, p2}, LFj/t;->C(LFj/i;Loi/l;)LFj/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance p2, LFj/e$a;

    .line 28
    .line 29
    invoke-direct {p2, p1}, LFj/e$a;-><init>(LFj/e;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p2}, LFj/e$a;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p2}, LFj/e$a;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, LO4/s;

    .line 43
    .line 44
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-virtual {p3, p1}, LO4/U;->h(LO4/s;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    return-void
.end method

.method public e(LO4/w$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/S;->a:LO4/w$a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LO4/S;->b:Z

    .line 5
    .line 6
    return-void
.end method

.method public f(LO4/s;)V
    .locals 5

    .line 1
    iget-object v0, p1, LO4/s;->b:LO4/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object v0, v1

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    new-instance v2, LO4/M;

    .line 12
    .line 13
    invoke-direct {v2}, LO4/M;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    iput-boolean v3, v2, LO4/M;->b:Z

    .line 18
    .line 19
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    iget-boolean v3, v2, LO4/M;->b:Z

    .line 22
    .line 23
    iget-object v4, v2, LO4/M;->a:LO4/L$a;

    .line 24
    .line 25
    iput-boolean v3, v4, LO4/L$a;->a:Z

    .line 26
    .line 27
    iget-boolean v3, v2, LO4/M;->c:Z

    .line 28
    .line 29
    iput-boolean v3, v4, LO4/L$a;->b:Z

    .line 30
    .line 31
    iget v3, v2, LO4/M;->d:I

    .line 32
    .line 33
    iget-boolean v2, v2, LO4/M;->e:Z

    .line 34
    .line 35
    iput v3, v4, LO4/L$a;->c:I

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    iput-boolean v3, v4, LO4/L$a;->d:Z

    .line 39
    .line 40
    iput-boolean v2, v4, LO4/L$a;->e:Z

    .line 41
    .line 42
    invoke-virtual {v4}, LO4/L$a;->a()LO4/L;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p0, v0, v1, v2, v1}, LO4/S;->c(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)LO4/G;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, p1}, LO4/U;->c(LO4/s;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public g(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public h()Landroid/os/Bundle;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public i(LO4/s;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LO4/U;->e:LQj/l0;

    .line 6
    .line 7
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 8
    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v0, 0x0

    .line 30
    :cond_0
    invoke-virtual {p0}, LO4/S;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, LO4/s;

    .line 42
    .line 43
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    :goto_0
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, v0, p2}, LO4/U;->e(LO4/s;Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void

    .line 59
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string p2, "popBackStack was called with "

    .line 62
    .line 63
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p1, " which does not exist in back stack "

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1
.end method

.method public j()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
