.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UpdateLibraryOperationCallback"


# instance fields
.field private initalLoadUpdateLibraryStepsEventHandler:LG6/c;

.field private final updateLibraryEventHandler:LG6/k;


# direct methods
.method public constructor <init>(LG6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->updateLibraryEventHandler:LG6/k;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->allocate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static LOG(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;)V
    .locals 7
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->updateLibraryEventHandler:LG6/k;

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v1, "call() libraryEventType: "

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->eventType()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->LOG(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->eventType()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x1

    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    if-eq v0, v1, :cond_2

    .line 37
    .line 38
    const/4 v1, 0x3

    .line 39
    if-eq v0, v1, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x4

    .line 42
    if-eq v0, v1, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x5

    .line 45
    if-eq v0, v1, :cond_2

    .line 46
    .line 47
    const/16 v1, 0x1e

    .line 48
    .line 49
    if-eq v0, v1, :cond_1

    .line 50
    .line 51
    const/16 v1, 0x1f

    .line 52
    .line 53
    if-eq v0, v1, :cond_1

    .line 54
    .line 55
    const/16 v1, 0x32

    .line 56
    .line 57
    if-eq v0, v1, :cond_1

    .line 58
    .line 59
    const/16 v1, 0x33

    .line 60
    .line 61
    if-eq v0, v1, :cond_1

    .line 62
    .line 63
    const/16 v1, 0x65

    .line 64
    .line 65
    if-eq v0, v1, :cond_0

    .line 66
    .line 67
    packed-switch v0, :pswitch_data_0

    .line 68
    .line 69
    .line 70
    packed-switch v0, :pswitch_data_1

    .line 71
    .line 72
    .line 73
    packed-switch v0, :pswitch_data_2

    .line 74
    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :pswitch_0
    new-instance v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 80
    .line 81
    new-instance v2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->error()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    invoke-direct {v2, v3}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    iput v0, v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 98
    .line 99
    iput-object v2, v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 100
    .line 101
    new-instance v0, Lcom/apple/android/medialibrary/results/h;

    .line 102
    .line 103
    sget-object v2, Lcom/apple/android/medialibrary/results/h$a;->NoReason:Lcom/apple/android/medialibrary/results/h$a;

    .line 104
    .line 105
    invoke-direct {v0, v2}, Lcom/apple/android/medialibrary/results/h;-><init>(Lcom/apple/android/medialibrary/results/h$a;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->c:Lcom/apple/android/medialibrary/results/h;

    .line 109
    .line 110
    :goto_0
    move-object v0, v1

    .line 111
    goto :goto_2

    .line 112
    :pswitch_1
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;->castToImportProgressEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;)Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    new-instance v2, Ly6/c;

    .line 117
    .line 118
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;->imported()J

    .line 119
    .line 120
    .line 121
    move-result-wide v3

    .line 122
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;->total()J

    .line 123
    .line 124
    .line 125
    move-result-wide v5

    .line 126
    invoke-direct {v2, v0}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 127
    .line 128
    .line 129
    iput-wide v3, v2, Ly6/c;->d:J

    .line 130
    .line 131
    iput-wide v5, v2, Ly6/c;->e:J

    .line 132
    .line 133
    :goto_1
    move-object v0, v2

    .line 134
    goto :goto_2

    .line 135
    :pswitch_2
    new-instance v1, Ly6/b;

    .line 136
    .line 137
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDownloadProgressEvent;->castToDownloadingEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;)Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDownloadProgressEvent;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDownloadProgressEvent;->downloadProgress()D

    .line 142
    .line 143
    .line 144
    move-result-wide v2

    .line 145
    invoke-direct {v1, v0, v2, v3}, Ly6/b;-><init>(ID)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_0
    invoke-static {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;->castToDeorphaningEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;)Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    new-instance v2, Ly6/a;

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;->getNumOfDeletedFiles()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;->getNumOfRepairedFiles()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;->getNumOfNonOrphanFiles()I

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryDeorphaningEvent;->getNumOfItemsWithNoAsset()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    invoke-direct {v2, v1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 172
    .line 173
    .line 174
    iput v3, v2, Ly6/a;->e:I

    .line 175
    .line 176
    iput v4, v2, Ly6/a;->f:I

    .line 177
    .line 178
    iput v5, v2, Ly6/a;->g:I

    .line 179
    .line 180
    iput v0, v2, Ly6/a;->d:I

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->failedReason()I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    invoke-static {v1}, Lcom/apple/android/medialibrary/results/h$a;->a(I)Lcom/apple/android/medialibrary/results/h$a;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    new-instance v2, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 195
    .line 196
    new-instance v3, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->error()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    invoke-direct {v3, v4}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 207
    .line 208
    .line 209
    new-instance v4, Lcom/apple/android/medialibrary/results/h;

    .line 210
    .line 211
    invoke-direct {v4, v1}, Lcom/apple/android/medialibrary/results/h;-><init>(Lcom/apple/android/medialibrary/results/h$a;)V

    .line 212
    .line 213
    .line 214
    invoke-direct {v2, v0, v3, v4}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(ILcom/apple/android/medialibrary/results/SVMediaError;Lcom/apple/android/medialibrary/results/h;)V

    .line 215
    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_2
    new-instance v1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 219
    .line 220
    invoke-direct {v1, v0}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;-><init>(I)V

    .line 221
    .line 222
    .line 223
    goto :goto_0

    .line 224
    :goto_2
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->shouldReportEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    if-eqz v1, :cond_3

    .line 229
    .line 230
    iget-object v1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->updateLibraryEventHandler:LG6/k;

    .line 231
    .line 232
    invoke-interface {v1, v0}, LG6/k;->b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->eventType()I

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    packed-switch v0, :pswitch_data_3

    .line 240
    .line 241
    .line 242
    goto :goto_4

    .line 243
    :pswitch_3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->endingVersion()I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->eventType()I

    .line 248
    .line 249
    .line 250
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->initalLoadUpdateLibraryStepsEventHandler:LG6/c;

    .line 251
    .line 252
    if-eqz p0, :cond_3

    .line 253
    .line 254
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;->eventType()I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    check-cast p0, LG8/t;

    .line 259
    .line 260
    iget-object p0, p0, LG8/t;->b:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast p0, LI6/u;

    .line 263
    .line 264
    iget-object p0, p0, LI6/u;->f:Landroid/content/Context;

    .line 265
    .line 266
    invoke-static {p0}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    invoke-virtual {p0}, LL6/a;->a()LB6/h;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    packed-switch p1, :pswitch_data_4

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :pswitch_4
    iput v0, v1, LB6/h;->d:I

    .line 279
    .line 280
    goto :goto_3

    .line 281
    :pswitch_5
    iput v0, v1, LB6/h;->c:I

    .line 282
    .line 283
    goto :goto_3

    .line 284
    :pswitch_6
    iput v0, v1, LB6/h;->b:I

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :pswitch_7
    iput v0, v1, LB6/h;->a:I

    .line 288
    .line 289
    :goto_3
    invoke-virtual {p0, v1}, LL6/a;->b(LB6/h;)V

    .line 290
    .line 291
    .line 292
    :cond_3
    :goto_4
    return-void

    .line 293
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    :pswitch_data_1
    .packed-switch 0x13
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    :pswitch_data_2
    .packed-switch 0x3c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    :pswitch_data_3
    .packed-switch 0x3c
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    :pswitch_data_4
    .packed-switch 0x3c
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch
.end method

.method public setInitialLibraryRevisionStepsStatus(LG6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateLibraryOperationCallback;->initalLoadUpdateLibraryStepsEventHandler:LG6/c;

    .line 2
    .line 3
    return-void
.end method

.method public shouldReportEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)Z
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceInvalidLocalRevisionNumber:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0
.end method
