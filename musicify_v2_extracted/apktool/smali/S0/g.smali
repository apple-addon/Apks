.class public final LS0/g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LX0/e;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI/U0;

.field public final synthetic b:Lo1/H;

.field public final synthetic c:LS0/f;

.field public final synthetic d:LO1/n;

.field public final synthetic e:LO1/c;

.field public final synthetic f:LO1/n;


# direct methods
.method public constructor <init>(LI/U0;Lo1/H;LS0/f;LO1/n;LO1/c;LO1/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/g;->a:LI/U0;

    .line 2
    .line 3
    iput-object p2, p0, LS0/g;->b:Lo1/H;

    .line 4
    .line 5
    iput-object p3, p0, LS0/g;->c:LS0/f;

    .line 6
    .line 7
    iput-object p4, p0, LS0/g;->d:LO1/n;

    .line 8
    .line 9
    iput-object p5, p0, LS0/g;->e:LO1/c;

    .line 10
    .line 11
    iput-object p6, p0, LS0/g;->f:LO1/n;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LX0/e;

    .line 2
    .line 3
    iget-object v0, p0, LS0/g;->f:LO1/n;

    .line 4
    .line 5
    iget-object v1, p0, LS0/g;->e:LO1/c;

    .line 6
    .line 7
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, LS0/g;->c:LS0/f;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, LX0/a$b;->f(LO1/c;)V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, LS0/g;->d:LO1/n;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, LX0/a$b;->g(LO1/n;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v2, p0, LS0/g;->a:LI/U0;

    .line 22
    .line 23
    iget-object p0, p0, LS0/g;->b:Lo1/H;

    .line 24
    .line 25
    invoke-virtual {v2, p0}, LI/U0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0, v1}, LX0/a$b;->f(LO1/c;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, LX0/a$b;->g(LO1/n;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-interface {p1}, LX0/e;->E1()LX0/a$b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, v1}, LX0/a$b;->f(LO1/c;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, LX0/a$b;->g(LO1/n;)V

    .line 50
    .line 51
    .line 52
    throw p0
.end method
