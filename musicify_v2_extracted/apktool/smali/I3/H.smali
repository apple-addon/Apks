.class public final synthetic LI3/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILJ4/A1$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LI3/H;->b:Ljava/lang/Object;

    iput p2, p0, LI3/H;->a:I

    iput-object p3, p0, LI3/H;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lz3/F$d;Lz3/F$d;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p3, p0, LI3/H;->a:I

    iput-object p1, p0, LI3/H;->b:Ljava/lang/Object;

    iput-object p2, p0, LI3/H;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v0, p1, LJ4/b2;->H:LJ4/A1$b$b;

    .line 8
    .line 9
    iget-object v1, p1, LJ4/b2;->G:LJ4/A1$b;

    .line 10
    .line 11
    iget-object p3, p0, LI3/H;->b:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v3, p3

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 15
    .line 16
    iget v4, p0, LI3/H;->a:I

    .line 17
    .line 18
    iget-object p0, p0, LI3/H;->c:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v5, p0

    .line 21
    check-cast v5, LJ4/A1$a;

    .line 22
    .line 23
    invoke-interface/range {v0 .. v5}, LJ4/A1$b$b;->l(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;ILJ4/A1$a;)LZf/q;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance p3, LJ4/a2;

    .line 28
    .line 29
    invoke-direct {p3, p1, p0, p2, v4}, LJ4/a2;-><init>(LJ4/b2;LZf/q;LJ4/q2$e;I)V

    .line 30
    .line 31
    .line 32
    new-instance p2, LJ4/U1;

    .line 33
    .line 34
    invoke-direct {p2, p1}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0, p3, p2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 38
    .line 39
    .line 40
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget v0, p0, LI3/H;->a:I

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lz3/F$c;->onPositionDiscontinuity(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LI3/H;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lz3/F$d;

    .line 11
    .line 12
    iget-object p0, p0, LI3/H;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lz3/F$d;

    .line 15
    .line 16
    invoke-interface {p1, v1, p0, v0}, Lz3/F$c;->onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
