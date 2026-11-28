.class public final Ls6/U;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Z

.field public b:LEd/h;


# virtual methods
.method public final a(Lcom/google/android/gms/internal/play_billing/X2;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Ls6/U;->a:Z

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const-string v2, "BillingLogger"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 9
    .line 10
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_0
    iget-object p0, p0, Ls6/U;->b:LEd/h;

    .line 15
    .line 16
    new-instance v0, LEd/a;

    .line 17
    .line 18
    sget-object v3, LEd/e;->DEFAULT:LEd/e;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-direct {v0, v4, p1, v3, v4}, LEd/a;-><init>(Ljava/lang/Integer;Ljava/lang/Object;LEd/e;LEd/b;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, LHd/x;

    .line 25
    .line 26
    new-instance p1, LHd/w;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {p1, v3}, LHd/w;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, LHd/x;->a(LEd/a;LEd/j;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catchall_0
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 37
    .line 38
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method
