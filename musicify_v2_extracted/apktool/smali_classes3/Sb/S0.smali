.class public final LSb/S0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LU/L;

.field public final b:LNj/G;

.field public final c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lz0/C0;

.field public final g:LPj/c;

.field public final h:Lz0/z0;

.field public final i:Lz0/A0;

.field public final j:Lz0/C0;

.field public final k:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LU/L;LNj/G;Loi/p;Loi/l;Loi/l;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LSb/S0;->a:LU/L;

    .line 10
    .line 11
    iput-object p2, p0, LSb/S0;->b:LNj/G;

    .line 12
    .line 13
    iput-object p3, p0, LSb/S0;->c:Loi/p;

    .line 14
    .line 15
    iput-object p4, p0, LSb/S0;->d:Loi/l;

    .line 16
    .line 17
    iput-object p5, p0, LSb/S0;->e:Loi/l;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iput-object p2, p0, LSb/S0;->f:Lz0/C0;

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    const/4 p3, 0x7

    .line 28
    invoke-static {p2, p3, p1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    iput-object p3, p0, LSb/S0;->g:LPj/c;

    .line 33
    .line 34
    new-instance p3, Lz0/z0;

    .line 35
    .line 36
    const/4 p4, 0x0

    .line 37
    invoke-direct {p3, p4}, Lz0/z0;-><init>(F)V

    .line 38
    .line 39
    .line 40
    iput-object p3, p0, LSb/S0;->h:Lz0/z0;

    .line 41
    .line 42
    new-instance p3, Lz0/A0;

    .line 43
    .line 44
    invoke-direct {p3, p2}, Lz0/A0;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object p3, p0, LSb/S0;->i:Lz0/A0;

    .line 48
    .line 49
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, LSb/S0;->j:Lz0/C0;

    .line 54
    .line 55
    invoke-static {p4}, LI/e;->a(F)LI/c;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LSb/S0;->k:LI/c;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LSb/S0;->f:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    return-object p0
.end method

.method public final b()LU/l;
    .locals 4

    .line 1
    iget-object v0, p0, LSb/S0;->a:LU/L;

    .line 2
    .line 3
    invoke-virtual {v0}, LU/L;->j()LU/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LU/w;->h()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, LU/l;

    .line 29
    .line 30
    invoke-interface {v2}, LU/l;->getIndex()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p0}, LSb/S0;->a()Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-ne v2, v3, :cond_0

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v1, 0x0

    .line 49
    :goto_1
    check-cast v1, LU/l;

    .line 50
    .line 51
    return-object v1
.end method

.method public final c()F
    .locals 2

    .line 1
    invoke-virtual {p0}, LSb/S0;->b()LU/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LSb/S0;->i:Lz0/A0;

    .line 8
    .line 9
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-float v1, v1

    .line 14
    iget-object p0, p0, LSb/S0;->h:Lz0/z0;

    .line 15
    .line 16
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    add-float/2addr p0, v1

    .line 21
    invoke-interface {v0}, LU/l;->a()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    int-to-float v0, v0

    .line 26
    sub-float/2addr p0, v0

    .line 27
    return p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public final d()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LSb/S0;->a()Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LSb/S0;->a()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v2, p0, LSb/S0;->j:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LSb/S0;->c()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    new-instance v2, LSb/S0$a;

    .line 22
    .line 23
    invoke-direct {v2, p0, v0, v1}, LSb/S0$a;-><init>(LSb/S0;FLkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    iget-object v3, p0, LSb/S0;->b:LNj/G;

    .line 28
    .line 29
    invoke-static {v3, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, LSb/S0;->e:Loi/l;

    .line 33
    .line 34
    invoke-virtual {p0}, LSb/S0;->a()Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LSb/S0;->h:Lz0/z0;

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v0, v2}, Lz0/p1;->o(F)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LSb/S0;->f:Lz0/C0;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, LSb/S0;->i:Lz0/A0;

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p0, v0}, Lz0/q1;->f(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method
