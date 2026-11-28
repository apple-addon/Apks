.class public final LTe/a;
.super Lne/g;
.source "MusicApp"

# interfaces
.implements LSe/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lne/g<",
        "LTe/f;",
        ">;",
        "LSe/f;"
    }
.end annotation


# instance fields
.field public final f0:Z

.field public final g0:Lne/d;

.field public final h0:Landroid/os/Bundle;

.field public final i0:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lne/d;Landroid/os/Bundle;Lke/g$a;Lke/g$b;)V
    .locals 7

    .line 1
    const/16 v3, 0x2c

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-direct/range {v0 .. v6}, Lne/g;-><init>(Landroid/content/Context;Landroid/os/Looper;ILne/d;Lle/d;Lle/k;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    iput-boolean p0, v0, LTe/a;->f0:Z

    .line 14
    .line 15
    iput-object v4, v0, LTe/a;->g0:Lne/d;

    .line 16
    .line 17
    iput-object p4, v0, LTe/a;->h0:Landroid/os/Bundle;

    .line 18
    .line 19
    iget-object p0, v4, Lne/d;->h:Ljava/lang/Integer;

    .line 20
    .line 21
    iput-object p0, v0, LTe/a;->i0:Ljava/lang/Integer;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "com.google.android.gms.signin.internal.ISignInService"

    .line 2
    .line 3
    return-object p0
.end method

.method public final B()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "com.google.android.gms.signin.service.START"

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()V
    .locals 1

    .line 1
    new-instance v0, Lne/b$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lne/b$d;-><init>(Lne/b;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lne/b;->l(Lne/b$c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LTe/a;->f0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final m()I
    .locals 0

    .line 1
    const p0, 0xbdfcb8

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final p(Lle/O;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, LTe/a;->g0:Lne/d;

    .line 4
    .line 5
    iget-object v2, v2, Lne/d;->a:Landroid/accounts/Account;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    const-string v3, "<<default account>>"

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    :try_start_1
    new-instance v2, Landroid/accounts/Account;

    .line 13
    .line 14
    const-string v4, "com.google"

    .line 15
    .line 16
    invoke-direct {v2, v3, v4}, Landroid/accounts/Account;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object v4, v2, Landroid/accounts/Account;->name:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    iget-object v3, p0, Lne/b;->c:Landroid/content/Context;

    .line 28
    .line 29
    invoke-static {v3}, Lae/b;->a(Landroid/content/Context;)Lae/b;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v3}, Lae/b;->b()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object v3, v1

    .line 39
    :goto_1
    new-instance v4, Lne/D;

    .line 40
    .line 41
    iget-object v5, p0, LTe/a;->i0:Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-static {v5}, Lne/m;->h(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    const/4 v6, 0x2

    .line 51
    invoke-direct {v4, v6, v2, v5, v3}, Lne/D;-><init>(ILandroid/accounts/Account;ILcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lne/b;->z()Landroid/os/IInterface;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, LTe/f;

    .line 59
    .line 60
    new-instance v2, LTe/i;

    .line 61
    .line 62
    invoke-direct {v2, v0, v4}, LTe/i;-><init>(ILne/D;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v4, p0, LGe/a;->g:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sget v4, LGe/c;->a:I

    .line 75
    .line 76
    invoke-virtual {v3, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 77
    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-virtual {v2, v3, v4}, LTe/i;->writeToParcel(Landroid/os/Parcel;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p1}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 87
    .line 88
    .line 89
    move-result-object v2
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 90
    :try_start_2
    iget-object p0, p0, LGe/a;->f:Landroid/os/IBinder;

    .line 91
    .line 92
    const/16 v5, 0xc

    .line 93
    .line 94
    invoke-interface {p0, v5, v3, v2, v4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Landroid/os/Parcel;->readException()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    .line 99
    .line 100
    :try_start_3
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :catchall_0
    move-exception p0

    .line 108
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 112
    .line 113
    .line 114
    throw p0
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    .line 115
    :catch_0
    :try_start_4
    new-instance p0, LTe/k;

    .line 116
    .line 117
    new-instance v2, Lje/b;

    .line 118
    .line 119
    const/16 v3, 0x8

    .line 120
    .line 121
    invoke-direct {v2, v3, v1, v1}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {p0, v0, v2, v1}, LTe/k;-><init>(ILje/b;Lne/F;)V

    .line 125
    .line 126
    .line 127
    new-instance v0, Lle/N;

    .line 128
    .line 129
    invoke-direct {v0, p1, p0}, Lle/N;-><init>(Lle/O;LTe/k;)V

    .line 130
    .line 131
    .line 132
    iget-object p0, p1, Lle/O;->g:LGe/f;

    .line 133
    .line 134
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_1

    .line 135
    .line 136
    .line 137
    :catch_1
    return-void
.end method

.method public final s(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const-string p0, "com.google.android.gms.signin.internal.ISignInService"

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, LTe/f;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    check-cast v0, LTe/f;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance v0, LTe/f;

    .line 19
    .line 20
    invoke-direct {v0, p1, p0}, LGe/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final x()Landroid/os/Bundle;
    .locals 3

    .line 1
    iget-object v0, p0, LTe/a;->g0:Lne/d;

    .line 2
    .line 3
    iget-object v1, v0, Lne/d;->e:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lne/b;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object p0, p0, LTe/a;->h0:Landroid/os/Bundle;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    const-string v1, "com.google.android.gms.signin.internal.realClientPackageName"

    .line 20
    .line 21
    iget-object v0, v0, Lne/d;->e:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object p0
.end method
