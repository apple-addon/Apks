.class public final LS/i0;
.super Lx2/U$b;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lx2/q;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final b:LS/w1;

.field public c:Z

.field public d:Z

.field public e:Lx2/V;


# direct methods
.method public constructor <init>(LS/w1;)V
    .locals 1

    .line 1
    iget-boolean v0, p1, LS/w1;->u:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lx2/U$b;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LS/i0;->b:LS/w1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lx2/U;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LS/i0;->c:Z

    .line 3
    .line 4
    iput-boolean v0, p0, LS/i0;->d:Z

    .line 5
    .line 6
    iget-object v0, p0, LS/i0;->e:Lx2/V;

    .line 7
    .line 8
    iget-object p1, p1, Lx2/U;->a:Lx2/U$c;

    .line 9
    .line 10
    iget-object p1, p1, Lx2/U$c;->a:Landroid/view/WindowInsetsAnimation;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/WindowInsetsAnimation;->getDurationMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v1

    .line 16
    const-wide/16 v3, 0x0

    .line 17
    .line 18
    cmp-long p1, v1, v3

    .line 19
    .line 20
    if-lez p1, :cond_0

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, LS/i0;->b:LS/w1;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, Lx2/V;->a:Lx2/V$k;

    .line 30
    .line 31
    const/16 v2, 0x8

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, LS/C1;->a(Ln2/b;)LS/n0;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p1, LS/w1;->t:LS/q1;

    .line 42
    .line 43
    invoke-virtual {v4, v3}, LS/q1;->f(LS/n0;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1}, LS/C1;->a(Ln2/b;)LS/n0;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iget-object v2, p1, LS/w1;->s:LS/q1;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, LS/q1;->f(LS/n0;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, v0}, LS/w1;->b(LS/w1;Lx2/V;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    const/4 p1, 0x0

    .line 63
    iput-object p1, p0, LS/i0;->e:Lx2/V;

    .line 64
    .line 65
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS/i0;->c:Z

    .line 3
    .line 4
    iput-boolean v0, p0, LS/i0;->d:Z

    .line 5
    .line 6
    return-void
.end method

.method public final c(Lx2/V;Ljava/util/List;)Lx2/V;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx2/V;",
            "Ljava/util/List<",
            "Lx2/U;",
            ">;)",
            "Lx2/V;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LS/i0;->b:LS/w1;

    .line 2
    .line 3
    invoke-static {p0, p1}, LS/w1;->b(LS/w1;Lx2/V;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p0, p0, LS/w1;->u:Z

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    sget-object p0, Lx2/V;->b:Lx2/V;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    return-object p1
.end method

.method public final d(Lx2/U;Lx2/U$a;)Lx2/U$a;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LS/i0;->c:Z

    .line 3
    .line 4
    return-object p2
.end method

.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 5

    .line 1
    iput-object p2, p0, LS/i0;->e:Lx2/V;

    .line 2
    .line 3
    iget-object v0, p0, LS/i0;->b:LS/w1;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p2, Lx2/V;->a:Lx2/V$k;

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-static {v3}, LS/C1;->a(Ln2/b;)LS/n0;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v4, v0, LS/w1;->s:LS/q1;

    .line 21
    .line 22
    invoke-virtual {v4, v3}, LS/q1;->f(LS/n0;)V

    .line 23
    .line 24
    .line 25
    iget-boolean v3, p0, LS/i0;->c:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v2, 0x1e

    .line 32
    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-boolean p0, p0, LS/i0;->d:Z

    .line 40
    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, LS/C1;->a(Ln2/b;)LS/n0;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    iget-object p1, v0, LS/w1;->t:LS/q1;

    .line 52
    .line 53
    invoke-virtual {p1, p0}, LS/q1;->f(LS/n0;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0, p2}, LS/w1;->b(LS/w1;Lx2/V;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    iget-boolean p0, v0, LS/w1;->u:Z

    .line 60
    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    sget-object p0, Lx2/V;->b:Lx2/V;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_2
    return-object p2
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final run()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LS/i0;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LS/i0;->c:Z

    .line 7
    .line 8
    iput-boolean v0, p0, LS/i0;->d:Z

    .line 9
    .line 10
    iget-object v0, p0, LS/i0;->e:Lx2/V;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, LS/i0;->b:LS/w1;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v2, v0, Lx2/V;->a:Lx2/V$k;

    .line 20
    .line 21
    const/16 v3, 0x8

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lx2/V$k;->g(I)Ln2/b;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, LS/C1;->a(Ln2/b;)LS/n0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, v1, LS/w1;->t:LS/q1;

    .line 32
    .line 33
    invoke-virtual {v3, v2}, LS/q1;->f(LS/n0;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1, v0}, LS/w1;->b(LS/w1;Lx2/V;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-object v0, p0, LS/i0;->e:Lx2/V;

    .line 41
    .line 42
    :cond_0
    return-void
.end method
