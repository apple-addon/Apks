.class public abstract LPe/p;
.super LLe/p;
.source "MusicApp"

# interfaces
.implements LPe/q;


# static fields
.field public static final synthetic f:I


# virtual methods
.method public final s(Landroid/os/Parcel;I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p2, v1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    sget-object p2, Lcom/google/android/gms/location/LocationAvailability;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    invoke-static {p1, p2}, LLe/u;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/google/android/gms/location/LocationAvailability;

    .line 16
    .line 17
    check-cast p0, LLe/k;

    .line 18
    .line 19
    new-instance p1, LLe/j;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LLe/k;->g:Lle/h;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance p2, LO5/a;

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {p2, v1, p0, p1, v2}, LO5/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lle/h;->a:Lte/a;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lte/a;->execute(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    return v0

    .line 42
    :cond_1
    sget-object p2, Lcom/google/android/gms/location/LocationResult;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 43
    .line 44
    invoke-static {p1, p2}, LLe/u;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lcom/google/android/gms/location/LocationResult;

    .line 49
    .line 50
    check-cast p0, LLe/k;

    .line 51
    .line 52
    new-instance p2, LLe/i;

    .line 53
    .line 54
    invoke-direct {p2, p1}, LLe/i;-><init>(Lcom/google/android/gms/location/LocationResult;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, LLe/k;->g:Lle/h;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    new-instance p1, LO5/a;

    .line 63
    .line 64
    const/4 v1, 0x4

    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-direct {p1, v1, p0, p2, v2}, LO5/a;-><init>(ILjava/lang/Object;Ljava/lang/Object;Z)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lle/h;->a:Lte/a;

    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lte/a;->execute(Ljava/lang/Runnable;)V

    .line 72
    .line 73
    .line 74
    return v0
.end method
