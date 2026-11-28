.class public final Lׅ/h2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/h2;->B:I

    iput-object p3, p0, Lׅ/h2;->X:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/h2;->x:Ljava/lang/Object;

    iput p1, p0, Lׅ/h2;->A:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Landroid/view/View;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/h2;->B:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/h2;->x:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/h2;->X:Ljava/lang/Object;

    iput p3, p0, Lׅ/h2;->A:I

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/cn;ILjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lׅ/h2;->B:I

    iput-object p1, p0, Lׅ/h2;->x:Ljava/lang/Object;

    iput p2, p0, Lׅ/h2;->A:I

    iput-object p3, p0, Lׅ/h2;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/qh2;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/nr0;

    .line 8
    .line 9
    iget v2, p0, Lׅ/h2;->A:I

    .line 10
    .line 11
    iget-object v3, v0, Lׅ/qh2;->x:Ljava/util/HashMap;

    .line 12
    .line 13
    monitor-enter v3

    .line 14
    :try_start_0
    invoke-virtual {v0, v1, v2}, Lׅ/qh2;->n0(Lׅ/nr0;I)V

    .line 15
    .line 16
    .line 17
    monitor-exit v3

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v0
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/h2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/dn2;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/vq2;

    .line 13
    .line 14
    iget v2, p0, Lׅ/h2;->A:I

    .line 15
    .line 16
    iget-object v3, v0, Lׅ/dn2;->x:Lׅ/oi2;

    .line 17
    .line 18
    if-nez v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    monitor-enter v3

    .line 22
    :try_start_0
    new-instance v4, Lׅ/b02;

    .line 23
    .line 24
    invoke-direct {v4}, Lׅ/b02;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lׅ/bu1;->А()Lׅ/bu1;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    new-instance v6, Lׅ/es2;

    .line 32
    .line 33
    iget-object v7, v3, Lׅ/oi2;->А:Lׅ/jd2;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v6, v5, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 39
    .line 40
    const/16 v6, 0x1195

    .line 41
    .line 42
    iput v6, v5, Lׅ/bu1;->B:I

    .line 43
    .line 44
    invoke-virtual {v5}, Lׅ/bu1;->B()Lׅ/bu1;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const/4 v6, 0x0

    .line 49
    invoke-virtual {v7, v6, v5}, Lׅ/v80;->А(ILׅ/bu1;)Lׅ/ew0;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    new-instance v6, Lׅ/ki2;

    .line 54
    .line 55
    invoke-direct {v6, v4}, Lׅ/ki2;-><init>(Lׅ/b02;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, v6}, Lׅ/ew0;->B(Lׅ/zy0;)V

    .line 59
    .line 60
    .line 61
    new-instance v6, Lׅ/ki2;

    .line 62
    .line 63
    invoke-direct {v6, v4}, Lׅ/ki2;-><init>(Lׅ/b02;)V

    .line 64
    .line 65
    .line 66
    sget-object v7, Lׅ/c02;->В:Lׅ/uk1;

    .line 67
    .line 68
    new-instance v8, Lׅ/so2;

    .line 69
    .line 70
    invoke-direct {v8, v7, v6}, Lׅ/so2;-><init>(Ljava/util/concurrent/Executor;Lׅ/sy0;)V

    .line 71
    .line 72
    .line 73
    iget-object v6, v5, Lׅ/ew0;->А:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v6, Lׅ/s52;

    .line 76
    .line 77
    invoke-virtual {v6, v8}, Lׅ/s52;->B(Lׅ/so2;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5}, Lׅ/ew0;->Р()V

    .line 81
    .line 82
    .line 83
    new-instance v5, Lׅ/ig2;

    .line 84
    .line 85
    const/4 v6, 0x1

    .line 86
    invoke-direct {v5, v6, v4}, Lׅ/ig2;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-wide v6, v3, Lׅ/oi2;->В:J

    .line 90
    .line 91
    const-wide/16 v8, 0x3e8

    .line 92
    .line 93
    mul-long v6, v6, v8

    .line 94
    .line 95
    iget-object v8, v3, Lׅ/oi2;->B:Lׅ/fd;

    .line 96
    .line 97
    invoke-virtual {v8, v5, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 98
    .line 99
    .line 100
    iget-object v4, v4, Lׅ/b02;->В:Lׅ/ew0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    .line 102
    monitor-exit v3

    .line 103
    new-instance v3, Lׅ/c7;

    .line 104
    .line 105
    const/16 v5, 0x8

    .line 106
    .line 107
    invoke-direct {v3, v2, v5, v0, v1}, Lׅ/c7;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4, v3}, Lׅ/ew0;->B(Lׅ/zy0;)V

    .line 111
    .line 112
    .line 113
    :goto_0
    return-void

    .line 114
    :catchall_0
    move-exception v0

    .line 115
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    throw v0

    .line 117
    :pswitch_0
    invoke-direct {p0}, Lׅ/h2;->В()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_1
    iget-object v0, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Lׅ/cn;

    .line 124
    .line 125
    iget v1, p0, Lׅ/h2;->A:I

    .line 126
    .line 127
    new-instance v2, Landroid/content/Intent;

    .line 128
    .line 129
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v3, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    const-string v3, "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"

    .line 139
    .line 140
    iget-object v4, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v4, Landroid/content/IntentSender$SendIntentException;

    .line 143
    .line 144
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    const/4 v3, 0x0

    .line 149
    invoke-virtual {v0, v1, v3, v2}, Lׅ/y2;->В(IILandroid/content/Intent;)Z

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_2
    iget-object v0, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v0, Lׅ/cn;

    .line 156
    .line 157
    iget v1, p0, Lׅ/h2;->A:I

    .line 158
    .line 159
    iget-object v2, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v2, Lׅ/q2;

    .line 162
    .line 163
    iget-object v2, v2, Lׅ/q2;->B:Ljava/lang/Object;

    .line 164
    .line 165
    iget-object v3, v0, Lׅ/y2;->В:Ljava/util/HashMap;

    .line 166
    .line 167
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Ljava/lang/String;

    .line 176
    .line 177
    if-nez v1, :cond_1

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_1
    iget-object v3, v0, Lׅ/y2;->х:Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    check-cast v3, Lׅ/w2;

    .line 187
    .line 188
    if-eqz v3, :cond_3

    .line 189
    .line 190
    iget-object v3, v3, Lׅ/w2;->В:Lׅ/p2;

    .line 191
    .line 192
    if-nez v3, :cond_2

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_2
    iget-object v0, v0, Lׅ/y2;->A:Ljava/util/ArrayList;

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_4

    .line 202
    .line 203
    invoke-interface {v3, v2}, Lׅ/p2;->onActivityResult(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_3
    :goto_1
    iget-object v3, v0, Lׅ/y2;->X:Landroid/os/Bundle;

    .line 208
    .line 209
    invoke-virtual {v3, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, v0, Lׅ/y2;->Х:Ljava/util/HashMap;

    .line 213
    .line 214
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    :cond_4
    :goto_2
    return-void

    .line 218
    :pswitch_3
    iget-object v0, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 221
    .line 222
    iget-object v1, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v1, Landroid/view/View;

    .line 225
    .line 226
    iget v2, p0, Lׅ/h2;->A:I

    .line 227
    .line 228
    invoke-virtual {v0, v1, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->e(Landroid/view/View;I)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :pswitch_4
    iget-object v0, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v0, Landroid/widget/TextView;

    .line 235
    .line 236
    iget-object v1, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v1, Landroid/graphics/Typeface;

    .line 239
    .line 240
    iget v2, p0, Lׅ/h2;->A:I

    .line 241
    .line 242
    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :pswitch_5
    iget-object v0, p0, Lׅ/h2;->X:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v0, [Ljava/lang/String;

    .line 249
    .line 250
    array-length v1, v0

    .line 251
    new-array v1, v1, [I

    .line 252
    .line 253
    iget-object v2, p0, Lׅ/h2;->x:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v2, Landroid/app/Activity;

    .line 256
    .line 257
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    array-length v5, v0

    .line 266
    const/4 v6, 0x0

    .line 267
    :goto_3
    if-ge v6, v5, :cond_5

    .line 268
    .line 269
    aget-object v7, v0, v6

    .line 270
    .line 271
    invoke-virtual {v3, v7, v4}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    aput v7, v1, v6

    .line 276
    .line 277
    add-int/lit8 v6, v6, 0x1

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_5
    check-cast v2, Lׅ/j2;

    .line 281
    .line 282
    iget v3, p0, Lׅ/h2;->A:I

    .line 283
    .line 284
    invoke-interface {v2, v3, v0, v1}, Lׅ/j2;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 285
    .line 286
    .line 287
    return-void

    .line 288
    nop

    .line 289
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
