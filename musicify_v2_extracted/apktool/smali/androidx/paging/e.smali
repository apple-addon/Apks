.class public final Landroidx/paging/e;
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
.field public final a:Landroidx/paging/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/k<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:LQj/o0;

.field public final c:LQj/D0;

.field public final d:LNj/J0;

.field public final e:LQj/m0;


# direct methods
.method public constructor <init>(LQj/g;Lu3/a;)V
    .locals 5

    .line 1
    const-string v0, "src"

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
    new-instance v0, Landroidx/paging/k;

    .line 10
    .line 11
    invoke-direct {v0}, Landroidx/paging/k;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Landroidx/paging/e;->a:Landroidx/paging/k;

    .line 15
    .line 16
    sget-object v0, LPj/a;->SUSPEND:LPj/a;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    const v2, 0x7fffffff

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2, v0}, LQj/q0;->a(IILPj/a;)LQj/o0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Landroidx/paging/e;->b:LQj/o0;

    .line 27
    .line 28
    new-instance v2, LT4/e;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-direct {v2, p0, v3}, LT4/e;-><init>(Landroidx/paging/e;Lkotlin/coroutines/Continuation;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, LQj/D0;

    .line 35
    .line 36
    invoke-direct {v4, v0, v2}, LQj/D0;-><init>(LQj/o0;LT4/e;)V

    .line 37
    .line 38
    .line 39
    iput-object v4, p0, Landroidx/paging/e;->c:LQj/D0;

    .line 40
    .line 41
    sget-object v0, LNj/I;->LAZY:LNj/I;

    .line 42
    .line 43
    new-instance v2, LT4/d;

    .line 44
    .line 45
    invoke-direct {v2, p1, p0, v3}, LT4/d;-><init>(LQj/g;Landroidx/paging/e;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p2, v3, v0, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance p2, LAk/r;

    .line 53
    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-direct {p2, p0, v0}, LAk/r;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Landroidx/paging/e;->d:LNj/J0;

    .line 62
    .line 63
    new-instance p1, LT4/c;

    .line 64
    .line 65
    invoke-direct {p1, p0, v3}, LT4/c;-><init>(Landroidx/paging/e;Lkotlin/coroutines/Continuation;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, LQj/m0;

    .line 69
    .line 70
    invoke-direct {p2, p1}, LQj/m0;-><init>(Loi/p;)V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, Landroidx/paging/e;->e:LQj/m0;

    .line 74
    .line 75
    return-void
.end method
