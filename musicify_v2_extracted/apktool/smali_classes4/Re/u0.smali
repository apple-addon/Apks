.class public final LRe/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/v0;Z)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, LRe/u0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/u0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LRe/u0;->a:I

    iput-object p1, p0, LRe/u0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, LRe/u0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRe/u0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/gms/internal/cast/f2;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/G2;->b(Lcom/google/android/gms/internal/cast/t2;)Lcom/google/android/gms/internal/cast/j3;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/google/android/gms/internal/cast/k3;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 27
    .line 28
    const/16 v2, 0xdf

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->c()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    iget-object p0, p0, LRe/u0;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, LRe/I1;

    .line 40
    .line 41
    iget-object p0, p0, LRe/I1;->T:LRe/t4;

    .line 42
    .line 43
    iget-object v0, p0, LRe/t4;->a:LRe/R0;

    .line 44
    .line 45
    iget-object v1, v0, LRe/R0;->k:LRe/O0;

    .line 46
    .line 47
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, LRe/O0;->g()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, LRe/t4;->b()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_1

    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_1
    invoke-virtual {p0}, LRe/t4;->c()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    iget-object v1, v0, LRe/R0;->M:LRe/I1;

    .line 66
    .line 67
    iget-object v2, v0, LRe/R0;->h:LRe/x0;

    .line 68
    .line 69
    const-wide/16 v3, 0x1

    .line 70
    .line 71
    const-string v5, "_cc"

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    if-eqz p0, :cond_2

    .line 75
    .line 76
    invoke-static {v2}, LRe/R0;->g(LRe/u1;)V

    .line 77
    .line 78
    .line 79
    iget-object p0, v2, LRe/x0;->Z:LRe/A0;

    .line 80
    .line 81
    invoke-virtual {p0, v6}, LRe/A0;->b(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    new-instance p0, Landroid/os/Bundle;

    .line 85
    .line 86
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v0, "source"

    .line 90
    .line 91
    const-string v6, "(not set)"

    .line 92
    .line 93
    invoke-virtual {p0, v0, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string v0, "medium"

    .line 97
    .line 98
    invoke-virtual {p0, v0, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "_cis"

    .line 102
    .line 103
    const-string v6, "intent"

    .line 104
    .line 105
    invoke-virtual {p0, v0, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v5, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 109
    .line 110
    .line 111
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 112
    .line 113
    .line 114
    const-string v0, "auto"

    .line 115
    .line 116
    const-string v3, "_cmpx"

    .line 117
    .line 118
    invoke-virtual {v1, v0, v3, p0}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_3

    .line 122
    .line 123
    :cond_2
    invoke-static {v2}, LRe/R0;->g(LRe/u1;)V

    .line 124
    .line 125
    .line 126
    iget-object p0, v2, LRe/x0;->Z:LRe/A0;

    .line 127
    .line 128
    invoke-virtual {p0}, LRe/A0;->a()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_3

    .line 137
    .line 138
    iget-object p0, v0, LRe/R0;->j:LRe/m0;

    .line 139
    .line 140
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 141
    .line 142
    .line 143
    const-string v0, "Cache still valid but referrer not found"

    .line 144
    .line 145
    iget-object p0, p0, LRe/m0;->g:LRe/o0;

    .line 146
    .line 147
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    invoke-static {v2}, LRe/R0;->g(LRe/u1;)V

    .line 152
    .line 153
    .line 154
    iget-object v0, v2, LRe/x0;->a0:LRe/y0;

    .line 155
    .line 156
    invoke-virtual {v0}, LRe/y0;->a()J

    .line 157
    .line 158
    .line 159
    move-result-wide v7

    .line 160
    const-wide/32 v9, 0x36ee80

    .line 161
    .line 162
    .line 163
    div-long/2addr v7, v9

    .line 164
    sub-long/2addr v7, v3

    .line 165
    mul-long/2addr v7, v9

    .line 166
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    new-instance v0, Landroid/os/Bundle;

    .line 171
    .line 172
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 173
    .line 174
    .line 175
    new-instance v3, Landroid/util/Pair;

    .line 176
    .line 177
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-direct {v3, v4, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v9

    .line 196
    if-eqz v9, :cond_4

    .line 197
    .line 198
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    check-cast v9, Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {p0, v9}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    invoke-virtual {v0, v9, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    goto :goto_0

    .line 212
    :cond_4
    iget-object p0, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p0, Landroid/os/Bundle;

    .line 215
    .line 216
    invoke-virtual {p0, v5, v7, v8}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 217
    .line 218
    .line 219
    iget-object p0, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 220
    .line 221
    if-nez p0, :cond_5

    .line 222
    .line 223
    const-string p0, "app"

    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_5
    check-cast p0, Ljava/lang/String;

    .line 227
    .line 228
    :goto_1
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 229
    .line 230
    .line 231
    iget-object v0, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v0, Landroid/os/Bundle;

    .line 234
    .line 235
    const-string v3, "_cmp"

    .line 236
    .line 237
    invoke-virtual {v1, p0, v3, v0}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 238
    .line 239
    .line 240
    :goto_2
    invoke-static {v2}, LRe/R0;->g(LRe/u1;)V

    .line 241
    .line 242
    .line 243
    iget-object p0, v2, LRe/x0;->Z:LRe/A0;

    .line 244
    .line 245
    invoke-virtual {p0, v6}, LRe/A0;->b(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :goto_3
    invoke-static {v2}, LRe/R0;->g(LRe/u1;)V

    .line 249
    .line 250
    .line 251
    iget-object p0, v2, LRe/x0;->a0:LRe/y0;

    .line 252
    .line 253
    const-wide/16 v0, 0x0

    .line 254
    .line 255
    invoke-virtual {p0, v0, v1}, LRe/y0;->b(J)V

    .line 256
    .line 257
    .line 258
    :goto_4
    return-void

    .line 259
    :pswitch_1
    iget-object p0, p0, LRe/u0;->b:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast p0, LRe/v0;

    .line 262
    .line 263
    iget-object p0, p0, LRe/v0;->a:LRe/c4;

    .line 264
    .line 265
    invoke-virtual {p0}, LRe/c4;->K()V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
