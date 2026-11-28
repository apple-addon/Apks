.class public final Lp0/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb0/m1;


# instance fields
.field public final synthetic a:Lp0/p0;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lp0/p0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/n0;->a:Lp0/p0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lp0/n0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object p0, p0, Lp0/n0;->a:Lp0/p0;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/p0;->s:Lz0/C0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lp0/p0;->t:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0}, Lp0/p0;->t(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lp0/n0;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lb0/F0;->SelectionStart:Lb0/F0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lb0/F0;->SelectionEnd:Lb0/F0;

    .line 9
    .line 10
    :goto_0
    iget-object p0, p0, Lp0/n0;->a:Lp0/p0;

    .line 11
    .line 12
    iget-object v2, p0, Lp0/p0;->s:Lz0/C0;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lp0/p0;->l(Z)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {v0, v1}, Lp0/S;->a(J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object v2, p0, Lp0/p0;->d:Lb0/U0;

    .line 26
    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {v2}, Lb0/U0;->d()Lb0/O1;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v2, v0, v1}, Lb0/O1;->e(J)J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    iput-wide v0, p0, Lp0/p0;->p:J

    .line 41
    .line 42
    new-instance v2, LU0/c;

    .line 43
    .line 44
    invoke-direct {v2, v0, v1}, LU0/c;-><init>(J)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lp0/p0;->t:Lz0/C0;

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const-wide/16 v0, 0x0

    .line 53
    .line 54
    iput-wide v0, p0, Lp0/p0;->r:J

    .line 55
    .line 56
    const/4 v0, -0x1

    .line 57
    iput v0, p0, Lp0/p0;->u:I

    .line 58
    .line 59
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 64
    .line 65
    iget-object v0, v0, Lb0/U0;->q:Lz0/C0;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    const/4 v0, 0x0

    .line 71
    invoke-virtual {p0, v0}, Lp0/p0;->t(Z)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_1
    return-void
.end method

.method public final c(JLp0/E;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object p0, p0, Lp0/n0;->a:Lp0/p0;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/p0;->s:Lz0/C0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lp0/p0;->t:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0}, Lp0/p0;->t(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final e(J)V
    .locals 8

    .line 1
    iget-object v0, p0, Lp0/n0;->a:Lp0/p0;

    .line 2
    .line 3
    iget-wide v1, v0, Lp0/p0;->r:J

    .line 4
    .line 5
    invoke-static {v1, v2, p1, p2}, LU0/c;->f(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    iput-wide p1, v0, Lp0/p0;->r:J

    .line 10
    .line 11
    iget-wide v1, v0, Lp0/p0;->p:J

    .line 12
    .line 13
    invoke-static {v1, v2, p1, p2}, LU0/c;->f(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide p1

    .line 17
    new-instance v1, LU0/c;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, LU0/c;-><init>(J)V

    .line 20
    .line 21
    .line 22
    iget-object p1, v0, Lp0/p0;->t:Lz0/C0;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lp0/p0;->n()LE1/L;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0}, Lp0/p0;->i()LU0/c;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    sget-object v6, Lp0/E$a;->e:LI3/d;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    iget-boolean v5, p0, Lp0/n0;->b:Z

    .line 42
    .line 43
    iget-wide v2, p1, LU0/c;->a:J

    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    invoke-static/range {v0 .. v7}, Lp0/p0;->c(Lp0/p0;LE1/L;JZZLp0/E;Z)J

    .line 47
    .line 48
    .line 49
    const/4 p0, 0x0

    .line 50
    invoke-virtual {v0, p0}, Lp0/p0;->t(Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onCancel()V
    .locals 0

    .line 1
    return-void
.end method
