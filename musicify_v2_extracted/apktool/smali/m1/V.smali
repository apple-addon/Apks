.class public final Lm1/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/M0$a;


# instance fields
.field public final synthetic a:Lm1/P;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lm1/P;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/V;->a:Lm1/P;

    .line 5
    .line 6
    iput-object p2, p0, Lm1/V;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm1/V;->c()Lm1/P$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lm1/P$b;->f:Lz0/F0;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Lz0/F0;->a()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final apply()Lm1/M0$b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lm1/V;->c()Lm1/P$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lm1/V;->a:Lm1/P;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v0, v2}, Lm1/P;->c(Lm1/P$b;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lm1/V;->b:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {v1, p0}, Lm1/P;->f(Ljava/lang/Object;)Lm1/M0$b;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final b(LW/C0;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lm1/V;->c()Lm1/P$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v2, v0, Lm1/P$b;->f:Lz0/F0;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v2, v1

    .line 12
    :goto_0
    const/4 v3, 0x1

    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    invoke-interface {v2}, Lz0/F0;->a()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    iget-object p0, p0, Lm1/V;->a:Lm1/P;

    .line 22
    .line 23
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v4}, LM0/g;->e()Loi/l;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :cond_1
    invoke-static {v4}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    :try_start_0
    iget-object p0, p0, Lm1/P;->a:Lo1/E;

    .line 38
    .line 39
    iput-boolean v3, p0, Lo1/E;->T:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    .line 41
    :try_start_1
    invoke-interface {v2, p1}, Lz0/F0;->b(Lz0/i1;)Z

    .line 42
    .line 43
    .line 44
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    const/4 v0, 0x0

    .line 46
    :try_start_2
    iput-boolean v0, p0, Lo1/E;->T:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    .line 48
    invoke-static {v4, v5, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 49
    .line 50
    .line 51
    return p1

    .line 52
    :catchall_0
    move-exception p0

    .line 53
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    :catchall_1
    move-exception p0

    .line 58
    invoke-static {v4, v5, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    return v3
.end method

.method public final c()Lm1/P$b;
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/V;->a:Lm1/P;

    .line 2
    .line 3
    iget-object v1, v0, Lm1/P;->k:LF/K;

    .line 4
    .line 5
    iget-object p0, p0, Lm1/V;->b:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v1, p0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lo1/E;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Lm1/P;->f:LF/K;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lm1/P$b;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public final cancel()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/V;->c()Lm1/P$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lm1/P$b;->f:Lz0/F0;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lm1/V;->a:Lm1/P;

    .line 14
    .line 15
    iget-object p0, p0, Lm1/V;->b:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v0, p0}, Lm1/P;->b(Lm1/P;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method
