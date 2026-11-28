.class public final LU5/S$b;
.super Landroidx/room/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU5/S;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/e<",
        "LU5/z;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p2, LU5/z;

    .line 2
    .line 3
    const-string p0, "statement"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "entity"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    iget-object v0, p2, LU5/z;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p2, LU5/z;->b:LM5/C$b;

    .line 20
    .line 21
    invoke-static {v1}, LU5/X;->i(LM5/C$b;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-long v1, v1

    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-interface {p1, v3, v1, v2}, Lo5/c;->y(IJ)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    iget-object v2, p2, LU5/z;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {p1, v1, v2}, Lo5/c;->J(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    iget-object v2, p2, LU5/z;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {p1, v1, v2}, Lo5/c;->J(ILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget-object v1, Landroidx/work/b;->b:Landroidx/work/b;

    .line 43
    .line 44
    iget-object v1, p2, LU5/z;->e:Landroidx/work/b;

    .line 45
    .line 46
    invoke-static {v1}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const/4 v2, 0x5

    .line 51
    invoke-interface {p1, v2, v1}, Lo5/c;->A(I[B)V

    .line 52
    .line 53
    .line 54
    iget-object v1, p2, LU5/z;->f:Landroidx/work/b;

    .line 55
    .line 56
    invoke-static {v1}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v2, 0x6

    .line 61
    invoke-interface {p1, v2, v1}, Lo5/c;->A(I[B)V

    .line 62
    .line 63
    .line 64
    const/4 v1, 0x7

    .line 65
    iget-wide v4, p2, LU5/z;->g:J

    .line 66
    .line 67
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 68
    .line 69
    .line 70
    const/16 v1, 0x8

    .line 71
    .line 72
    iget-wide v4, p2, LU5/z;->h:J

    .line 73
    .line 74
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 75
    .line 76
    .line 77
    const/16 v1, 0x9

    .line 78
    .line 79
    iget-wide v4, p2, LU5/z;->i:J

    .line 80
    .line 81
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 82
    .line 83
    .line 84
    iget v1, p2, LU5/z;->k:I

    .line 85
    .line 86
    int-to-long v1, v1

    .line 87
    const/16 v4, 0xa

    .line 88
    .line 89
    invoke-interface {p1, v4, v1, v2}, Lo5/c;->y(IJ)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p2, LU5/z;->l:LM5/a;

    .line 93
    .line 94
    const-string v2, "backoffPolicy"

    .line 95
    .line 96
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    sget-object v2, LU5/X$a;->b:[I

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    aget v1, v2, v1

    .line 106
    .line 107
    const/4 v2, 0x0

    .line 108
    if-eq v1, p0, :cond_1

    .line 109
    .line 110
    if-ne v1, v3, :cond_0

    .line 111
    .line 112
    move v1, p0

    .line 113
    goto :goto_0

    .line 114
    :cond_0
    new-instance p0, Lai/n;

    .line 115
    .line 116
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p0

    .line 120
    :cond_1
    move v1, v2

    .line 121
    :goto_0
    const/16 v4, 0xb

    .line 122
    .line 123
    int-to-long v5, v1

    .line 124
    invoke-interface {p1, v4, v5, v6}, Lo5/c;->y(IJ)V

    .line 125
    .line 126
    .line 127
    const/16 v1, 0xc

    .line 128
    .line 129
    iget-wide v4, p2, LU5/z;->m:J

    .line 130
    .line 131
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 132
    .line 133
    .line 134
    const/16 v1, 0xd

    .line 135
    .line 136
    iget-wide v4, p2, LU5/z;->n:J

    .line 137
    .line 138
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 139
    .line 140
    .line 141
    const/16 v1, 0xe

    .line 142
    .line 143
    iget-wide v4, p2, LU5/z;->o:J

    .line 144
    .line 145
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 146
    .line 147
    .line 148
    const/16 v1, 0xf

    .line 149
    .line 150
    iget-wide v4, p2, LU5/z;->p:J

    .line 151
    .line 152
    invoke-interface {p1, v1, v4, v5}, Lo5/c;->y(IJ)V

    .line 153
    .line 154
    .line 155
    iget-boolean v1, p2, LU5/z;->q:Z

    .line 156
    .line 157
    const/16 v4, 0x10

    .line 158
    .line 159
    int-to-long v5, v1

    .line 160
    invoke-interface {p1, v4, v5, v6}, Lo5/c;->y(IJ)V

    .line 161
    .line 162
    .line 163
    iget-object v1, p2, LU5/z;->r:LM5/A;

    .line 164
    .line 165
    const-string v4, "policy"

    .line 166
    .line 167
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    sget-object v4, LU5/X$a;->d:[I

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    aget v1, v4, v1

    .line 177
    .line 178
    if-eq v1, p0, :cond_3

    .line 179
    .line 180
    if-ne v1, v3, :cond_2

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_2
    new-instance p0, Lai/n;

    .line 184
    .line 185
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 186
    .line 187
    .line 188
    throw p0

    .line 189
    :cond_3
    move p0, v2

    .line 190
    :goto_1
    const/16 v1, 0x11

    .line 191
    .line 192
    int-to-long v2, p0

    .line 193
    invoke-interface {p1, v1, v2, v3}, Lo5/c;->y(IJ)V

    .line 194
    .line 195
    .line 196
    iget p0, p2, LU5/z;->s:I

    .line 197
    .line 198
    int-to-long v1, p0

    .line 199
    const/16 p0, 0x12

    .line 200
    .line 201
    invoke-interface {p1, p0, v1, v2}, Lo5/c;->y(IJ)V

    .line 202
    .line 203
    .line 204
    iget p0, p2, LU5/z;->t:I

    .line 205
    .line 206
    int-to-long v1, p0

    .line 207
    const/16 p0, 0x13

    .line 208
    .line 209
    invoke-interface {p1, p0, v1, v2}, Lo5/c;->y(IJ)V

    .line 210
    .line 211
    .line 212
    iget-wide v1, p2, LU5/z;->u:J

    .line 213
    .line 214
    const/16 p0, 0x14

    .line 215
    .line 216
    invoke-interface {p1, p0, v1, v2}, Lo5/c;->y(IJ)V

    .line 217
    .line 218
    .line 219
    iget p0, p2, LU5/z;->v:I

    .line 220
    .line 221
    int-to-long v1, p0

    .line 222
    const/16 p0, 0x15

    .line 223
    .line 224
    invoke-interface {p1, p0, v1, v2}, Lo5/c;->y(IJ)V

    .line 225
    .line 226
    .line 227
    iget p0, p2, LU5/z;->w:I

    .line 228
    .line 229
    int-to-long v1, p0

    .line 230
    const/16 p0, 0x16

    .line 231
    .line 232
    invoke-interface {p1, p0, v1, v2}, Lo5/c;->y(IJ)V

    .line 233
    .line 234
    .line 235
    iget-object p0, p2, LU5/z;->x:Ljava/lang/String;

    .line 236
    .line 237
    const/16 v1, 0x17

    .line 238
    .line 239
    if-nez p0, :cond_4

    .line 240
    .line 241
    invoke-interface {p1, v1}, Lo5/c;->B(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_4
    invoke-interface {p1, v1, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 246
    .line 247
    .line 248
    :goto_2
    iget-object p0, p2, LU5/z;->y:Ljava/lang/Boolean;

    .line 249
    .line 250
    if-eqz p0, :cond_5

    .line 251
    .line 252
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 253
    .line 254
    .line 255
    move-result p0

    .line 256
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    goto :goto_3

    .line 261
    :cond_5
    const/4 p0, 0x0

    .line 262
    :goto_3
    const/16 v1, 0x18

    .line 263
    .line 264
    if-nez p0, :cond_6

    .line 265
    .line 266
    invoke-interface {p1, v1}, Lo5/c;->B(I)V

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_6
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 271
    .line 272
    .line 273
    move-result p0

    .line 274
    int-to-long v2, p0

    .line 275
    invoke-interface {p1, v1, v2, v3}, Lo5/c;->y(IJ)V

    .line 276
    .line 277
    .line 278
    :goto_4
    iget-object p0, p2, LU5/z;->j:LM5/e;

    .line 279
    .line 280
    iget-object p2, p0, LM5/e;->a:LM5/s;

    .line 281
    .line 282
    invoke-static {p2}, LU5/X;->g(LM5/s;)I

    .line 283
    .line 284
    .line 285
    move-result p2

    .line 286
    const/16 v1, 0x19

    .line 287
    .line 288
    int-to-long v2, p2

    .line 289
    invoke-interface {p1, v1, v2, v3}, Lo5/c;->y(IJ)V

    .line 290
    .line 291
    .line 292
    iget-object p2, p0, LM5/e;->b:Landroidx/work/impl/utils/h;

    .line 293
    .line 294
    invoke-static {p2}, LU5/X;->b(Landroidx/work/impl/utils/h;)[B

    .line 295
    .line 296
    .line 297
    move-result-object p2

    .line 298
    const/16 v1, 0x1a

    .line 299
    .line 300
    invoke-interface {p1, v1, p2}, Lo5/c;->A(I[B)V

    .line 301
    .line 302
    .line 303
    iget-boolean p2, p0, LM5/e;->c:Z

    .line 304
    .line 305
    int-to-long v1, p2

    .line 306
    const/16 p2, 0x1b

    .line 307
    .line 308
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 309
    .line 310
    .line 311
    iget-boolean p2, p0, LM5/e;->d:Z

    .line 312
    .line 313
    int-to-long v1, p2

    .line 314
    const/16 p2, 0x1c

    .line 315
    .line 316
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 317
    .line 318
    .line 319
    iget-boolean p2, p0, LM5/e;->e:Z

    .line 320
    .line 321
    int-to-long v1, p2

    .line 322
    const/16 p2, 0x1d

    .line 323
    .line 324
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 325
    .line 326
    .line 327
    iget-boolean p2, p0, LM5/e;->f:Z

    .line 328
    .line 329
    int-to-long v1, p2

    .line 330
    const/16 p2, 0x1e

    .line 331
    .line 332
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 333
    .line 334
    .line 335
    const/16 p2, 0x1f

    .line 336
    .line 337
    iget-wide v1, p0, LM5/e;->g:J

    .line 338
    .line 339
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 340
    .line 341
    .line 342
    const/16 p2, 0x20

    .line 343
    .line 344
    iget-wide v1, p0, LM5/e;->h:J

    .line 345
    .line 346
    invoke-interface {p1, p2, v1, v2}, Lo5/c;->y(IJ)V

    .line 347
    .line 348
    .line 349
    iget-object p0, p0, LM5/e;->i:Ljava/util/Set;

    .line 350
    .line 351
    invoke-static {p0}, LU5/X;->h(Ljava/util/Set;)[B

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    const/16 p2, 0x21

    .line 356
    .line 357
    invoke-interface {p1, p2, p0}, Lo5/c;->A(I[B)V

    .line 358
    .line 359
    .line 360
    const/16 p0, 0x22

    .line 361
    .line 362
    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 363
    .line 364
    .line 365
    return-void
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?"

    .line 2
    .line 3
    return-object p0
.end method
