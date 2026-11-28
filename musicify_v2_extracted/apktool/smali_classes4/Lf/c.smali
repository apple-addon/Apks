.class public abstract LLf/c;
.super LMe/b;
.source "MusicApp"


# virtual methods
.method public final s(Landroid/os/Parcel;I)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p2, v1, :cond_1

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq p2, v2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    sget-object p2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    invoke-static {p1}, LMe/c;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-static {p1}, LMe/c;->b(Landroid/os/Parcel;)V

    .line 18
    .line 19
    .line 20
    check-cast p0, LKf/o;

    .line 21
    .line 22
    iget-object p1, p0, LKf/o;->h:LKf/p;

    .line 23
    .line 24
    iget-object p1, p1, LKf/p;->c:LMe/n;

    .line 25
    .line 26
    iget-object v0, p0, LKf/o;->g:LVe/l;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LMe/n;->c(LVe/l;)V

    .line 29
    .line 30
    .line 31
    const-string p1, "error.code"

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object p0, p0, LKf/o;->f:LMe/d;

    .line 46
    .line 47
    invoke-virtual {p0, p2}, LMe/d;->a([Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LKf/c;

    .line 51
    .line 52
    invoke-direct {p0, p1}, LKf/c;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    return v1

    .line 59
    :cond_1
    sget-object p2, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 60
    .line 61
    invoke-static {p1}, LMe/c;->a(Landroid/os/Parcel;)Landroid/os/Parcelable;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-static {p1}, LMe/c;->b(Landroid/os/Parcel;)V

    .line 68
    .line 69
    .line 70
    check-cast p0, LKf/o;

    .line 71
    .line 72
    iget-object p1, p0, LKf/o;->h:LKf/p;

    .line 73
    .line 74
    iget-object p1, p1, LKf/p;->c:LMe/n;

    .line 75
    .line 76
    iget-object v2, p0, LKf/o;->g:LVe/l;

    .line 77
    .line 78
    invoke-virtual {p1, v2}, LMe/n;->c(LVe/l;)V

    .line 79
    .line 80
    .line 81
    new-array p1, v0, [Ljava/lang/Object;

    .line 82
    .line 83
    iget-object p0, p0, LKf/o;->f:LMe/d;

    .line 84
    .line 85
    const-string v0, "onCompleteCheckAgeSignals"

    .line 86
    .line 87
    invoke-virtual {p0, v0, p1}, LMe/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const-string p0, "age.range.source"

    .line 91
    .line 92
    invoke-static {p0, p2}, LKf/g;->g(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    const-string p0, "age.range.lower"

    .line 97
    .line 98
    invoke-static {p0, p2}, LKf/g;->g(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    const-string p0, "age.range.upper"

    .line 103
    .line 104
    invoke-static {p0, p2}, LKf/g;->g(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    const-string p0, "significant.change.approval.date"

    .line 109
    .line 110
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    const/4 v0, 0x0

    .line 115
    if-eqz p1, :cond_2

    .line 116
    .line 117
    new-instance p1, Ljava/util/Date;

    .line 118
    .line 119
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 120
    .line 121
    .line 122
    move-result-wide v7

    .line 123
    invoke-direct {p1, v7, v8}, Ljava/util/Date;-><init>(J)V

    .line 124
    .line 125
    .line 126
    move-object v7, p1

    .line 127
    goto :goto_0

    .line 128
    :cond_2
    move-object v7, v0

    .line 129
    :goto_0
    const-string p0, "significant.change.status"

    .line 130
    .line 131
    invoke-static {p0, p2}, LKf/g;->g(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    const-string p0, "install.id"

    .line 136
    .line 137
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_3

    .line 142
    .line 143
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    :cond_3
    move-object v9, v0

    .line 148
    new-instance v3, LKf/s;

    .line 149
    .line 150
    invoke-direct/range {v3 .. v9}, LKf/s;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v3}, LVe/l;->d(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    return v1
.end method
