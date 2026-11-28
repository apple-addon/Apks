.class public final Lcg/d;
.super Lbg/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f<",
        "Lig/d;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lbg/f$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbg/f$a<",
            "Lig/e;",
            "Lig/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcg/d$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcg/d$a;-><init>(Lcg/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final d()Lig/y$c;
    .locals 0

    .line 1
    sget-object p0, Lig/y$c;->SYMMETRIC:Lig/y$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/P;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/z;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1, p0}, Lig/d;->x(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/o;)Lig/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final f(Lcom/google/crypto/tink/shaded/protobuf/P;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    check-cast p1, Lig/d;

    .line 4
    .line 5
    invoke-virtual {p1}, Lig/d;->v()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Ljg/s;->c(I)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcg/e;

    .line 13
    .line 14
    const-class v2, Ljg/n;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    new-array v2, v0, [Lbg/f$b;

    .line 20
    .line 21
    aput-object v1, v2, p0

    .line 22
    .line 23
    new-instance v1, Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    move v3, p0

    .line 29
    :goto_0
    const-string v4, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 30
    .line 31
    if-ge v3, v0, :cond_1

    .line 32
    .line 33
    aget-object v5, v2, v3

    .line 34
    .line 35
    iget-object v6, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 36
    .line 37
    invoke-virtual {v1, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 42
    .line 43
    if-nez v6, :cond_0

    .line 44
    .line 45
    invoke-virtual {v1, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    add-int/2addr v3, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    new-instance p1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v7, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_1
    aget-object v2, v2, p0

    .line 66
    .line 67
    iget-object v2, v2, Lbg/f$b;->a:Ljava/lang/Class;

    .line 68
    .line 69
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Lig/d;->t()Lig/f;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lig/f;->w()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    invoke-static {v2}, Ljg/s;->c(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Lig/f;->u()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/h;->size()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-static {v2}, Ljg/s;->a(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Lig/f;->v()Lig/h;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Lig/h;->q()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    const/16 v3, 0xc

    .line 103
    .line 104
    if-lt v2, v3, :cond_4

    .line 105
    .line 106
    invoke-virtual {v1}, Lig/h;->q()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    const/16 v2, 0x10

    .line 111
    .line 112
    if-gt v1, v2, :cond_4

    .line 113
    .line 114
    new-instance v1, Lgg/c$a;

    .line 115
    .line 116
    const-class v3, Lbg/k;

    .line 117
    .line 118
    invoke-direct {v1, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 119
    .line 120
    .line 121
    new-array v0, v0, [Lbg/f$b;

    .line 122
    .line 123
    aput-object v1, v0, p0

    .line 124
    .line 125
    new-instance v1, Ljava/util/HashMap;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    aget-object v3, v0, p0

    .line 131
    .line 132
    iget-object v5, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 133
    .line 134
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    iget-object v6, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 139
    .line 140
    if-nez v5, :cond_3

    .line 141
    .line 142
    invoke-virtual {v1, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    aget-object p0, v0, p0

    .line 146
    .line 147
    iget-object p0, p0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 148
    .line 149
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Lig/d;->u()Lig/v;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Lig/v;->w()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-static {p1}, Ljg/s;->c(I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Lig/v;->u()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->size()I

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-lt p1, v2, :cond_2

    .line 172
    .line 173
    invoke-virtual {p0}, Lig/v;->v()Lig/x;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-static {p0}, Lgg/c;->g(Lig/x;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_2
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 182
    .line 183
    const-string p1, "key too short"

    .line 184
    .line 185
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw p0

    .line 189
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 190
    .line 191
    new-instance p1, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-static {v6, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw p0

    .line 204
    :cond_4
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 205
    .line 206
    const-string p1, "invalid IV size"

    .line 207
    .line 208
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw p0
.end method
