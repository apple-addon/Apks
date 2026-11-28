.class public final Lge/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/d;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lge/G;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lge/G;->b:Ljava/lang/Object;

    iput-object p2, p0, Lge/G;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lge/I;Lge/J;Lge/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lge/G;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lge/G;->b:Ljava/lang/Object;

    iput-object p3, p0, Lge/G;->c:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lge/G;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lge/G;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/android/billingclient/api/b;

    .line 9
    .line 10
    iget-object p0, p0, Lge/G;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/android/billingclient/api/d;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 15
    .line 16
    iget-object v1, v1, Ls6/a0;->b:Ls6/n;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v0, v0, Lcom/android/billingclient/api/b;->f:Ls6/a0;

    .line 21
    .line 22
    iget-object v0, v0, Ls6/a0;->b:Ls6/n;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, p0, v1}, Ls6/n;->onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 30
    .line 31
    const/4 p0, 0x5

    .line 32
    const-string v0, "BillingClient"

    .line 33
    .line 34
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, Lge/G;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lge/J;

    .line 41
    .line 42
    iget-object p0, p0, Lge/G;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lge/c;

    .line 45
    .line 46
    iget-object p0, p0, Lge/c;->a:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v1, v0, Lge/J;->m0:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {p0, v1}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const/4 v2, 0x0

    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    iput-object p0, v0, Lge/J;->m0:Ljava/lang/String;

    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move p0, v2

    .line 62
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-boolean v3, v0, Lge/J;->o0:Z

    .line 67
    .line 68
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const-string v3, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 77
    .line 78
    sget-object v4, Lge/J;->y0:Lge/b;

    .line 79
    .line 80
    invoke-virtual {v4, v3, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, Lge/J;->h0:Lce/W;

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    if-nez p0, :cond_2

    .line 88
    .line 89
    iget-boolean p0, v0, Lge/J;->o0:Z

    .line 90
    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    :cond_2
    invoke-virtual {v1}, Lce/W;->onApplicationStatusChanged()V

    .line 94
    .line 95
    .line 96
    :cond_3
    iput-boolean v2, v0, Lge/J;->o0:Z

    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
