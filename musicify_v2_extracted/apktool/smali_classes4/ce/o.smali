.class public abstract Lce/o;
.super Lcom/google/android/gms/internal/cast/I;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 p2, 0x1

    .line 2
    if-eq p1, p2, :cond_5

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p1, v0, :cond_3

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p1, v2, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x4

    .line 12
    if-eq p1, p0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 16
    .line 17
    .line 18
    const p0, 0xbdfcb8

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 22
    .line 23
    .line 24
    return p2

    .line 25
    :cond_1
    check-cast p0, Lcom/google/android/gms/internal/cast/F;

    .line 26
    .line 27
    new-array p1, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lcom/google/android/gms/internal/cast/F;->h:Lge/b;

    .line 30
    .line 31
    const-string v2, "onAppEnteredBackground"

    .line 32
    .line 33
    invoke-virtual {v1, v2, p1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput v0, p0, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 37
    .line 38
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F;->f:Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/google/android/gms/internal/cast/E;

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/google/android/gms/internal/cast/E;->b()V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 61
    .line 62
    .line 63
    return p2

    .line 64
    :cond_3
    check-cast p0, Lcom/google/android/gms/internal/cast/F;

    .line 65
    .line 66
    new-array p1, v1, [Ljava/lang/Object;

    .line 67
    .line 68
    sget-object v0, Lcom/google/android/gms/internal/cast/F;->h:Lge/b;

    .line 69
    .line 70
    const-string v1, "onAppEnteredForeground"

    .line 71
    .line 72
    invoke-virtual {v0, v1, p1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iput p2, p0, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 76
    .line 77
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/F;->f:Ljava/util/Set;

    .line 78
    .line 79
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Lcom/google/android/gms/internal/cast/E;

    .line 94
    .line 95
    invoke-interface {p1}, Lcom/google/android/gms/internal/cast/E;->a()V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 100
    .line 101
    .line 102
    return p2

    .line 103
    :cond_5
    check-cast p0, Lcom/google/android/gms/internal/cast/F;

    .line 104
    .line 105
    new-instance p1, Lve/b;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 111
    .line 112
    .line 113
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/cast/c0;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 114
    .line 115
    .line 116
    return p2
.end method
