.class public final Ls6/L;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lw2/a;

.field public final synthetic b:Ljava/lang/Runnable;

.field public final synthetic c:Lcom/android/billingclient/api/h;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/h;ILw2/a;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Ls6/L;->d:I

    .line 5
    .line 6
    iput-object p3, p0, Ls6/L;->a:Lw2/a;

    .line 7
    .line 8
    iput-object p4, p0, Ls6/L;->b:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Ls6/L;->c:Lcom/android/billingclient/api/h;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    instance-of p1, p1, Ljava/util/concurrent/TimeoutException;

    .line 2
    .line 3
    const/16 v0, 0x1c

    .line 4
    .line 5
    const-string v1, "BillingClientTesting"

    .line 6
    .line 7
    iget-object v2, p0, Ls6/L;->c:Lcom/android/billingclient/api/h;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzaX:Lcom/google/android/gms/internal/play_billing/A2;

    .line 12
    .line 13
    sget-object v3, Lcom/android/billingclient/api/i;->F:Lcom/android/billingclient/api/d;

    .line 14
    .line 15
    invoke-virtual {v2, v0, v3, p1}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/play_billing/A2;->zzaQ:Lcom/google/android/gms/internal/play_billing/A2;

    .line 23
    .line 24
    sget-object v3, Lcom/android/billingclient/api/i;->F:Lcom/android/billingclient/api/d;

    .line 25
    .line 26
    invoke-virtual {v2, v0, v3, p1}, Lcom/android/billingclient/api/h;->P(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object p0, p0, Ls6/L;->b:Ljava/lang/Runnable;

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
