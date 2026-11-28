.class public final Lcg/c;
.super Lbg/f$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbg/f$b<",
        "Lbg/a;",
        "Lig/d;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;
    .locals 14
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
    new-instance v1, Ljg/k;

    .line 6
    .line 7
    new-instance v2, Lcg/e;

    .line 8
    .line 9
    const-class v3, Ljg/n;

    .line 10
    .line 11
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    new-array v4, v0, [Lbg/f$b;

    .line 15
    .line 16
    aput-object v2, v4, p0

    .line 17
    .line 18
    new-instance v2, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    array-length v5, v4

    .line 24
    move v6, p0

    .line 25
    :goto_0
    const-string v7, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 26
    .line 27
    if-ge v6, v5, :cond_1

    .line 28
    .line 29
    aget-object v8, v4, v6

    .line 30
    .line 31
    iget-object v9, v8, Lbg/f$b;->a:Ljava/lang/Class;

    .line 32
    .line 33
    invoke-virtual {v2, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    iget-object v10, v8, Lbg/f$b;->a:Ljava/lang/Class;

    .line 38
    .line 39
    if-nez v9, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2, v10, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    add-int/2addr v6, v0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    new-instance p1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {p1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v10, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    array-length v5, v4

    .line 62
    if-lez v5, :cond_2

    .line 63
    .line 64
    aget-object v4, v4, p0

    .line 65
    .line 66
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 67
    .line 68
    :cond_2
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p1}, Lig/d;->t()Lig/f;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lbg/f$b;

    .line 81
    .line 82
    const-string v5, " not supported."

    .line 83
    .line 84
    const-string v6, "Requested primitive class "

    .line 85
    .line 86
    if-eqz v2, :cond_7

    .line 87
    .line 88
    invoke-virtual {v2, v4}, Lbg/f$b;->a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Ljg/n;

    .line 93
    .line 94
    new-instance v3, Lgg/c$a;

    .line 95
    .line 96
    const-class v4, Lbg/k;

    .line 97
    .line 98
    invoke-direct {v3, v4}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 99
    .line 100
    .line 101
    new-array v8, v0, [Lbg/f$b;

    .line 102
    .line 103
    aput-object v3, v8, p0

    .line 104
    .line 105
    new-instance v3, Ljava/util/HashMap;

    .line 106
    .line 107
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 108
    .line 109
    .line 110
    array-length v9, v8

    .line 111
    move v10, p0

    .line 112
    :goto_1
    if-ge v10, v9, :cond_4

    .line 113
    .line 114
    aget-object v11, v8, v10

    .line 115
    .line 116
    iget-object v12, v11, Lbg/f$b;->a:Ljava/lang/Class;

    .line 117
    .line 118
    invoke-virtual {v3, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    iget-object v13, v11, Lbg/f$b;->a:Ljava/lang/Class;

    .line 123
    .line 124
    if-nez v12, :cond_3

    .line 125
    .line 126
    invoke-virtual {v3, v13, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    add-int/2addr v10, v0

    .line 130
    goto :goto_1

    .line 131
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 132
    .line 133
    new-instance p1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {p1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v13, p1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0

    .line 146
    :cond_4
    array-length v0, v8

    .line 147
    if-lez v0, :cond_5

    .line 148
    .line 149
    aget-object p0, v8, p0

    .line 150
    .line 151
    iget-object p0, p0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 152
    .line 153
    :cond_5
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p1}, Lig/d;->u()Lig/v;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    check-cast p0, Lbg/f$b;

    .line 166
    .line 167
    if-eqz p0, :cond_6

    .line 168
    .line 169
    invoke-virtual {p0, v0}, Lbg/f$b;->a(Lcom/google/crypto/tink/shaded/protobuf/P;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    check-cast p0, Lbg/k;

    .line 174
    .line 175
    invoke-virtual {p1}, Lig/d;->u()Lig/v;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Lig/v;->v()Lig/x;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p1}, Lig/x;->r()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    invoke-direct {v1, v2, p0, p1}, Ljg/k;-><init>(Ljg/n;Lbg/k;I)V

    .line 188
    .line 189
    .line 190
    return-object v1

    .line 191
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 192
    .line 193
    new-instance p1, Ljava/lang/StringBuilder;

    .line 194
    .line 195
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 217
    .line 218
    new-instance p1, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {p1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p0
.end method
