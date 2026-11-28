.class public final synthetic LJ4/Q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/a3$g;
.implements LC3/o;
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/Q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LJ4/Q0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    iget-object p1, p0, LJ4/Q0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, LJ4/i4;

    .line 6
    .line 7
    iget-object p1, p1, LJ4/i4;->g:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, LJ4/G2;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, LJ4/G2;->p()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p0, LJ4/Q0;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, LJ4/q2$e;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, p0, v0}, LJ4/G2;->m(LJ4/q2$e;Z)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/Q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/a3;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object v1, v0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {v1}, LJ4/n4;->m0()Lz3/w;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v2, v0, LJ4/G2;->e:LJ4/q2$b;

    .line 21
    .line 22
    iget-object v0, v0, LJ4/G2;->k:LJ4/q2;

    .line 23
    .line 24
    iget-object v1, v1, Lz3/w;->a:Ljava/lang/String;

    .line 25
    .line 26
    iget-object p0, p0, LJ4/Q0;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Lz3/G;

    .line 29
    .line 30
    invoke-interface {v2, v0, p1, v1, p0}, LJ4/q2$b;->d(LJ4/q2;LJ4/q2$e;Ljava/lang/String;Lz3/G;)LZf/o;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/t1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_4

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    instance-of p3, p2, Lq8/Ge;

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/Ge;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_4

    .line 23
    .line 24
    const p3, 0x7f0a0786

    .line 25
    .line 26
    .line 27
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v0, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    instance-of v0, p3, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    move-object p1, p3

    .line 38
    check-cast p1, Ljava/lang/Integer;

    .line 39
    .line 40
    :cond_2
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    :goto_2
    move v2, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    const/4 p1, -0x1

    .line 49
    goto :goto_2

    .line 50
    :goto_3
    iget-object p1, p0, LJ4/Q0;->a:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v0, p1

    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v3, "ShelfItem"

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 63
    .line 64
    const/16 v6, 0x60

    .line 65
    .line 66
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, LJ4/Q0;->b:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, LX8/m0;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    :cond_4
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/Q0;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LJ4/m4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/Q0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    iget-boolean v0, v0, LJ4/m4;->v:Z

    .line 16
    .line 17
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
