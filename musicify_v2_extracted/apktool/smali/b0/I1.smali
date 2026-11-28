.class public final Lb0/I1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e1;


# instance fields
.field public final synthetic a:LO/e1;

.field public final b:Lz0/M;

.field public final c:Lz0/M;


# direct methods
.method public constructor <init>(LO/e1;Lb0/J1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/I1;->a:LO/e1;

    .line 5
    .line 6
    new-instance p1, LK/K0;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p1, p2, v0}, LK/K0;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lb0/I1;->b:Lz0/M;

    .line 17
    .line 18
    new-instance p1, LK/L0;

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    invoke-direct {p1, p2, v0}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lb0/I1;->c:Lz0/M;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lb0/I1;->a:LO/e1;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LO/e1;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/I1;->a:LO/e1;

    .line 2
    .line 3
    invoke-interface {p0}, LO/e1;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/I1;->c:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/I1;->b:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e(F)F
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/I1;->a:LO/e1;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO/e1;->e(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
