.class public final LB6/k;
.super LB6/f;
.source "MusicApp"


# instance fields
.field public a:J

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:J

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:I

.field public k:Z

.field public l:Z

.field public m:Ljava/lang/String;


# direct methods
.method public static a(Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;)LB6/k;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    new-instance v0, LB6/k;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_6

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->persistentID()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    iput-wide v1, v0, LB6/k;->a:J

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/16 v2, 0x322

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v3, 0x2

    .line 54
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const/16 v3, 0x323

    .line 62
    .line 63
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, v0, LB6/k;->b:Ljava/lang/String;

    .line 78
    .line 79
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const/16 v3, 0x190

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    iput-boolean v1, v0, LB6/k;->c:Z

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const/16 v3, 0x191

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    iput-boolean v1, v0, LB6/k;->d:Z

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    const/4 v3, 0x0

    .line 108
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 109
    .line 110
    .line 111
    move-result-wide v4

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const/4 v6, 0x4

    .line 117
    invoke-virtual {v1, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    iput-wide v6, v0, LB6/k;->e:J

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const/16 v6, 0x320

    .line 128
    .line 129
    invoke-virtual {v1, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    if-eqz v1, :cond_2

    .line 138
    .line 139
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    const/16 v6, 0x321

    .line 147
    .line 148
    invoke-virtual {v1, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    const-wide/16 v6, 0x0

    .line 153
    .line 154
    if-eqz v1, :cond_3

    .line 155
    .line 156
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    if-eqz v8, :cond_3

    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    invoke-virtual {v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 167
    .line 168
    .line 169
    move-result-wide v8

    .line 170
    cmp-long v8, v8, v6

    .line 171
    .line 172
    if-lez v8, :cond_3

    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    const/16 v8, 0x258

    .line 186
    .line 187
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    const/16 v8, 0x192

    .line 195
    .line 196
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    iput-boolean v1, v0, LB6/k;->f:Z

    .line 201
    .line 202
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const/16 v8, 0x193

    .line 207
    .line 208
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    iput-boolean v1, v0, LB6/k;->g:Z

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    const/16 v8, 0x194

    .line 219
    .line 220
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    iput-boolean v1, v0, LB6/k;->h:Z

    .line 225
    .line 226
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    const/16 v8, 0x195

    .line 231
    .line 232
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    const/16 v8, 0xc8

    .line 240
    .line 241
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    const/16 v8, 0x196

    .line 249
    .line 250
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->isShareable()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    iput-boolean v1, v0, LB6/k;->i:Z

    .line 262
    .line 263
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    const/16 v8, 0x259

    .line 268
    .line 269
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->downloadState()I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    invoke-static {v1}, LB6/f$a;->a(I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->likeState()I

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    iput v1, v0, LB6/k;->j:I

    .line 292
    .line 293
    cmp-long v1, v4, v6

    .line 294
    .line 295
    if-eqz v1, :cond_4

    .line 296
    .line 297
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    const/16 v4, 0x197

    .line 302
    .line 303
    invoke-virtual {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    if-nez v1, :cond_4

    .line 308
    .line 309
    goto :goto_0

    .line 310
    :cond_4
    move v2, v3

    .line 311
    :goto_0
    iput-boolean v2, v0, LB6/k;->k:Z

    .line 312
    .line 313
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    const/16 v2, 0x199

    .line 318
    .line 319
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    iput-boolean v1, v0, LB6/k;->l:Z

    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    const/16 v2, 0x25a

    .line 330
    .line 331
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    iput-object v1, v0, LB6/k;->m:Ljava/lang/String;

    .line 336
    .line 337
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    const/4 v2, 0x5

    .line 342
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get64BitNumericProperty(I)J

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    const/16 v2, 0x19a

    .line 350
    .line 351
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    const/16 v2, 0xc9

    .line 359
    .line 360
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 361
    .line 362
    .line 363
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    const/16 v2, 0xca

    .line 368
    .line 369
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->get32BitNumericProperty(I)I

    .line 370
    .line 371
    .line 372
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    const/16 v2, 0x325

    .line 377
    .line 378
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getDataProperty(I)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    if-eqz v1, :cond_5

    .line 383
    .line 384
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    if-eqz v2, :cond_5

    .line 389
    .line 390
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toString()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    const/16 v2, 0x25b

    .line 402
    .line 403
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    const/16 v2, 0x19c

    .line 411
    .line 412
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 413
    .line 414
    .line 415
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    const/16 v2, 0x25c

    .line 420
    .line 421
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    const/16 v2, 0x25d

    .line 429
    .line 430
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getStringProperty(I)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntitySRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;

    .line 434
    .line 435
    .line 436
    move-result-object p0

    .line 437
    const/16 v1, 0x19e

    .line 438
    .line 439
    invoke-virtual {p0, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;->getBooleanProperty(I)Z

    .line 440
    .line 441
    .line 442
    return-object v0

    .line 443
    :cond_6
    new-instance p0, LA6/b;

    .line 444
    .line 445
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 446
    .line 447
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 448
    .line 449
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 450
    .line 451
    .line 452
    const-string v1, "ERROR Invalid SVPlaylist"

    .line 453
    .line 454
    invoke-direct {p0, v1, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 455
    .line 456
    .line 457
    throw p0
.end method
