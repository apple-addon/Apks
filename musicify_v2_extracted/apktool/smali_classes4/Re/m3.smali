.class public final LRe/m3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/n3;LRe/U;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/m3;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/m3;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/m3;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRe/m3;->a:I

    iput-object p1, p0, LRe/m3;->b:Ljava/lang/Object;

    iput-object p3, p0, LRe/m3;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LRe/m3;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzx:Lcom/google/android/gms/internal/play_billing/A2;

    .line 7
    .line 8
    sget-object v1, Lcom/android/billingclient/api/i;->k:Lcom/android/billingclient/api/d;

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    iget-object v3, p0, LRe/m3;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lcom/android/billingclient/api/b;

    .line 14
    .line 15
    invoke-virtual {v3, v2, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Ls6/c;

    .line 21
    .line 22
    invoke-interface {p0, v1}, Ls6/c;->onAcknowledgePurchaseResponse(Lcom/android/billingclient/api/d;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, LRe/m3;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Landroidx/lifecycle/u;

    .line 29
    .line 30
    iget-object p0, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Landroidx/lifecycle/j0;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, LRe/n3;

    .line 41
    .line 42
    monitor-enter v0

    .line 43
    :try_start_0
    iget-object v1, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, LRe/n3;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iput-boolean v2, v1, LRe/n3;->a:Z

    .line 49
    .line 50
    iget-object v1, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, LRe/n3;

    .line 53
    .line 54
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 55
    .line 56
    invoke-virtual {v1}, LRe/K2;->w()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_0

    .line 61
    .line 62
    iget-object v1, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, LRe/n3;

    .line 65
    .line 66
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 67
    .line 68
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 73
    .line 74
    const-string v2, "Connected to service"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, LRe/m3;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v1, LRe/n3;

    .line 82
    .line 83
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 84
    .line 85
    iget-object p0, p0, LRe/m3;->b:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, LRe/U;

    .line 88
    .line 89
    invoke-virtual {v1}, LRe/O;->g()V

    .line 90
    .line 91
    .line 92
    iput-object p0, v1, LRe/K2;->d:LRe/U;

    .line 93
    .line 94
    invoke-virtual {v1}, LRe/K2;->A()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, LRe/K2;->z()V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catchall_0
    move-exception p0

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    :goto_0
    monitor-exit v0

    .line 104
    return-void

    .line 105
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    throw p0

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
