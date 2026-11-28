.class public final Lie/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, Lie/l;

    .line 6
    .line 7
    invoke-direct {p1, p0}, Lie/l;-><init>(Landroid/os/IBinder;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Lie/l;

    .line 2
    .line 3
    return-object p0
.end method
