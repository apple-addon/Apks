.class public final Lje/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 10

    .line 1
    invoke-static {p1}, Loe/b;->v(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const-wide/16 v1, -0x1

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move v6, v0

    .line 10
    move v9, v6

    .line 11
    move-wide v7, v1

    .line 12
    move-object v5, v3

    .line 13
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-ge v0, p0, :cond_4

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-char v1, v0

    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq v1, v2, :cond_3

    .line 26
    .line 27
    const/4 v2, 0x2

    .line 28
    if-eq v1, v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    if-eq v1, v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    if-eq v1, v2, :cond_0

    .line 35
    .line 36
    invoke-static {p1, v0}, Loe/b;->u(Landroid/os/Parcel;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    move v9, v0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-static {p1, v0}, Loe/b;->s(Landroid/os/Parcel;I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    move-wide v7, v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-static {p1, v0}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    move v6, v0

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-static {p1, v0}, Loe/b;->g(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    move-object v5, v0

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Lje/d;

    .line 68
    .line 69
    invoke-direct/range {v4 .. v9}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 70
    .line 71
    .line 72
    return-object v4
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Lje/d;

    .line 2
    .line 3
    return-object p0
.end method
