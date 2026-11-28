.class public abstract Lce/p;
.super Lcom/google/android/gms/internal/cast/I;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_6

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p1, v1, :cond_4

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    if-eq p1, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-eq p1, v1, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x5

    .line 14
    if-eq p1, p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 19
    .line 20
    .line 21
    const p0, 0xbdfcb8

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 25
    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 33
    .line 34
    .line 35
    check-cast p0, Lce/V;

    .line 36
    .line 37
    iget-object p0, p0, Lce/V;->f:Lce/e;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lce/e;->p(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 43
    .line 44
    .line 45
    return v0

    .line 46
    :cond_2
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 51
    .line 52
    .line 53
    check-cast p0, Lce/V;

    .line 54
    .line 55
    iget-object p0, p0, Lce/V;->f:Lce/e;

    .line 56
    .line 57
    iget-object p2, p0, Lce/e;->i:Lbe/Q;

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    invoke-virtual {p2}, Lbe/Q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_3

    .line 66
    .line 67
    iget-object p0, p0, Lce/e;->i:Lbe/Q;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance v1, Lbe/F;

    .line 77
    .line 78
    invoke-direct {v1, p0, p1}, Lbe/F;-><init>(Lbe/Q;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iput-object v1, p2, Lle/p$a;->a:Lle/n;

    .line 82
    .line 83
    const/16 p1, 0x20d9

    .line 84
    .line 85
    iput p1, p2, Lle/p$a;->d:I

    .line 86
    .line 87
    invoke-virtual {p2}, Lle/p$a;->a()Lle/P;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 92
    .line 93
    .line 94
    :cond_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 95
    .line 96
    .line 97
    return v0

    .line 98
    :cond_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    sget-object v1, Lbe/h;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 103
    .line 104
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/cast/c0;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lbe/h;

    .line 109
    .line 110
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 111
    .line 112
    .line 113
    check-cast p0, Lce/V;

    .line 114
    .line 115
    iget-object p2, p0, Lce/V;->f:Lce/e;

    .line 116
    .line 117
    iget-object v2, p2, Lce/e;->i:Lbe/Q;

    .line 118
    .line 119
    if-eqz v2, :cond_5

    .line 120
    .line 121
    invoke-virtual {v2}, Lbe/Q;->j()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_5

    .line 126
    .line 127
    iget-object p2, p2, Lce/e;->i:Lbe/Q;

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    new-instance v3, Lbe/D;

    .line 137
    .line 138
    invoke-direct {v3, p2, p1, v1}, Lbe/D;-><init>(Lbe/Q;Ljava/lang/String;Lbe/h;)V

    .line 139
    .line 140
    .line 141
    iput-object v3, v2, Lle/p$a;->a:Lle/n;

    .line 142
    .line 143
    const/16 p1, 0x20d6

    .line 144
    .line 145
    iput p1, v2, Lle/p$a;->d:I

    .line 146
    .line 147
    invoke-virtual {v2}, Lle/p$a;->a()Lle/P;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p2, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    new-instance p2, LHi/K;

    .line 156
    .line 157
    const/4 v1, 0x1

    .line 158
    invoke-direct {p2, p0, v1}, LHi/K;-><init>(Ljava/lang/Object;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, p2}, LVe/F;->b(LVe/e;)V

    .line 162
    .line 163
    .line 164
    :cond_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 165
    .line 166
    .line 167
    return v0

    .line 168
    :cond_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {p2}, Lcom/google/android/gms/internal/cast/c0;->d(Landroid/os/Parcel;)V

    .line 177
    .line 178
    .line 179
    check-cast p0, Lce/V;

    .line 180
    .line 181
    iget-object p2, p0, Lce/V;->f:Lce/e;

    .line 182
    .line 183
    iget-object v2, p2, Lce/e;->i:Lbe/Q;

    .line 184
    .line 185
    if-eqz v2, :cond_7

    .line 186
    .line 187
    invoke-virtual {v2}, Lbe/Q;->j()Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_7

    .line 192
    .line 193
    iget-object p2, p2, Lce/e;->i:Lbe/Q;

    .line 194
    .line 195
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    new-instance v3, Lbe/E;

    .line 203
    .line 204
    invoke-direct {v3, p2, p1, v1}, Lbe/E;-><init>(Lbe/Q;Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    iput-object v3, v2, Lle/p$a;->a:Lle/n;

    .line 208
    .line 209
    const/16 p1, 0x20d7

    .line 210
    .line 211
    iput p1, v2, Lle/p$a;->d:I

    .line 212
    .line 213
    invoke-virtual {v2}, Lle/p$a;->a()Lle/P;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-virtual {p2, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    new-instance p2, LY5/e;

    .line 222
    .line 223
    invoke-direct {p2, p0}, LY5/e;-><init>(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, p2}, LVe/F;->b(LVe/e;)V

    .line 227
    .line 228
    .line 229
    :cond_7
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 230
    .line 231
    .line 232
    return v0
.end method
