.class public final Lׅ/td2;
.super Lׅ/jd2;
.source "_"


# instance fields
.field public final A:Lׅ/cc0;

.field public final B:Lׅ/wz1;

.field public final А:Lׅ/xz1;


# direct methods
.method public constructor <init>(ILׅ/wz1;Lׅ/xz1;Lׅ/cc0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/jd2;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/td2;->А:Lׅ/xz1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/td2;->B:Lׅ/wz1;

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/td2;->A:Lׅ/cc0;

    .line 9
    .line 10
    const/4 p3, 0x2

    .line 11
    if-ne p1, p3, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p2, Lׅ/wz1;->B:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p2, "Best-effort write calls cannot pass methods that should auto-resolve missing features."

    .line 21
    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/td2;->А:Lׅ/xz1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(Lׅ/bd2;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/td2;->B:Lׅ/wz1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/wz1;->B:Z

    .line 4
    .line 5
    return p1
.end method

.method public final А(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/td2;->A:Lׅ/cc0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/google/android/gms/common/api/Status;->X:Landroid/app/PendingIntent;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lׅ/ud1;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Lׅ/a6;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object p1, p0, Lׅ/td2;->А:Lׅ/xz1;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final В(Lׅ/bd2;)[Lcom/google/android/gms/common/Feature;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/td2;->B:Lׅ/wz1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 4
    .line 5
    return-object p1
.end method

.method public final Х(Lׅ/bd2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/td2;->А:Lׅ/xz1;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lׅ/td2;->B:Lׅ/wz1;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/bd2;->х:Lׅ/y5;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/wz1;

    .line 10
    .line 11
    iget-object v1, v1, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Lׅ/ed1;

    .line 14
    .line 15
    invoke-interface {v1, p1, v0}, Lׅ/ed1;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :catch_2
    move-exception p1

    .line 24
    goto :goto_2

    .line 25
    :goto_0
    invoke-virtual {v0, p1}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :goto_1
    invoke-static {p1}, Lׅ/jd2;->X(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lׅ/td2;->А(Lcom/google/android/gms/common/api/Status;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :goto_2
    throw p1
.end method

.method public final х(Lׅ/vb1;Z)V
    .locals 4

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p1, Lׅ/vb1;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/td2;->А:Lׅ/xz1;

    .line 10
    .line 11
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object p2, v1, Lׅ/xz1;->В:Lׅ/kx0;

    .line 15
    .line 16
    new-instance v0, Lׅ/vb1;

    .line 17
    .line 18
    const/16 v2, 0x16

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v0, p1, v1, v2, v3}, Lׅ/vb1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, v0}, Lׅ/kx0;->В(Lׅ/wz0;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
