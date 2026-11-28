.class public final Lׅ/kl2;
.super Lׅ/pd2;
.source "_"


# instance fields
.field public final X:Landroid/os/IBinder;

.field public final synthetic x:Lׅ/ed;


# direct methods
.method public constructor <init>(Lׅ/ed;ILandroid/os/IBinder;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/kl2;->x:Lׅ/ed;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p4}, Lׅ/pd2;-><init>(Lׅ/ed;ILandroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lׅ/kl2;->X:Landroid/os/IBinder;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/kl2;->x:Lׅ/ed;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ed;->P:Lׅ/xz1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/z80;

    .line 10
    .line 11
    invoke-interface {v1, p1}, Lׅ/z80;->G(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lׅ/ed;->P(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final В()Z
    .locals 7

    .line 1
    const-string v0, "GmsClient"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/kl2;->X:Landroid/os/IBinder;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    move-object v3, v1

    .line 10
    check-cast v3, Landroid/os/IBinder;

    .line 11
    .line 12
    invoke-interface {v3}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    iget-object v4, p0, Lׅ/kl2;->x:Lׅ/ed;

    .line 17
    .line 18
    invoke-virtual {v4}, Lׅ/ed;->К()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    iget-object v6, v4, Lׅ/ed;->Р:Lׅ/xz1;

    .line 23
    .line 24
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-nez v5, :cond_0

    .line 29
    .line 30
    invoke-virtual {v4}, Lׅ/ed;->К()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    add-int/lit8 v4, v4, 0x22

    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    new-instance v6, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    add-int/2addr v4, v5

    .line 51
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 52
    .line 53
    .line 54
    const-string v4, "service descriptor mismatch: "

    .line 55
    .line 56
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, " vs. "

    .line 63
    .line 64
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    return v2

    .line 78
    :cond_0
    invoke-virtual {v4, v1}, Lׅ/ed;->А(Landroid/os/IBinder;)Landroid/os/IInterface;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    const/4 v1, 0x2

    .line 85
    const/4 v3, 0x4

    .line 86
    invoke-virtual {v4, v1, v3, v0}, Lׅ/ed;->О(IILandroid/os/IInterface;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_1

    .line 91
    .line 92
    const/4 v1, 0x3

    .line 93
    invoke-virtual {v4, v1, v3, v0}, Lׅ/ed;->О(IILandroid/os/IInterface;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    :cond_1
    const/4 v0, 0x0

    .line 100
    iput-object v0, v4, Lׅ/ed;->о:Lcom/google/android/gms/common/ConnectionResult;

    .line 101
    .line 102
    invoke-virtual {v4}, Lׅ/ed;->X()Landroid/os/Bundle;

    .line 103
    .line 104
    .line 105
    if-eqz v6, :cond_2

    .line 106
    .line 107
    iget-object v0, v6, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Lׅ/y80;

    .line 110
    .line 111
    invoke-interface {v0}, Lׅ/y80;->e()V

    .line 112
    .line 113
    .line 114
    :cond_2
    const/4 v0, 0x1

    .line 115
    return v0

    .line 116
    :cond_3
    return v2

    .line 117
    :catch_0
    const-string v1, "service probably died"

    .line 118
    .line 119
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    return v2
.end method
