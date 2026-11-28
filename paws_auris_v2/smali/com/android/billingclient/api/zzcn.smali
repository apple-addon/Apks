.class final Lcom/android/billingclient/api/zzcn;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Lׅ/mm;

.field public В:Z


# virtual methods
.method public final zza(Lׅ/yo2;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/android/billingclient/api/zzcn;->В:Z

    .line 2
    .line 3
    const-string v1, "BillingLogger"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "Skipping logging since initialization failed."

    .line 8
    .line 9
    invoke-static {v1, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/zzcn;->B:Lׅ/mm;

    .line 14
    .line 15
    new-instance v2, Lׅ/eb;

    .line 16
    .line 17
    sget-object v3, Lׅ/u71;->B:Lׅ/u71;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-direct {v2, v4, p1, v3}, Lׅ/eb;-><init>(Ljava/lang/Integer;Ljava/lang/Object;Lׅ/u71;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lׅ/mm;->А(Lׅ/eb;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    const-string p1, "logging failed."

    .line 28
    .line 29
    invoke-static {v1, p1}, Lׅ/zi2;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
