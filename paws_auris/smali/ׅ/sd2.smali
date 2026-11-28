.class public final Lׅ/sd2;
.super Lׅ/jd2;
.source "_"


# instance fields
.field public final A:Ljava/lang/Object;

.field public final B:Lׅ/xz1;

.field public final synthetic А:I


# direct methods
.method public constructor <init>(ILׅ/xz1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/jd2;-><init>(I)V

    iput-object p2, p0, Lׅ/sd2;->B:Lׅ/xz1;

    return-void
.end method

.method public constructor <init>(Lׅ/ld2;Lׅ/xz1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/sd2;->А:I

    const/4 v0, 0x3

    .line 3
    invoke-direct {p0, v0, p2}, Lׅ/sd2;-><init>(ILׅ/xz1;)V

    iput-object p1, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/qm0;Lׅ/xz1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/sd2;->А:I

    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0, p2}, Lׅ/sd2;-><init>(ILׅ/xz1;)V

    iput-object p1, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    return-void
.end method

.method private final bridge synthetic x(Lׅ/vb1;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method private final bridge synthetic y(Lׅ/vb1;Z)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(Lׅ/bd2;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sd2;->А:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lׅ/bd2;->y:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/qm0;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/ld2;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1

    .line 24
    :pswitch_0
    iget-object p1, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lׅ/ld2;

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/ld2;->В:Lׅ/l22;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/a6;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lׅ/a6;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final В(Lׅ/bd2;)[Lcom/google/android/gms/common/Feature;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/sd2;->А:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lׅ/bd2;->y:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lׅ/qm0;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lׅ/ld2;

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p1, Lׅ/ld2;->В:Lׅ/l22;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/l22;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, [Lcom/google/android/gms/common/Feature;

    .line 27
    .line 28
    :goto_0
    return-object p1

    .line 29
    :pswitch_0
    iget-object p1, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, Lׅ/ld2;

    .line 32
    .line 33
    iget-object p1, p1, Lׅ/ld2;->В:Lׅ/l22;

    .line 34
    .line 35
    iget-object p1, p1, Lׅ/l22;->X:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, [Lcom/google/android/gms/common/Feature;

    .line 38
    .line 39
    return-object p1

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final Х(Lׅ/bd2;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lׅ/sd2;->у(Lׅ/bd2;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/xz1;->А(Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_1
    move-exception p1

    .line 13
    invoke-static {p1}, Lׅ/jd2;->X(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Lׅ/sd2;->А(Lcom/google/android/gms/common/api/Status;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_2
    move-exception p1

    .line 22
    invoke-static {p1}, Lׅ/jd2;->X(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Lׅ/sd2;->А(Lcom/google/android/gms/common/api/Status;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public final у(Lׅ/bd2;)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/sd2;->А:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lׅ/bd2;->y:Ljava/util/HashMap;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lׅ/qm0;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lׅ/ld2;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/bd2;->х:Lׅ/y5;

    .line 21
    .line 22
    iget-object v1, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 23
    .line 24
    iget-object v2, v0, Lׅ/ld2;->B:Lׅ/ip1;

    .line 25
    .line 26
    iget-object v2, v2, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lׅ/cd1;

    .line 29
    .line 30
    iget-object v2, v2, Lׅ/cd1;->B:Lׅ/qc0;

    .line 31
    .line 32
    invoke-virtual {v2, p1, v1}, Lׅ/qc0;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, v0, Lׅ/ld2;->В:Lׅ/l22;

    .line 36
    .line 37
    iget-object p1, p1, Lׅ/l22;->A:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lׅ/rm0;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p1, Lׅ/rm0;->В:Lׅ/qm0;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 46
    .line 47
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lׅ/xz1;->A(Ljava/lang/Boolean;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void

    .line 53
    :pswitch_0
    iget-object v0, p0, Lׅ/sd2;->A:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lׅ/ld2;

    .line 56
    .line 57
    iget-object v1, v0, Lׅ/ld2;->В:Lׅ/l22;

    .line 58
    .line 59
    iget-object v2, p1, Lׅ/bd2;->х:Lׅ/y5;

    .line 60
    .line 61
    iget-object v3, p0, Lׅ/sd2;->B:Lׅ/xz1;

    .line 62
    .line 63
    iget-object v4, v1, Lׅ/l22;->x:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v4, Lׅ/cd1;

    .line 66
    .line 67
    iget-object v4, v4, Lׅ/cd1;->В:Lׅ/ip1;

    .line 68
    .line 69
    invoke-virtual {v4, v2, v3}, Lׅ/ip1;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object v1, v1, Lׅ/l22;->A:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lׅ/rm0;

    .line 75
    .line 76
    iget-object v1, v1, Lׅ/rm0;->В:Lׅ/qm0;

    .line 77
    .line 78
    if-eqz v1, :cond_1

    .line 79
    .line 80
    iget-object p1, p1, Lׅ/bd2;->y:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final bridge synthetic х(Lׅ/vb1;Z)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/sd2;->А:I

    .line 2
    .line 3
    return-void
.end method
