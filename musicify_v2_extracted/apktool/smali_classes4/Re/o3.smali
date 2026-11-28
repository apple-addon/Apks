.class public final LRe/o3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/n3;Landroid/content/ComponentName;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/o3;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/o3;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/o3;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/f;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/o3;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/o3;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/o3;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LRe/o3;->a:I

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
    const/16 v2, 0xd

    .line 11
    .line 12
    iget-object v3, p0, LRe/o3;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Lcom/android/billingclient/api/b;

    .line 15
    .line 16
    invoke-virtual {v3, v2, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iget-object p0, p0, LRe/o3;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Ls6/f;

    .line 23
    .line 24
    invoke-interface {p0, v1, v0}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-object v0, p0, LRe/o3;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, LRe/n3;

    .line 31
    .line 32
    iget-object v0, v0, LRe/n3;->c:LRe/K2;

    .line 33
    .line 34
    invoke-virtual {v0}, LRe/O;->g()V

    .line 35
    .line 36
    .line 37
    iget-object v1, v0, LRe/K2;->d:LRe/U;

    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    iput-object v1, v0, LRe/K2;->d:LRe/U;

    .line 43
    .line 44
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "Disconnected from device MeasurementService"

    .line 49
    .line 50
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 51
    .line 52
    iget-object p0, p0, LRe/o3;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Landroid/content/ComponentName;

    .line 55
    .line 56
    invoke-virtual {v1, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, LRe/O;->g()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LRe/K2;->u()V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
