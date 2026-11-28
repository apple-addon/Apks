.class public final Lze/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {p1}, Loe/b;->v(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    move-object v2, v1

    .line 8
    move-object v3, v2

    .line 9
    move-object v4, v3

    .line 10
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    if-ge v5, p0, :cond_4

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    int-to-char v6, v5

    .line 21
    const/4 v7, 0x1

    .line 22
    if-eq v6, v7, :cond_3

    .line 23
    .line 24
    const/4 v7, 0x2

    .line 25
    if-eq v6, v7, :cond_2

    .line 26
    .line 27
    const/4 v7, 0x3

    .line 28
    if-eq v6, v7, :cond_1

    .line 29
    .line 30
    const/4 v7, 0x4

    .line 31
    if-eq v6, v7, :cond_0

    .line 32
    .line 33
    invoke-static {p1, v5}, Loe/b;->u(Landroid/os/Parcel;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {p1, v5}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {p1, v5}, Loe/b;->b(Landroid/os/Parcel;I)[B

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {p1, v5}, Loe/b;->b(Landroid/os/Parcel;I)[B

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-static {p1, v5}, Loe/b;->b(Landroid/os/Parcel;I)[B

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_0

    .line 57
    :cond_4
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 58
    .line 59
    .line 60
    new-instance p0, Lze/E;

    .line 61
    .line 62
    if-nez v2, :cond_5

    .line 63
    .line 64
    move-object p1, v1

    .line 65
    goto :goto_1

    .line 66
    :cond_5
    array-length p1, v2

    .line 67
    invoke-static {p1, v2}, LJe/K;->s(I[B)LJe/J;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_1
    if-nez v3, :cond_6

    .line 72
    .line 73
    move-object v2, v1

    .line 74
    goto :goto_2

    .line 75
    :cond_6
    array-length v2, v3

    .line 76
    invoke-static {v2, v3}, LJe/K;->s(I[B)LJe/J;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :goto_2
    if-nez v4, :cond_7

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_7
    array-length v1, v4

    .line 84
    invoke-static {v1, v4}, LJe/K;->s(I[B)LJe/J;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :goto_3
    invoke-direct {p0, p1, v2, v1, v0}, Lze/E;-><init>(LJe/J;LJe/J;LJe/J;I)V

    .line 89
    .line 90
    .line 91
    return-object p0
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Lze/E;

    .line 2
    .line 3
    return-object p0
.end method
