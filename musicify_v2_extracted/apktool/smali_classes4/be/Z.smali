.class public final Lbe/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 13

    .line 1
    invoke-static {p1}, Loe/b;->v(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    move-wide v4, v1

    .line 10
    move-object v6, v3

    .line 11
    move-object v7, v6

    .line 12
    move-object v8, v7

    .line 13
    move-object v9, v8

    .line 14
    move-object v10, v9

    .line 15
    move v1, v0

    .line 16
    move v2, v1

    .line 17
    move v3, v2

    .line 18
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 19
    .line 20
    .line 21
    move-result v11

    .line 22
    if-ge v11, p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 25
    .line 26
    .line 27
    move-result v11

    .line 28
    int-to-char v12, v11

    .line 29
    packed-switch v12, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v11}, Loe/b;->u(Landroid/os/Parcel;I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :pswitch_0
    invoke-static {p1, v11}, Loe/b;->l(Landroid/os/Parcel;I)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    goto :goto_0

    .line 41
    :pswitch_1
    invoke-static {p1, v11}, Loe/b;->s(Landroid/os/Parcel;I)J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    goto :goto_0

    .line 46
    :pswitch_2
    invoke-static {p1, v11}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    goto :goto_0

    .line 51
    :pswitch_3
    sget-object v10, Lbe/n;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 52
    .line 53
    invoke-static {p1, v11, v10}, Loe/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    goto :goto_0

    .line 58
    :pswitch_4
    invoke-static {p1, v11}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_0

    .line 63
    :pswitch_5
    sget-object v9, Lbe/l;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 64
    .line 65
    invoke-static {p1, v11, v9}, Loe/b;->f(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Lbe/l;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :pswitch_6
    invoke-static {p1, v11}, Loe/b;->g(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    goto :goto_0

    .line 77
    :pswitch_7
    invoke-static {p1, v11}, Loe/b;->q(Landroid/os/Parcel;I)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    goto :goto_0

    .line 82
    :pswitch_8
    invoke-static {p1, v11}, Loe/b;->g(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    goto :goto_0

    .line 87
    :pswitch_9
    invoke-static {p1, v11}, Loe/b;->g(Landroid/os/Parcel;I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    goto :goto_0

    .line 92
    :cond_0
    invoke-static {p1, p0}, Loe/b;->k(Landroid/os/Parcel;I)V

    .line 93
    .line 94
    .line 95
    new-instance p0, Lbe/m;

    .line 96
    .line 97
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v6, p0, Lbe/m;->a:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v7, p0, Lbe/m;->b:Ljava/lang/String;

    .line 103
    .line 104
    iput v0, p0, Lbe/m;->c:I

    .line 105
    .line 106
    iput-object v8, p0, Lbe/m;->d:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v9, p0, Lbe/m;->e:Lbe/l;

    .line 109
    .line 110
    iput v1, p0, Lbe/m;->f:I

    .line 111
    .line 112
    iput-object v10, p0, Lbe/m;->g:Ljava/util/ArrayList;

    .line 113
    .line 114
    iput v2, p0, Lbe/m;->h:I

    .line 115
    .line 116
    iput-wide v4, p0, Lbe/m;->j:J

    .line 117
    .line 118
    iput-boolean v3, p0, Lbe/m;->k:Z

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_9
        :pswitch_8
        :pswitch_7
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
    new-array p0, p1, [Lbe/m;

    .line 2
    .line 3
    return-object p0
.end method
