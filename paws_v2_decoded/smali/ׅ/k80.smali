.class public final Lׅ/k80;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/k80;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Lׅ/l80;C)V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/k80;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const/16 v1, 0x2a

    .line 9
    .line 10
    if-eq p2, v1, :cond_6

    .line 11
    .line 12
    const/16 v1, 0x2c

    .line 13
    .line 14
    if-eq p2, v1, :cond_5

    .line 15
    .line 16
    const/16 v1, 0x3f

    .line 17
    .line 18
    if-eq p2, v1, :cond_4

    .line 19
    .line 20
    const/16 v1, 0x7b

    .line 21
    .line 22
    if-eq p2, v1, :cond_3

    .line 23
    .line 24
    const/16 v1, 0x7d

    .line 25
    .line 26
    if-eq p2, v1, :cond_2

    .line 27
    .line 28
    const/16 v1, 0x5b

    .line 29
    .line 30
    if-eq p2, v1, :cond_1

    .line 31
    .line 32
    const/16 v0, 0x5c

    .line 33
    .line 34
    if-eq p2, v0, :cond_0

    .line 35
    .line 36
    invoke-static {p1, p2}, Lׅ/l80;->В(Lׅ/l80;C)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object p2, Lׅ/l80;->y:Lׅ/k80;

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Lׅ/l80;->A()V

    .line 50
    .line 51
    .line 52
    const-string p2, "&&["

    .line 53
    .line 54
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    sget-object p2, Lׅ/l80;->К:Lׅ/k80;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/16 p2, 0x29

    .line 64
    .line 65
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object p1, p1, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    const-string p2, "{ not allowed in subpattern group"

    .line 75
    .line 76
    invoke-static {p1, p2}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x0

    .line 80
    throw p1

    .line 81
    :cond_4
    invoke-virtual {p1}, Lׅ/l80;->A()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_5
    const/16 p1, 0x7c

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    sget-object p2, Lׅ/l80;->у:Lׅ/k80;

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 94
    .line 95
    .line 96
    :goto_0
    return-void

    .line 97
    :pswitch_0
    const/16 v0, 0x5d

    .line 98
    .line 99
    if-ne p2, v0, :cond_7

    .line 100
    .line 101
    iget-object p2, p1, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string v0, "]]"

    .line 104
    .line 105
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object p1, p1, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    invoke-virtual {p1, p2}, Lׅ/l80;->А(C)V

    .line 115
    .line 116
    .line 117
    :goto_1
    return-void

    .line 118
    :pswitch_1
    iget-object v0, p1, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const/16 v1, 0x5d

    .line 121
    .line 122
    if-eq p2, v1, :cond_a

    .line 123
    .line 124
    const/16 v1, 0x21

    .line 125
    .line 126
    if-ne p2, v1, :cond_8

    .line 127
    .line 128
    const/16 p2, 0x5e

    .line 129
    .line 130
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_8
    const/16 v1, 0x2d

    .line 135
    .line 136
    if-ne p2, v1, :cond_9

    .line 137
    .line 138
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_9
    invoke-virtual {p1, p2}, Lׅ/l80;->А(C)V

    .line 143
    .line 144
    .line 145
    :goto_2
    iget-object p2, p1, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 146
    .line 147
    invoke-virtual {p2}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    sget-object p2, Lׅ/l80;->K:Lׅ/k80;

    .line 151
    .line 152
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_a
    const-string p2, "Empty []"

    .line 157
    .line 158
    invoke-static {p1, p2}, Lׅ/l80;->B(Lׅ/l80;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const/4 p1, 0x0

    .line 162
    throw p1

    .line 163
    :pswitch_2
    iget-object v0, p1, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 164
    .line 165
    iget-object v1, p1, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 166
    .line 167
    const/16 v2, 0x2a

    .line 168
    .line 169
    if-ne p2, v2, :cond_b

    .line 170
    .line 171
    const-string p1, ".*"

    .line 172
    .line 173
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_b
    invoke-virtual {p1}, Lׅ/l80;->A()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    check-cast v0, Lׅ/k80;

    .line 194
    .line 195
    invoke-virtual {v0, p1, p2}, Lׅ/k80;->B(Lׅ/l80;C)V

    .line 196
    .line 197
    .line 198
    :goto_3
    return-void

    .line 199
    :pswitch_3
    invoke-static {p1, p2}, Lׅ/l80;->В(Lׅ/l80;C)V

    .line 200
    .line 201
    .line 202
    iget-object p1, p1, Lׅ/l80;->х:Ljava/util/ArrayDeque;

    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :pswitch_4
    iget-object v0, p1, Lׅ/l80;->A:Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const/16 v1, 0x2a

    .line 211
    .line 212
    if-eq p2, v1, :cond_10

    .line 213
    .line 214
    const/16 v1, 0x3f

    .line 215
    .line 216
    if-eq p2, v1, :cond_f

    .line 217
    .line 218
    const/16 v1, 0x7b

    .line 219
    .line 220
    if-eq p2, v1, :cond_e

    .line 221
    .line 222
    const/16 v1, 0x5b

    .line 223
    .line 224
    if-eq p2, v1, :cond_d

    .line 225
    .line 226
    const/16 v0, 0x5c

    .line 227
    .line 228
    if-eq p2, v0, :cond_c

    .line 229
    .line 230
    invoke-static {p1, p2}, Lׅ/l80;->В(Lׅ/l80;C)V

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_c
    sget-object p2, Lׅ/l80;->y:Lׅ/k80;

    .line 235
    .line 236
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 237
    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_d
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1}, Lׅ/l80;->A()V

    .line 244
    .line 245
    .line 246
    const-string p2, "&&["

    .line 247
    .line 248
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    sget-object p2, Lׅ/l80;->К:Lׅ/k80;

    .line 252
    .line 253
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 254
    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_e
    const/16 p2, 0x28

    .line 258
    .line 259
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    sget-object p2, Lׅ/l80;->Н:Lׅ/k80;

    .line 263
    .line 264
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_f
    invoke-virtual {p1}, Lׅ/l80;->A()V

    .line 269
    .line 270
    .line 271
    goto :goto_4

    .line 272
    :cond_10
    sget-object p2, Lׅ/l80;->у:Lׅ/k80;

    .line 273
    .line 274
    invoke-virtual {p1, p2}, Lׅ/l80;->х(Lׅ/k80;)V

    .line 275
    .line 276
    .line 277
    :goto_4
    return-void

    .line 278
    nop

    .line 279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/k80;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "CURLY_BRACE"

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    const-string v0, "BRACKET"

    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_1
    const-string v0, "BRACKET_FIRST_CHAR"

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_2
    const-string v0, "STAR"

    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_3
    const-string v0, "ESCAPE"

    .line 19
    .line 20
    return-object v0

    .line 21
    :pswitch_4
    const-string v0, "NORMAL"

    .line 22
    .line 23
    return-object v0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final В(Lׅ/l80;)V
    .locals 0

    .line 1
    return-void
.end method
