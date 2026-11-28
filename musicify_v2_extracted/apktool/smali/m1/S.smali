.class public final Lm1/S;
.super Lo1/E$e;
.source "MusicApp"


# instance fields
.field public final synthetic b:Lm1/P;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lm1/N0;",
            "LO1/a;",
            "Lm1/b0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lm1/P;Loi/p;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/P;",
            "Loi/p<",
            "-",
            "Lm1/N0;",
            "-",
            "LO1/a;",
            "+",
            "Lm1/b0;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm1/S;->b:Lm1/P;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/S;->c:Loi/p;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Lo1/E$e;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lm1/S;->b:Lm1/P;

    .line 2
    .line 3
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p2, Lm1/P;->h:Lm1/P$c;

    .line 8
    .line 9
    iput-object v0, v1, Lm1/P$c;->a:LO1/n;

    .line 10
    .line 11
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, v1, Lm1/P$c;->b:F

    .line 16
    .line 17
    invoke-interface {p1}, LO1/c;->y1()F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, v1, Lm1/P$c;->c:F

    .line 22
    .line 23
    invoke-interface {p1}, Lm1/v;->k0()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object p0, p0, Lm1/S;->c:Loi/p;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    iget-object p1, p2, Lm1/P;->a:Lo1/E;

    .line 33
    .line 34
    iget-object p1, p1, Lo1/E;->j:Lo1/E;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iput v0, p2, Lm1/P;->e:I

    .line 39
    .line 40
    new-instance p1, LO1/a;

    .line 41
    .line 42
    invoke-direct {p1, p3, p4}, LO1/a;-><init>(J)V

    .line 43
    .line 44
    .line 45
    iget-object p3, p2, Lm1/P;->j:Lm1/P$a;

    .line 46
    .line 47
    invoke-interface {p0, p3, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lm1/b0;

    .line 52
    .line 53
    iget p1, p2, Lm1/P;->e:I

    .line 54
    .line 55
    new-instance p3, Lm1/S$a;

    .line 56
    .line 57
    invoke-direct {p3, p0, p2, p1, p0}, Lm1/S$a;-><init>(Lm1/b0;Lm1/P;ILm1/b0;)V

    .line 58
    .line 59
    .line 60
    return-object p3

    .line 61
    :cond_0
    iput v0, p2, Lm1/P;->d:I

    .line 62
    .line 63
    new-instance p1, LO1/a;

    .line 64
    .line 65
    invoke-direct {p1, p3, p4}, LO1/a;-><init>(J)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p0, v1, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lm1/b0;

    .line 73
    .line 74
    iget p1, p2, Lm1/P;->d:I

    .line 75
    .line 76
    new-instance p3, Lm1/S$b;

    .line 77
    .line 78
    invoke-direct {p3, p0, p2, p1, p0}, Lm1/S$b;-><init>(Lm1/b0;Lm1/P;ILm1/b0;)V

    .line 79
    .line 80
    .line 81
    return-object p3
.end method
