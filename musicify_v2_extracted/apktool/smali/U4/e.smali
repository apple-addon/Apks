.class public final LU4/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Landroidx/paging/W<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final b:Lei/e;

.field public final c:LU4/e$a;

.field public final d:Lz0/C0;

.field public final e:Lz0/C0;


# direct methods
.method public constructor <init>(LQj/g;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/g<",
            "Landroidx/paging/W<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "flow"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LU4/e;->a:LQj/g;

    .line 10
    .line 11
    sget-object v0, Lp1/T;->x:Lai/t;

    .line 12
    .line 13
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lei/e;

    .line 18
    .line 19
    iput-object v0, p0, LU4/e;->b:Lei/e;

    .line 20
    .line 21
    instance-of v1, p1, LQj/n0;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    check-cast p1, LQj/n0;

    .line 26
    .line 27
    invoke-interface {p1}, LQj/n0;->d()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/paging/W;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    new-instance v1, LU4/e$a;

    .line 40
    .line 41
    invoke-direct {v1, p0, v0, p1}, LU4/e$a;-><init>(LU4/e;Lei/e;Landroidx/paging/W;)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, LU4/e;->c:LU4/e$a;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroidx/paging/Y;->c()LT4/B;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LU4/e;->d:Lz0/C0;

    .line 55
    .line 56
    iget-object p1, v1, Landroidx/paging/Y;->k:LQj/l0;

    .line 57
    .line 58
    iget-object p1, p1, LQj/l0;->a:LQj/j0;

    .line 59
    .line 60
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, LT4/n;

    .line 65
    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    new-instance v0, LT4/n;

    .line 69
    .line 70
    sget-object v4, LU4/h;->a:Landroidx/paging/y;

    .line 71
    .line 72
    iget-object v1, v4, Landroidx/paging/y;->a:Landroidx/paging/x;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    iget-object v2, v4, Landroidx/paging/y;->b:Landroidx/paging/x;

    .line 76
    .line 77
    iget-object v3, v4, Landroidx/paging/y;->c:Landroidx/paging/x;

    .line 78
    .line 79
    invoke-direct/range {v0 .. v5}, LT4/n;-><init>(Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/x;Landroidx/paging/y;Landroidx/paging/y;)V

    .line 80
    .line 81
    .line 82
    move-object p1, v0

    .line 83
    :cond_1
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, LU4/e;->e:Lz0/C0;

    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public final a(Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LU4/e;->c:LU4/e$a;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/paging/Y;->k:LQj/l0;

    .line 4
    .line 5
    new-instance v1, LU4/c;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LU4/c;-><init>(LU4/e;)V

    .line 8
    .line 9
    .line 10
    new-instance p0, LQj/a0$a;

    .line 11
    .line 12
    invoke-direct {p0, v1}, LQj/a0$a;-><init>(LQj/h;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 16
    .line 17
    invoke-interface {v0, p0, p1}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 22
    .line 23
    if-ne p0, p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    :goto_0
    if-ne p0, p1, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
