.class public final synthetic LJ4/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LJ4/z1$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/I;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput p2, p0, LJ4/I;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LJ4/I;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e(LJ4/r;I)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LJ4/I;->b:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, LJ4/e1;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance v2, Lz3/i;

    .line 10
    .line 11
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 12
    .line 13
    new-instance v3, LUf/E$a;

    .line 14
    .line 15
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    :goto_0
    iget-object v5, p0, LJ4/I;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v5, Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-ge v4, v6, :cond_0

    .line 28
    .line 29
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Lz3/w;

    .line 34
    .line 35
    invoke-virtual {v1}, LJ4/e1;->x0()I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    invoke-virtual {v5, v6, v0}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v3, v5}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    add-int/2addr v4, v0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-direct {v2, v0}, Lz3/i;-><init>(Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, v1, LJ4/e1;->c:LJ4/z1;

    .line 56
    .line 57
    iget p0, p0, LJ4/I;->a:I

    .line 58
    .line 59
    invoke-interface {p1, v0, p2, p0, v2}, LJ4/r;->q1(LJ4/q;IILandroid/os/IBinder;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public f(LJ4/e1;)V
    .locals 3

    .line 1
    check-cast p1, LJ4/y;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LF9/g;

    .line 11
    .line 12
    iget v1, p0, LJ4/I;->a:I

    .line 13
    .line 14
    iget-object v2, p0, LJ4/I;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, LJ4/A1$a;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/I;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {v0, p1, p0, v1, v2}, LF9/g;-><init>(LJ4/y;Ljava/lang/String;ILJ4/A1$a;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p1, LJ4/y;->J:LJ4/x;

    .line 26
    .line 27
    iget-object p1, p0, LJ4/B;->d:LJ4/B$a;

    .line 28
    .line 29
    check-cast p1, LJ4/x$a;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 34
    .line 35
    new-instance v1, LJ4/v;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v1, v0, v2, p1}, LJ4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method
