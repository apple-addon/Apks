.class public final Lbe/G;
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
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    move v10, v0

    .line 10
    move v12, v10

    .line 11
    move v13, v12

    .line 12
    move-object v7, v1

    .line 13
    move-object v11, v7

    .line 14
    move-wide v5, v2

    .line 15
    move-wide v8, v5

    .line 16
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-ge v0, p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    int-to-char v2, v0

    .line 27
    packed-switch v2, :pswitch_data_0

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
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    move v13, v0

    .line 39
    goto :goto_0

    .line 40
    :pswitch_1
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    move v12, v0

    .line 45
    goto :goto_0

    .line 46
    :pswitch_2
    invoke-static {p1, v0}, Loe/b;->t(Landroid/os/Parcel;I)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v0, :cond_0

    .line 55
    .line 56
    move-object v11, v1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArray()[Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    add-int/2addr v2, v0

    .line 63
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 64
    .line 65
    .line 66
    move-object v11, v3

    .line 67
    goto :goto_0

    .line 68
    :pswitch_3
    invoke-static {p1, v0}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    move v10, v0

    .line 73
    goto :goto_0

    .line 74
    :pswitch_4
    invoke-static {p1, v0}, Loe/b;->s(Landroid/os/Parcel;I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    move-wide v8, v2

    .line 79
    goto :goto_0

    .line 80
    :pswitch_5
    invoke-static {p1, v0}, Loe/b;->g(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    goto :goto_0

    .line 85
    :pswitch_6
    invoke-static {p1, v0}, Loe/b;->s(Landroid/os/Parcel;I)J

    .line 86
    .line 87
    .line 88
    move-result-wide v2

    .line 89
    move-wide v5, v2

    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 92
    .line 93
    .line 94
    new-instance v4, Lbe/b;

    .line 95
    .line 96
    invoke-direct/range {v4 .. v13}, Lbe/b;-><init>(JLjava/lang/String;JZ[Ljava/lang/String;ZZ)V

    .line 97
    .line 98
    .line 99
    return-object v4

    .line 100
    nop

    .line 101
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
    new-array p0, p1, [Lbe/b;

    .line 2
    .line 3
    return-object p0
.end method
