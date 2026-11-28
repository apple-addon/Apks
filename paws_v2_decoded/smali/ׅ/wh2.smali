.class public final synthetic Lׅ/wh2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/zh2;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zh2;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wh2;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wh2;->A:Lׅ/zh2;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/wh2;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/wh2;->A:Lׅ/zh2;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance v0, Lׅ/xz1;

    .line 9
    .line 10
    const/16 v2, 0x10

    .line 11
    .line 12
    invoke-direct {v0, v2, v1}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v1, Lׅ/zh2;->Х:Lׅ/ao1;

    .line 16
    .line 17
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const-class v2, Lׅ/rj;

    .line 21
    .line 22
    invoke-virtual {v1, v0, v2}, Lׅ/ao1;->В(Lׅ/bo1;Ljava/lang/Class;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    sget-object v0, Lׅ/zh2;->X:Lׅ/zm0;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x1

    .line 34
    new-array v5, v4, [Ljava/lang/Object;

    .line 35
    .line 36
    aput-object v3, v5, v2

    .line 37
    .line 38
    iget-object v6, v0, Lׅ/zm0;->В:Ljava/lang/String;

    .line 39
    .line 40
    const-string v7, "transfer with type = %d has timed out"

    .line 41
    .line 42
    invoke-virtual {v0, v7, v5}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-static {v6, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    const/16 v5, 0x65

    .line 50
    .line 51
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const/4 v7, 0x2

    .line 56
    new-array v8, v7, [Ljava/lang/Object;

    .line 57
    .line 58
    aput-object v3, v8, v2

    .line 59
    .line 60
    aput-object v6, v8, v4

    .line 61
    .line 62
    const-string v3, "notify failed transfer with type = %d, reason = %d"

    .line 63
    .line 64
    invoke-virtual {v0, v3, v8}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, v1, Lׅ/zh2;->B:Ljava/util/Set;

    .line 68
    .line 69
    new-instance v3, Ljava/util/HashSet;

    .line 70
    .line 71
    invoke-direct {v3, v0}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_1

    .line 83
    .line 84
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, Lׅ/ip2;

    .line 89
    .line 90
    iget v6, v3, Lׅ/ip2;->В:I

    .line 91
    .line 92
    packed-switch v6, :pswitch_data_1

    .line 93
    .line 94
    .line 95
    new-instance v6, Lׅ/c7;

    .line 96
    .line 97
    const/16 v8, 0xb

    .line 98
    .line 99
    invoke-direct {v6, v8}, Lׅ/c7;-><init>(I)V

    .line 100
    .line 101
    .line 102
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    iput-object v8, v6, Lׅ/c7;->А:Ljava/lang/Object;

    .line 107
    .line 108
    iget-object v3, v3, Lׅ/ip2;->B:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Lׅ/mm;

    .line 111
    .line 112
    iget-object v8, v3, Lׅ/mm;->A:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v8, Lׅ/ie2;

    .line 115
    .line 116
    iget v8, v8, Lׅ/ie2;->X:I

    .line 117
    .line 118
    if-ne v8, v7, :cond_0

    .line 119
    .line 120
    const/4 v8, 0x1

    .line 121
    goto :goto_1

    .line 122
    :cond_0
    const/4 v8, 0x0

    .line 123
    :goto_1
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    iput-object v8, v6, Lׅ/c7;->A:Ljava/lang/Object;

    .line 128
    .line 129
    new-instance v8, Lׅ/bj2;

    .line 130
    .line 131
    invoke-direct {v8, v6}, Lׅ/bj2;-><init>(Lׅ/c7;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v3, v8}, Lׅ/mm;->x(Lׅ/mm;Lׅ/bj2;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :pswitch_1
    sget-object v6, Lׅ/np2;->y:Lׅ/zm0;

    .line 139
    .line 140
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    new-array v10, v7, [Ljava/lang/Object;

    .line 149
    .line 150
    aput-object v8, v10, v2

    .line 151
    .line 152
    aput-object v9, v10, v4

    .line 153
    .line 154
    const-string v8, "onTransferFailed with type = %d and reason = %d"

    .line 155
    .line 156
    invoke-virtual {v6, v8, v10}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object v3, v3, Lׅ/ip2;->B:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v3, Lׅ/np2;

    .line 162
    .line 163
    invoke-virtual {v3}, Lׅ/np2;->А()V

    .line 164
    .line 165
    .line 166
    iget-object v6, v3, Lׅ/np2;->А:Lׅ/wp2;

    .line 167
    .line 168
    iget-object v8, v3, Lׅ/np2;->X:Lׅ/qp2;

    .line 169
    .line 170
    invoke-virtual {v6, v8}, Lׅ/wp2;->B(Lׅ/qp2;)Lׅ/uq2;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    invoke-virtual {v6}, Lׅ/uq2;->A()Lׅ/oq2;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    invoke-static {v8}, Lׅ/oq2;->Н(Lׅ/oq2;)Lׅ/nq2;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    invoke-virtual {v8}, Lׅ/iv2;->А()V

    .line 183
    .line 184
    .line 185
    iget-object v9, v8, Lׅ/iv2;->A:Lׅ/jv2;

    .line 186
    .line 187
    check-cast v9, Lׅ/oq2;

    .line 188
    .line 189
    invoke-static {v9}, Lׅ/oq2;->С(Lׅ/oq2;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v8}, Lׅ/iv2;->А()V

    .line 193
    .line 194
    .line 195
    iget-object v9, v8, Lׅ/iv2;->A:Lׅ/jv2;

    .line 196
    .line 197
    check-cast v9, Lׅ/oq2;

    .line 198
    .line 199
    invoke-static {v9}, Lׅ/oq2;->C(Lׅ/oq2;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v8}, Lׅ/iv2;->В()Lׅ/jv2;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    check-cast v8, Lׅ/oq2;

    .line 207
    .line 208
    invoke-virtual {v6, v8}, Lׅ/uq2;->х(Lׅ/oq2;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v6}, Lׅ/iv2;->В()Lׅ/jv2;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lׅ/vq2;

    .line 216
    .line 217
    iget-object v3, v3, Lׅ/np2;->В:Lׅ/dn2;

    .line 218
    .line 219
    const/16 v8, 0xe8

    .line 220
    .line 221
    invoke-virtual {v3, v6, v8}, Lׅ/dn2;->В(Lׅ/vq2;I)V

    .line 222
    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :cond_1
    invoke-virtual {v1}, Lׅ/zh2;->В()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    nop

    .line 231
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method
