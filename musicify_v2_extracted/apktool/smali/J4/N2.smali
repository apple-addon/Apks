.class public final synthetic LJ4/N2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;
.implements LT1/c$c;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ4/a3;LJ4/r4;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/N2;->a:Ljava/lang/Object;

    iput-object p2, p0, LJ4/N2;->b:Ljava/lang/Object;

    iput-object p3, p0, LJ4/N2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lei/e;LNj/I;Loi/p;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ4/N2;->a:Ljava/lang/Object;

    iput-object p2, p0, LJ4/N2;->b:Ljava/lang/Object;

    check-cast p3, Lgi/i;

    iput-object p3, p0, LJ4/N2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public f(LJ4/q2$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/N2;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/a3;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object v1, p0, LJ4/N2;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LJ4/r4;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/N2;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v1, p0}, LJ4/G2;->t(LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public g(LT1/c$a;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, LNj/r0$a;->a:LNj/r0$a;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/N2;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lei/e;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LNj/r0;

    .line 12
    .line 13
    new-instance v2, LM5/n;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, v0, v3}, LM5/n;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    sget-object v0, LM5/h;->INSTANCE:LM5/h;

    .line 20
    .line 21
    iget-object v3, p1, LT1/c$a;->c:LT1/f;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    invoke-virtual {v3, v2, v0}, LT1/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-static {v1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, LM5/p;

    .line 33
    .line 34
    iget-object v2, p0, LJ4/N2;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, Lgi/i;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v1, v2, p1, v3}, LM5/p;-><init>(Loi/p;LT1/c$a;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, LJ4/N2;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LNj/I;

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    invoke-static {v0, v3, p0, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method
