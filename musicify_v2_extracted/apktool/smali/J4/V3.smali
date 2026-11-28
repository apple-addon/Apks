.class public final synthetic LJ4/V3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:I

.field public final synthetic d:LJ4/G2;

.field public final synthetic e:I

.field public final synthetic f:LJ4/i4$f;


# direct methods
.method public synthetic constructor <init>(LJ4/i4;LJ4/q2$e;ILJ4/G2;ILJ4/i4$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/V3;->a:LJ4/i4;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/V3;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput p3, p0, LJ4/V3;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LJ4/V3;->d:LJ4/G2;

    .line 11
    .line 12
    iput p5, p0, LJ4/V3;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LJ4/V3;->f:LJ4/i4$f;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/V3;->a:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/V3;->b:LJ4/q2$e;

    .line 6
    .line 7
    iget v2, p0, LJ4/V3;->c:I

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, LJ4/k;->l(LJ4/q2$e;I)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, p0, LJ4/V3;->d:LJ4/G2;

    .line 14
    .line 15
    iget v5, p0, LJ4/V3;->e:I

    .line 16
    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    new-instance p0, LJ4/v4;

    .line 20
    .line 21
    const/4 v0, -0x4

    .line 22
    invoke-direct {p0, v0}, LJ4/v4;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-static {v4, v1, v5, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {v4, v1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 30
    .line 31
    .line 32
    iget-object v3, v4, LJ4/G2;->e:LJ4/q2$b;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, LJ4/V3;->f:LJ4/i4$f;

    .line 38
    .line 39
    const/16 v3, 0x1b

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-interface {p0, v4, v1, v5}, LJ4/i4$f;->g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    new-instance p0, LJ4/b4;

    .line 47
    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1, v2, p0}, LJ4/k;->b(LJ4/q2$e;ILJ4/k$a;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    new-instance v3, LJ4/c4;

    .line 56
    .line 57
    invoke-direct {v3, p0, v4, v1, v5}, LJ4/c4;-><init>(LJ4/i4$f;LJ4/G2;LJ4/q2$e;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1, v2, v3}, LJ4/k;->b(LJ4/q2$e;ILJ4/k$a;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
