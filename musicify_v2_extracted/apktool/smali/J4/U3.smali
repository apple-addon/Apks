.class public final synthetic LJ4/U3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LJ4/r4;

.field public final synthetic d:LJ4/G2;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:LJ4/i4$f;


# direct methods
.method public synthetic constructor <init>(LJ4/i4;LJ4/q2$e;LJ4/r4;LJ4/G2;IILJ4/i4$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/U3;->a:LJ4/i4;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/U3;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/U3;->c:LJ4/r4;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/U3;->d:LJ4/G2;

    .line 11
    .line 12
    iput p5, p0, LJ4/U3;->e:I

    .line 13
    .line 14
    iput p6, p0, LJ4/U3;->f:I

    .line 15
    .line 16
    iput-object p7, p0, LJ4/U3;->g:LJ4/i4$f;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/U3;->a:LJ4/i4;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/U3;->b:LJ4/q2$e;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v2, p0, LJ4/U3;->d:LJ4/G2;

    .line 15
    .line 16
    iget-object v3, p0, LJ4/U3;->c:LJ4/r4;

    .line 17
    .line 18
    iget v4, p0, LJ4/U3;->e:I

    .line 19
    .line 20
    const/4 v5, -0x4

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v1, v3}, LJ4/k;->n(LJ4/q2$e;LJ4/r4;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    new-instance p0, LJ4/v4;

    .line 30
    .line 31
    invoke-direct {p0, v5}, LJ4/v4;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2, v1, v4, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iget v3, p0, LJ4/U3;->f:I

    .line 39
    .line 40
    invoke-virtual {v0, v1, v3}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    new-instance p0, LJ4/v4;

    .line 47
    .line 48
    invoke-direct {p0, v5}, LJ4/v4;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v1, v4, p0}, LJ4/i4;->Q3(LJ4/G2;LJ4/q2$e;ILJ4/v4;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iget-object p0, p0, LJ4/U3;->g:LJ4/i4$f;

    .line 56
    .line 57
    invoke-interface {p0, v2, v1, v4}, LJ4/i4$f;->g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    return-void
.end method
