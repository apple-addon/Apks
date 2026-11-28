.class public final Ls6/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls6/P;


# instance fields
.field public b:Lcom/google/android/gms/internal/play_billing/L2;

.field public final c:Ls6/U;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/play_billing/L2;)V
    .locals 5

    .line 1
    new-instance v0, Ls6/U;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {p1}, LHd/y;->b(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v1, LFd/a;->e:LFd/a;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, LHd/y;->c(LFd/a;)LHd/v;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v1, "PLAY_BILLING_LIBRARY"

    .line 20
    .line 21
    const-string v2, "proto"

    .line 22
    .line 23
    new-instance v3, LEd/c;

    .line 24
    .line 25
    invoke-direct {v3, v2}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, LHj/d;

    .line 29
    .line 30
    const/4 v4, 0x5

    .line 31
    invoke-direct {v2, v4}, LHj/d;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1, v3, v2}, LHd/v;->a(Ljava/lang/String;LEd/c;LEd/g;)LHd/x;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, v0, Ls6/U;->b:LEd/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    const/4 p1, 0x1

    .line 42
    iput-boolean p1, v0, Ls6/U;->a:Z

    .line 43
    .line 44
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Ls6/T;->c:Ls6/U;

    .line 48
    .line 49
    iput-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/play_billing/u2;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Ls6/T;->i(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catchall_0
    const-string p0, "BillingLogger"

    .line 8
    .line 9
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final b(Lcom/google/android/gms/internal/play_billing/u2;I)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/K2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 13
    .line 14
    check-cast v1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 15
    .line 16
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/play_billing/L2;->G(Lcom/google/android/gms/internal/play_billing/L2;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 24
    .line 25
    iput-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    const-string p0, "BillingLogger"

    .line 32
    .line 33
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final c(Lcom/google/android/gms/internal/play_billing/u2;IJ)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/K2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 13
    .line 14
    check-cast v1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 15
    .line 16
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/play_billing/L2;->G(Lcom/google/android/gms/internal/play_billing/L2;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 24
    .line 25
    iput-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 26
    .line 27
    const-wide/16 v0, 0x0

    .line 28
    .line 29
    cmp-long v0, p3, v0

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lcom/google/android/gms/internal/play_billing/K2;

    .line 39
    .line 40
    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 48
    .line 49
    :goto_0
    invoke-virtual {p0, p1, p2}, Ls6/T;->i(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    const-string p0, "BillingLogger"

    .line 54
    .line 55
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final d(Lcom/google/android/gms/internal/play_billing/u2;JZ)V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/google/android/gms/internal/play_billing/t2;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/u2;->y()Lcom/google/android/gms/internal/play_billing/V2;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/google/android/gms/internal/play_billing/R2;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 21
    .line 22
    check-cast v1, Lcom/google/android/gms/internal/play_billing/V2;

    .line 23
    .line 24
    invoke-static {v1, p4}, Lcom/google/android/gms/internal/play_billing/V2;->u(Lcom/google/android/gms/internal/play_billing/V2;Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 28
    .line 29
    .line 30
    iget-object p4, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 31
    .line 32
    check-cast p4, Lcom/google/android/gms/internal/play_billing/u2;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/google/android/gms/internal/play_billing/V2;

    .line 39
    .line 40
    invoke-static {p4, p1}, Lcom/google/android/gms/internal/play_billing/u2;->t(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/V2;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 48
    .line 49
    const-wide/16 v0, 0x0

    .line 50
    .line 51
    cmp-long p4, p2, v0

    .line 52
    .line 53
    if-nez p4, :cond_0

    .line 54
    .line 55
    iget-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget-object p4, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 59
    .line 60
    invoke-virtual {p4}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 61
    .line 62
    .line 63
    move-result-object p4

    .line 64
    check-cast p4, Lcom/google/android/gms/internal/play_billing/K2;

    .line 65
    .line 66
    invoke-virtual {p4, p2, p3}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p4}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 74
    .line 75
    :goto_0
    invoke-virtual {p0, p1, p2}, Ls6/T;->i(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_0
    const-string p0, "BillingLogger"

    .line 80
    .line 81
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final e(Lcom/google/android/gms/internal/play_billing/u2;IJZ)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/K2;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 13
    .line 14
    check-cast v1, Lcom/google/android/gms/internal/play_billing/L2;

    .line 15
    .line 16
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/play_billing/L2;->G(Lcom/google/android/gms/internal/play_billing/L2;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 24
    .line 25
    iput-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/google/android/gms/internal/play_billing/t2;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/u2;->y()Lcom/google/android/gms/internal/play_billing/V2;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lcom/google/android/gms/internal/play_billing/R2;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 44
    .line 45
    .line 46
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 47
    .line 48
    check-cast v0, Lcom/google/android/gms/internal/play_billing/V2;

    .line 49
    .line 50
    invoke-static {v0, p5}, Lcom/google/android/gms/internal/play_billing/V2;->u(Lcom/google/android/gms/internal/play_billing/V2;Z)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 54
    .line 55
    .line 56
    iget-object p5, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 57
    .line 58
    check-cast p5, Lcom/google/android/gms/internal/play_billing/u2;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Lcom/google/android/gms/internal/play_billing/V2;

    .line 65
    .line 66
    invoke-static {p5, p1}, Lcom/google/android/gms/internal/play_billing/u2;->t(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/V2;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 74
    .line 75
    const-wide/16 v0, 0x0

    .line 76
    .line 77
    cmp-long p2, p3, v0

    .line 78
    .line 79
    if-nez p2, :cond_0

    .line 80
    .line 81
    iget-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    iget-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Lcom/google/android/gms/internal/play_billing/K2;

    .line 91
    .line 92
    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 100
    .line 101
    :goto_0
    invoke-virtual {p0, p1, p2}, Ls6/T;->i(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/L2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catchall_0
    const-string p0, "BillingLogger"

    .line 106
    .line 107
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final f(Lcom/android/billingclient/api/d;J)V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J2;->t()Lcom/google/android/gms/internal/play_billing/H2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 9
    .line 10
    check-cast v1, Lcom/google/android/gms/internal/play_billing/J2;

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/play_billing/J2;->y(Lcom/google/android/gms/internal/play_billing/J2;I)V

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/google/android/gms/internal/play_billing/F2;->zze:Lcom/google/android/gms/internal/play_billing/F2;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 19
    .line 20
    .line 21
    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 22
    .line 23
    check-cast v2, Lcom/google/android/gms/internal/play_billing/J2;

    .line 24
    .line 25
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/J2;->u(Lcom/google/android/gms/internal/play_billing/J2;Lcom/google/android/gms/internal/play_billing/F2;)V

    .line 26
    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget v2, p1, Lcom/android/billingclient/api/d;->a:I

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/y2;->h(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p1, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 42
    .line 43
    .line 44
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 45
    .line 46
    check-cast v2, Lcom/google/android/gms/internal/play_billing/B2;

    .line 47
    .line 48
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/B2;->w(Lcom/google/android/gms/internal/play_billing/B2;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 52
    .line 53
    .line 54
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 55
    .line 56
    check-cast p1, Lcom/google/android/gms/internal/play_billing/J2;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 63
    .line 64
    invoke-static {p1, v1}, Lcom/google/android/gms/internal/play_billing/J2;->v(Lcom/google/android/gms/internal/play_billing/J2;Lcom/google/android/gms/internal/play_billing/B2;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-wide/16 v1, 0x0

    .line 72
    .line 73
    cmp-long v1, p2, v1

    .line 74
    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    iget-object p2, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object v1, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/p1;->l()Lcom/google/android/gms/internal/play_billing/l1;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Lcom/google/android/gms/internal/play_billing/K2;

    .line 87
    .line 88
    invoke-virtual {v1, p2, p3}, Lcom/google/android/gms/internal/play_billing/K2;->i(J)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Lcom/google/android/gms/internal/play_billing/L2;

    .line 96
    .line 97
    :goto_0
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 101
    .line 102
    .line 103
    iget-object p2, p1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 104
    .line 105
    check-cast p2, Lcom/google/android/gms/internal/play_billing/X2;

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    check-cast p3, Lcom/google/android/gms/internal/play_billing/J2;

    .line 112
    .line 113
    invoke-static {p2, p3}, Lcom/google/android/gms/internal/play_billing/X2;->z(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/J2;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 121
    .line 122
    iget-object p0, p0, Ls6/T;->c:Ls6/U;

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :catchall_0
    const-string p0, "BillingLogger"

    .line 129
    .line 130
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final g(Lcom/google/android/gms/internal/play_billing/d3;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/J2;->t()Lcom/google/android/gms/internal/play_billing/H2;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 18
    .line 19
    check-cast v2, Lcom/google/android/gms/internal/play_billing/J2;

    .line 20
    .line 21
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/J2;->w(Lcom/google/android/gms/internal/play_billing/J2;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 25
    .line 26
    .line 27
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 28
    .line 29
    check-cast v2, Lcom/google/android/gms/internal/play_billing/J2;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/J2;->y(Lcom/google/android/gms/internal/play_billing/J2;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 36
    .line 37
    .line 38
    iget-object v2, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 39
    .line 40
    check-cast v2, Lcom/google/android/gms/internal/play_billing/J2;

    .line 41
    .line 42
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/J2;->x(Lcom/google/android/gms/internal/play_billing/J2;Lcom/google/android/gms/internal/play_billing/d3;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 46
    .line 47
    .line 48
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 49
    .line 50
    check-cast p1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/google/android/gms/internal/play_billing/J2;

    .line 57
    .line 58
    invoke-static {p1, v1}, Lcom/google/android/gms/internal/play_billing/X2;->z(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/J2;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 66
    .line 67
    iget-object p0, p0, Ls6/T;->c:Ls6/U;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_0
    const-string p0, "BillingLogger"

    .line 74
    .line 75
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final h(Lcom/google/android/gms/internal/play_billing/f3;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Ls6/T;->c:Ls6/U;

    .line 2
    .line 3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 8
    .line 9
    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 13
    .line 14
    .line 15
    iget-object p0, v1, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 16
    .line 17
    check-cast p0, Lcom/google/android/gms/internal/play_billing/X2;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/google/android/gms/internal/play_billing/X2;->t(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/f3;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Lcom/google/android/gms/internal/play_billing/X2;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    const-string p0, "BillingLogger"

    .line 33
    .line 34
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final i(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/L2;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 12
    .line 13
    .line 14
    iget-object p2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 15
    .line 16
    check-cast p2, Lcom/google/android/gms/internal/play_billing/X2;

    .line 17
    .line 18
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/X2;->w(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 26
    .line 27
    iget-object p0, p0, Ls6/T;->c:Ls6/U;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    const-string p0, "BillingLogger"

    .line 34
    .line 35
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final j(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/L2;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 12
    .line 13
    .line 14
    iget-object p2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 15
    .line 16
    check-cast p2, Lcom/google/android/gms/internal/play_billing/X2;

    .line 17
    .line 18
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/play_billing/X2;->x(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/x2;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Ls6/T;->c:Ls6/U;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    const-string p0, "BillingLogger"

    .line 34
    .line 35
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
