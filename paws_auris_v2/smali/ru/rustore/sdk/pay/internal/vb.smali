.class public final Lru/rustore/sdk/pay/internal/vb;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lru/rustore/sdk/pay/internal/tb;)Lru/rustore/sdk/pay/internal/qb;
    .locals 11

    .line 1
    const-string v0, "dto"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/tb;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const-string v2, "Required value was null."

    .line 13
    .line 14
    const-string v3, "value"

    .line 15
    .line 16
    const-string v4, ""

    .line 17
    .line 18
    sparse-switch v1, :sswitch_data_0

    .line 19
    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :sswitch_0
    const-string v1, "SBP_BINDING"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_0
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/tb;->b:Lru/rustore/sdk/pay/internal/m3;

    .line 34
    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    new-instance v0, Lru/rustore/sdk/pay/internal/qb$h;

    .line 38
    .line 39
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/m3;->a:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance v2, Lru/rustore/sdk/pay/model/Url;

    .line 45
    .line 46
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/m3;->b:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Lru/rustore/sdk/pay/internal/vn;

    .line 52
    .line 53
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/m3;->f:Ljava/lang/String;

    .line 54
    .line 55
    if-nez v5, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move-object v4, v5

    .line 59
    :goto_0
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/internal/vn;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance v4, Lru/rustore/sdk/pay/model/Url;

    .line 63
    .line 64
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/m3;->d:Ljava/lang/String;

    .line 65
    .line 66
    invoke-direct {v4, p0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v0, v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/qb$h;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/internal/vn;Lru/rustore/sdk/pay/model/Url;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :sswitch_1
    const-string v1, "CARD_BINDING"

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_3

    .line 86
    .line 87
    goto/16 :goto_3

    .line 88
    .line 89
    :cond_3
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/tb;->b:Lru/rustore/sdk/pay/internal/m3;

    .line 90
    .line 91
    if-eqz p0, :cond_6

    .line 92
    .line 93
    new-instance v5, Lru/rustore/sdk/pay/internal/qb$e;

    .line 94
    .line 95
    iget-object v6, p0, Lru/rustore/sdk/pay/internal/m3;->a:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    new-instance v7, Lru/rustore/sdk/pay/model/Url;

    .line 101
    .line 102
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m3;->b:Ljava/lang/String;

    .line 103
    .line 104
    invoke-direct {v7, v0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m3;->c:Ljava/lang/String;

    .line 108
    .line 109
    if-nez v0, :cond_4

    .line 110
    .line 111
    move-object v8, v4

    .line 112
    goto :goto_1

    .line 113
    :cond_4
    move-object v8, v0

    .line 114
    :goto_1
    new-instance v9, Lru/rustore/sdk/pay/model/Url;

    .line 115
    .line 116
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m3;->d:Ljava/lang/String;

    .line 117
    .line 118
    invoke-direct {v9, v0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/m3;->e:Ljava/lang/String;

    .line 122
    .line 123
    if-nez p0, :cond_5

    .line 124
    .line 125
    move-object v10, v4

    .line 126
    goto :goto_2

    .line 127
    :cond_5
    move-object v10, p0

    .line 128
    :goto_2
    invoke-direct/range {v5 .. v10}, Lru/rustore/sdk/pay/internal/qb$e;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;Lru/rustore/sdk/pay/model/Url;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    return-object v5

    .line 132
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 133
    .line 134
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p0

    .line 138
    :sswitch_2
    const-string v1, "ERIP"

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_7

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_7
    sget-object p0, Lru/rustore/sdk/pay/internal/qb$a;->a:Lru/rustore/sdk/pay/internal/qb$a;

    .line 148
    .line 149
    return-object p0

    .line 150
    :sswitch_3
    const-string v1, "CARD"

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-nez v0, :cond_8

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_8
    sget-object p0, Lru/rustore/sdk/pay/internal/qb$c;->a:Lru/rustore/sdk/pay/internal/qb$c;

    .line 160
    .line 161
    return-object p0

    .line 162
    :sswitch_4
    const-string v1, "SBP"

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_9

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_9
    sget-object p0, Lru/rustore/sdk/pay/internal/qb$g;->a:Lru/rustore/sdk/pay/internal/qb$g;

    .line 172
    .line 173
    return-object p0

    .line 174
    :sswitch_5
    const-string v1, "SBER_PAY"

    .line 175
    .line 176
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_a

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_a
    sget-object p0, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    .line 184
    .line 185
    return-object p0

    .line 186
    :sswitch_6
    const-string v1, "MOBILE"

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-nez v0, :cond_b

    .line 193
    .line 194
    :goto_3
    new-instance v0, Lru/rustore/sdk/pay/internal/qb$i;

    .line 195
    .line 196
    iget-object p0, p0, Lru/rustore/sdk/pay/internal/tb;->a:Ljava/lang/String;

    .line 197
    .line 198
    invoke-direct {v0, p0}, Lru/rustore/sdk/pay/internal/qb$i;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    return-object v0

    .line 202
    :cond_b
    sget-object p0, Lru/rustore/sdk/pay/internal/qb$b;->a:Lru/rustore/sdk/pay/internal/qb$b;

    .line 203
    .line 204
    return-object p0

    .line 205
    :sswitch_data_0
    .sparse-switch
        -0x78227b5e -> :sswitch_6
        -0x3434defb -> :sswitch_5
        0x13fe1 -> :sswitch_4
        0x1f7310 -> :sswitch_3
        0x209a94 -> :sswitch_2
        0x242b4436 -> :sswitch_1
        0x475fb007 -> :sswitch_0
    .end sparse-switch
.end method
