.class public final Lׅ/zl1;
.super Ljava/lang/Thread;
.source "_"


# instance fields
.field public final A:Ljava/util/concurrent/ArrayBlockingQueue;

.field public final B:Landroid/database/sqlite/SQLiteDatabase;

.field public H:Ljava/util/HashSet;

.field public final K:Lׅ/y30;

.field public volatile P:Ljava/lang/Exception;

.field public final X:Lׅ/lj0;

.field public volatile p:Z

.field public final x:Ljava/lang/String;

.field public final y:Lcom/maxmpz/audioplayer/scanner/TagReader;

.field public Р:I

.field public final р:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Landroid/content/Context;ILׅ/bf1;Landroid/database/sqlite/SQLiteDatabase;Ljava/util/concurrent/ArrayBlockingQueue;Lׅ/uj;Lׅ/lj0;J)V
    .locals 7

    .line 1
    const-string v0, "Lib.ScanWorker"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object p4, p0, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/zl1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/zl1;->X:Lׅ/lj0;

    .line 15
    .line 16
    invoke-static {p2, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iput-object p2, p0, Lׅ/zl1;->x:Ljava/lang/String;

    .line 21
    .line 22
    new-instance p2, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    invoke-direct {p2, p5}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 32
    .line 33
    new-instance v0, Lׅ/y30;

    .line 34
    .line 35
    move-object v3, p1

    .line 36
    move-object v6, p3

    .line 37
    move-object v4, p4

    .line 38
    move-object v5, p6

    .line 39
    move-wide v1, p8

    .line 40
    invoke-direct/range {v0 .. v6}, Lׅ/y30;-><init>(JLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/uj;Lׅ/bf1;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lׅ/zl1;->K:Lׅ/y30;

    .line 44
    .line 45
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lׅ/zl1;->р:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 51
    .line 52
    return-void
.end method


# virtual methods
.method public final B(JLjava/lang/String;ILjava/lang/String;II)V
    .locals 29

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move/from16 v2, p6

    move/from16 v3, p7

    .line 1
    iget-object v4, v1, Lׅ/zl1;->H:Ljava/util/HashSet;

    if-eqz v4, :cond_0

    .line 2
    invoke-static {v0}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 3
    invoke-static {v0}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const-wide/16 v7, 0x0

    move/from16 v11, p4

    const/4 v4, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    goto/16 :goto_2

    .line 4
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v7

    .line 5
    iget-object v9, v1, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    const/16 v10, 0x112f

    move/from16 v11, p4

    invoke-virtual {v9, v0, v11, v10}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    move-result v9

    if-ltz v9, :cond_1

    const/4 v10, 0x1

    goto :goto_0

    :cond_1
    const/4 v10, 0x0

    .line 6
    :goto_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v12

    sub-long v7, v12, v7

    if-gez v9, :cond_4

    const/16 v12, -0x2710

    if-ne v9, v12, :cond_3

    if-nez v4, :cond_2

    .line 7
    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 8
    iput-object v4, v1, Lׅ/zl1;->H:Ljava/util/HashSet;

    .line 9
    :cond_2
    invoke-static {v0}, Lׅ/vp0;->q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 10
    iget-object v4, v1, Lׅ/zl1;->x:Ljava/lang/String;

    invoke-static {v0}, Lׅ/fk1;->К(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 11
    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "processFile provider="

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " is not supporting metadata, ignoring starting from path="

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 12
    invoke-static {v4, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 13
    :cond_3
    iget-object v4, v1, Lׅ/zl1;->x:Ljava/lang/String;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "failed to scan="

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, " res="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v4, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    const/4 v4, 0x0

    const/4 v9, 0x0

    goto :goto_2

    .line 14
    :cond_4
    sget-object v4, Lׅ/p20;->W0:Lׅ/mt1;

    .line 15
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    if-eqz v4, :cond_5

    .line 16
    iget-object v4, v1, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    iget-object v4, v4, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    iget-boolean v4, v4, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasVideo:Z

    if-eqz v4, :cond_5

    const/4 v4, 0x1

    goto :goto_2

    :cond_5
    const/4 v4, 0x0

    .line 17
    :goto_2
    invoke-virtual {v1}, Lׅ/zl1;->В()Z

    move-result v12

    if-eqz v12, :cond_6

    goto/16 :goto_12

    .line 18
    :cond_6
    iget-object v12, v1, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    iget-object v12, v12, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    iget-object v12, v12, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->cueSheet:Ljava/lang/String;

    const/4 v13, 0x0

    if-eqz v10, :cond_9

    if-nez v4, :cond_9

    if-nez v12, :cond_7

    goto :goto_3

    .line 19
    :cond_7
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_8

    goto :goto_3

    :cond_8
    const/high16 v14, 0x40000

    if-le v10, v14, :cond_a

    .line 20
    iget-object v12, v1, Lׅ/zl1;->x:Ljava/lang/String;

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "embedded CUE is too large path="

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " chars="

    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    :goto_3
    move-object v12, v13

    .line 21
    :cond_a
    invoke-virtual {v1}, Lׅ/zl1;->В()Z

    move-result v0

    if-eqz v0, :cond_b

    goto/16 :goto_12

    .line 22
    :cond_b
    iget-object v0, v1, Lׅ/zl1;->K:Lׅ/y30;

    .line 23
    iget-object v10, v1, Lׅ/zl1;->y:Lcom/maxmpz/audioplayer/scanner/TagReader;

    iget-object v10, v10, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 24
    iget-object v14, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->cueSheet:Ljava/lang/String;

    if-eqz v9, :cond_d

    if-eqz v14, :cond_c

    .line 25
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    if-nez v14, :cond_d

    :cond_c
    const/4 v14, 0x0

    goto :goto_4

    :cond_d
    const/4 v14, 0x1

    .line 26
    :goto_4
    iget-object v15, v0, Lׅ/y30;->B:Lׅ/bf1;

    .line 27
    iget-object v5, v0, Lׅ/y30;->y:Lׅ/c7;

    invoke-virtual {v5}, Lׅ/c7;->X()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;

    if-nez v5, :cond_e

    move-wide/from16 v17, v7

    goto/16 :goto_11

    :cond_e
    move-wide/from16 v17, v7

    move-wide/from16 v6, p1

    .line 28
    iput-wide v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->В:J

    .line 29
    iput-boolean v4, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->O:Z

    .line 30
    iput-object v12, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->К:Ljava/lang/String;

    .line 31
    iput-boolean v14, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->K:Z

    if-eqz v9, :cond_10

    if-nez v4, :cond_10

    .line 32
    sget-object v6, Lׅ/z30;->Р:Lׅ/es2;

    iget v7, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-ltz v7, :cond_f

    const/16 v6, 0x20

    if-ge v7, v6, :cond_f

    iget v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    move v11, v6

    :cond_f
    move/from16 v23, v11

    goto :goto_5

    :cond_10
    const/4 v6, -0x1

    move/from16 v23, v11

    const/4 v11, -0x1

    .line 33
    :goto_5
    iput v11, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->B:I

    and-int/lit8 v6, v9, 0x1

    const/16 v7, 0x2710

    if-eqz v6, :cond_19

    if-nez v4, :cond_19

    .line 34
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->А:Ljava/lang/String;

    .line 35
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->A:Ljava/lang/String;

    .line 36
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->х:Ljava/lang/String;

    .line 37
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 38
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->X:Ljava/lang/String;

    .line 39
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->x:Ljava/lang/String;

    .line 40
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->getNormalizedYear()I

    move-result v6

    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->О:I

    .line 41
    iget-object v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->wave:[F

    iput-object v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->о:[F

    .line 42
    iget v6, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 43
    iget-object v8, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    if-eqz v8, :cond_11

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_12

    :cond_11
    if-gtz v6, :cond_12

    .line 44
    invoke-static {v2}, Lׅ/y30;->А(I)Z

    move-result v8

    if-eqz v8, :cond_12

    move v6, v2

    :cond_12
    const/16 v8, 0x3e8

    if-le v6, v8, :cond_13

    .line 45
    rem-int/lit16 v11, v6, 0x3e8

    goto :goto_6

    :cond_13
    move v11, v6

    :goto_6
    if-lez v11, :cond_16

    if-eq v6, v7, :cond_16

    .line 46
    div-int/lit16 v2, v6, 0x3e8

    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->р:I

    if-le v6, v8, :cond_14

    .line 47
    iput v11, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    goto :goto_7

    .line 48
    :cond_14
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    :goto_7
    if-le v6, v8, :cond_15

    const/16 v2, 0x7d0

    if-ge v6, v2, :cond_15

    .line 49
    iput v11, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    goto :goto_9

    .line 50
    :cond_15
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    goto :goto_9

    :cond_16
    const/4 v6, 0x0

    .line 51
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->р:I

    .line 52
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    .line 53
    invoke-static {v2}, Lׅ/y30;->А(I)Z

    move-result v6

    if-eqz v6, :cond_17

    goto :goto_8

    :cond_17
    const/16 v2, 0x2710

    :goto_8
    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    :goto_9
    if-lez v3, :cond_18

    .line 54
    iput v3, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->P:I

    goto :goto_a

    .line 55
    :cond_18
    iget v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->P:I

    .line 56
    :goto_a
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->detectedLyrics()Z

    move-result v2

    iput-boolean v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->o:Z

    goto :goto_d

    .line 57
    :cond_19
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->x:Ljava/lang/String;

    .line 58
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->X:Ljava/lang/String;

    .line 59
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 60
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->х:Ljava/lang/String;

    .line 61
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->A:Ljava/lang/String;

    .line 62
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->А:Ljava/lang/String;

    .line 63
    iput v7, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->О:I

    const/4 v6, 0x0

    .line 64
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->р:I

    .line 65
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->о:[F

    .line 66
    iput-boolean v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->o:Z

    .line 67
    invoke-static {v2}, Lׅ/y30;->А(I)Z

    move-result v3

    if-eqz v3, :cond_1a

    .line 68
    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    .line 69
    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    goto :goto_c

    .line 70
    :cond_1a
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Р:I

    .line 71
    invoke-static {v2}, Lׅ/y30;->А(I)Z

    move-result v3

    if-eqz v3, :cond_1b

    move v3, v2

    goto :goto_b

    :cond_1b
    const/16 v3, 0x2710

    :goto_b
    iput v3, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->H:I

    :goto_c
    if-lez v2, :cond_1c

    .line 72
    iput v2, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->P:I

    goto :goto_d

    .line 73
    :cond_1c
    iput v7, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->P:I

    :goto_d
    if-nez v4, :cond_1f

    .line 74
    iget-object v2, v0, Lׅ/y30;->K:Ljava/lang/StringBuilder;

    const/4 v6, 0x0

    .line 75
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    and-int/lit8 v3, v9, 0x2

    if-eqz v3, :cond_1d

    .line 76
    iget v3, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    iput v3, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->у:I

    .line 77
    iget v3, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    iput v3, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Н:I

    .line 78
    invoke-virtual {v15}, Lׅ/bf1;->getFiles()Lׅ/he1;

    move-result-object v3

    .line 79
    iget-object v6, v0, Lׅ/y30;->H:Ljava/lang/String;

    .line 80
    iget-object v7, v0, Lׅ/y30;->Р:Ljava/lang/String;

    .line 81
    iget-object v0, v0, Lׅ/y30;->P:Ljava/lang/String;

    .line 82
    iget-object v8, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    .line 83
    iget v11, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 84
    iget v12, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 85
    iget v13, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 86
    iget-object v10, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 87
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v22, v0

    move-object/from16 v19, v2

    move-object/from16 v20, v6

    move-object/from16 v21, v7

    move-object/from16 v24, v8

    move-object/from16 v28, v10

    move/from16 v25, v11

    move/from16 v26, v12

    move/from16 v27, v13

    invoke-static/range {v19 .. v28}, Lׅ/je1;->b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V

    goto :goto_e

    :cond_1d
    move-object/from16 v19, v2

    const/4 v6, 0x0

    .line 88
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->у:I

    .line 89
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Н:I

    .line 90
    invoke-virtual {v15}, Lׅ/bf1;->getFiles()Lׅ/he1;

    move-result-object v2

    .line 91
    iget-object v3, v0, Lׅ/y30;->H:Ljava/lang/String;

    .line 92
    iget-object v6, v0, Lׅ/y30;->Р:Ljava/lang/String;

    .line 93
    iget-object v0, v0, Lׅ/y30;->P:Ljava/lang/String;

    if-eqz v9, :cond_1e

    .line 94
    iget-object v13, v10, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    :cond_1e
    move-object/from16 v28, v13

    .line 95
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v22, v0

    move-object/from16 v20, v3

    move-object/from16 v21, v6

    invoke-static/range {v19 .. v28}, Lׅ/je1;->b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V

    .line 96
    :goto_e
    invoke-virtual/range {v19 .. v19}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->y:Ljava/lang/String;

    goto :goto_f

    .line 97
    :cond_1f
    iput-object v13, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->y:Ljava/lang/String;

    :goto_f
    and-int/lit8 v0, v9, 0x4

    if-eqz v0, :cond_20

    const/4 v0, 0x1

    .line 98
    iput v0, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->p:I

    goto :goto_10

    :cond_20
    const/4 v6, 0x0

    .line 99
    iput v6, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->p:I

    .line 100
    :goto_10
    iget-object v0, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    if-eqz v0, :cond_21

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_22

    :cond_21
    move-object/from16 v0, p5

    .line 101
    iput-object v0, v5, Lcom/maxmpz/audioplayer/scanner/library/FileTagBatch;->Х:Ljava/lang/String;

    .line 102
    :cond_22
    :goto_11
    invoke-virtual {v1}, Lׅ/zl1;->В()Z

    move-result v0

    if-eqz v0, :cond_23

    goto :goto_12

    .line 103
    :cond_23
    iget-object v0, v1, Lׅ/zl1;->K:Lׅ/y30;

    .line 104
    iget-object v2, v0, Lׅ/y30;->y:Lׅ/c7;

    .line 105
    iget v2, v2, Lׅ/c7;->B:I

    const/16 v3, 0x100

    if-ne v2, v3, :cond_24

    .line 106
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    .line 107
    iget v5, v1, Lׅ/zl1;->Р:I

    const/4 v6, 0x1

    invoke-virtual {v0, v6}, Lׅ/y30;->В(Z)I

    move-result v0

    add-int/2addr v0, v5

    iput v0, v1, Lׅ/zl1;->Р:I

    .line 108
    iget-object v0, v1, Lׅ/zl1;->X:Lׅ/lj0;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v5

    sub-long/2addr v5, v2

    invoke-virtual {v0, v5, v6}, Lׅ/lj0;->В(J)V

    .line 109
    :cond_24
    invoke-virtual {v1}, Lׅ/zl1;->В()Z

    move-result v0

    if-eqz v0, :cond_25

    goto :goto_12

    :cond_25
    if-nez v4, :cond_26

    .line 110
    iget-object v2, v1, Lׅ/zl1;->X:Lׅ/lj0;

    .line 111
    monitor-enter v2

    .line 112
    :try_start_0
    iget v0, v2, Lׅ/lj0;->В:I

    const/16 v16, 0x1

    add-int/lit8 v0, v0, 0x1

    iput v0, v2, Lׅ/lj0;->В:I

    .line 113
    iget-wide v3, v2, Lׅ/lj0;->А:J

    add-long v3, v3, v17

    iput-wide v3, v2, Lׅ/lj0;->А:J

    .line 114
    iget v3, v2, Lׅ/lj0;->B:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    monitor-exit v2

    and-int/lit8 v4, v0, 0x1f

    const/16 v5, 0x10

    if-ne v4, v5, :cond_26

    .line 116
    iget-object v2, v2, Lׅ/lj0;->х:Lׅ/mj0;

    .line 117
    invoke-virtual {v2, v0, v3}, Lׅ/mj0;->Х(II)V

    return-void

    :catchall_0
    move-exception v0

    .line 118
    monitor-exit v2

    throw v0

    :cond_26
    :goto_12
    return-void
.end method

.method public final run()V
    .locals 11

    .line 1
    const-string v1, "PRAGMA synchronous=1"

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/zl1;->x:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    const-string v3, "PRAGMA synchronous=0"

    .line 12
    .line 13
    invoke-static {v2, v0, v3}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    :try_start_0
    iget-boolean v0, p0, Lׅ/zl1;->p:Z

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 21
    .line 22
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/zl1;->A:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 27
    .line 28
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    const-wide/32 v3, 0xea60

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3, v4, v2}, Ljava/util/concurrent/ArrayBlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lׅ/pl1;

    .line 38
    .line 39
    sget-object v2, Lׅ/pl1;->X:Lׅ/pl1;

    .line 40
    .line 41
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    :cond_0
    move-object v3, p0

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    invoke-virtual {p0}, Lׅ/zl1;->В()Z

    .line 52
    .line 53
    .line 54
    move-result v2
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    iget-object v0, p0, Lׅ/zl1;->x:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v2, p0, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 60
    .line 61
    :goto_1
    invoke-static {v2, v0, v1}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    :try_start_1
    iget-wide v4, v0, Lׅ/pl1;->В:J

    .line 66
    .line 67
    iget-object v6, v0, Lׅ/pl1;->B:Ljava/lang/String;

    .line 68
    .line 69
    iget v7, v0, Lׅ/pl1;->А:I

    .line 70
    .line 71
    iget-object v8, v0, Lׅ/pl1;->A:Ljava/lang/String;

    .line 72
    .line 73
    iget v9, v0, Lׅ/pl1;->х:I

    .line 74
    .line 75
    iget v10, v0, Lׅ/pl1;->Х:I
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 76
    .line 77
    move-object v3, p0

    .line 78
    :try_start_2
    invoke-virtual/range {v3 .. v10}, Lׅ/zl1;->B(JLjava/lang/String;ILjava/lang/String;II)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto :goto_7

    .line 84
    :catch_0
    move-exception v0

    .line 85
    goto :goto_3

    .line 86
    :catch_1
    move-exception v0

    .line 87
    goto :goto_5

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    move-object v3, p0

    .line 90
    goto :goto_7

    .line 91
    :catch_2
    move-exception v0

    .line 92
    move-object v3, p0

    .line 93
    goto :goto_3

    .line 94
    :catch_3
    move-exception v0

    .line 95
    move-object v3, p0

    .line 96
    goto :goto_5

    .line 97
    :goto_2
    iget-object v0, v3, Lׅ/zl1;->x:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v2, v3, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :goto_3
    :try_start_3
    iput-object v0, v3, Lׅ/zl1;->P:Ljava/lang/Exception;

    .line 103
    .line 104
    iget-object v2, v3, Lׅ/zl1;->x:Ljava/lang/String;

    .line 105
    .line 106
    const-string v4, "tag worker failed"

    .line 107
    .line 108
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 109
    .line 110
    .line 111
    :goto_4
    iget-object v0, v3, Lׅ/zl1;->x:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v2, v3, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 114
    .line 115
    invoke-static {v2, v0, v1}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_6

    .line 119
    :goto_5
    :try_start_4
    iget-object v2, v3, Lׅ/zl1;->x:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :goto_6
    return-void

    .line 130
    :goto_7
    iget-object v2, v3, Lׅ/zl1;->x:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v4, v3, Lׅ/zl1;->B:Landroid/database/sqlite/SQLiteDatabase;

    .line 133
    .line 134
    invoke-static {v4, v2, v1}, Lׅ/i2;->X(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw v0
.end method

.method public final В()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/zl1;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 6
    .line 7
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method
