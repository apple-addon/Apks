.class public final LRe/C1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRe/C1;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LRe/C1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p1, p0, LRe/C1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LRe/C1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/C1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LRe/k4;

    .line 9
    .line 10
    iget-object p0, p0, LRe/C1;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LRe/K2;

    .line 13
    .line 14
    iget-object v1, p0, LRe/K2;->d:LRe/U;

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "Discarding data. Failed to send app launch"

    .line 23
    .line 24
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    :try_start_0
    invoke-interface {v1, v0}, LRe/U;->Q(LRe/k4;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LRe/u1;->a:LRe/R0;

    .line 34
    .line 35
    invoke-virtual {v2}, LRe/R0;->p()LRe/e0;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, LRe/e0;->s()Z

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {p0, v1, v2, v0}, LRe/K2;->q(LRe/U;Loe/a;LRe/k4;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception v0

    .line 51
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v1, "Failed to send app launch to the service"

    .line 56
    .line 57
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void

    .line 63
    :pswitch_0
    iget-object v0, p0, LRe/C1;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 66
    .line 67
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 68
    .line 69
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-virtual {v0, v1}, LRe/K2;->B(Z)LRe/k4;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v2, LRe/a3;

    .line 79
    .line 80
    iget-object p0, p0, LRe/C1;->b:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p0, Lcom/google/android/gms/internal/measurement/p0;

    .line 83
    .line 84
    invoke-direct {v2, v0, v1, p0}, LRe/a3;-><init>(LRe/K2;LRe/k4;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
