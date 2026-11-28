.class public final Lge/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 14

    .line 1
    invoke-static {p1}, Loe/b;->v(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-wide v5, v0

    .line 10
    move-wide v12, v5

    .line 11
    move-object v9, v2

    .line 12
    move-object v11, v9

    .line 13
    move v7, v3

    .line 14
    move v8, v7

    .line 15
    move v10, v8

    .line 16
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-ge v0, p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-char v1, v0

    .line 27
    packed-switch v1, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v0}, Loe/b;->u(Landroid/os/Parcel;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_0
    invoke-static {p1, v0}, Loe/b;->n(Landroid/os/Parcel;I)D

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    move-wide v12, v0

    .line 39
    goto :goto_0

    .line 40
    :pswitch_1
    sget-object v1, Lbe/y;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 41
    .line 42
    invoke-static {p1, v0, v1}, Loe/b;->f(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lbe/y;

    .line 47
    .line 48
    move-object v11, v0

    .line 49
    goto :goto_0

    .line 50
    :pswitch_2
    invoke-static {p1, v0}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    move v10, v0

    .line 55
    goto :goto_0

    .line 56
    :pswitch_3
    sget-object v1, Lbe/d;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 57
    .line 58
    invoke-static {p1, v0, v1}, Loe/b;->f(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lbe/d;

    .line 63
    .line 64
    move-object v9, v0

    .line 65
    goto :goto_0

    .line 66
    :pswitch_4
    invoke-static {p1, v0}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    move v8, v0

    .line 71
    goto :goto_0

    .line 72
    :pswitch_5
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    move v7, v0

    .line 77
    goto :goto_0

    .line 78
    :pswitch_6
    invoke-static {p1, v0}, Loe/b;->n(Landroid/os/Parcel;I)D

    .line 79
    .line 80
    .line 81
    move-result-wide v0

    .line 82
    move-wide v5, v0

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 85
    .line 86
    .line 87
    new-instance v4, Lge/f;

    .line 88
    .line 89
    invoke-direct/range {v4 .. v13}, Lge/f;-><init>(DZILbe/d;ILbe/y;D)V

    .line 90
    .line 91
    .line 92
    return-object v4

    .line 93
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    new-array p0, p1, [Lge/f;

    .line 2
    .line 3
    return-object p0
.end method
