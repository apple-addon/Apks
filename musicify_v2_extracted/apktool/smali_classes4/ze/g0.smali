.class public final Lze/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {p1}, Loe/b;->v(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ge v0, p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-char v1, v0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {p1, v0}, Loe/b;->u(Landroid/os/Parcel;I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 28
    .line 29
    .line 30
    new-instance p0, Lze/f0;

    .line 31
    .line 32
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Lze/f0;

    .line 2
    .line 3
    return-object p0
.end method
