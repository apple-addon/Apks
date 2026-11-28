.class public final Lׅ/am1;
.super Ljava/lang/Thread;
.source "_"

# interfaces
.implements Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;


# static fields
.field public static final C:Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;


# instance fields
.field public final A:Lׅ/ll1;

.field public final B:Landroid/content/Context;

.field public final H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

.field public final K:Z

.field public final O:Ljava/lang/StringBuilder;

.field public final P:J

.field public final X:[Ljava/lang/String;

.field public final o:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final p:Lׅ/gk1;

.field public final x:Z

.field public final y:Z

.field public final О:Lcom/maxmpz/audioplayer/scanner/folder/Dirent;

.field public final Р:Lׅ/X;

.field public final о:Ljava/lang/StringBuilder;

.field public final р:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/am1;->C:Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILׅ/ll1;[Ljava/lang/String;ZZZLcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;Lׅ/X;J)V
    .locals 2

    .line 1
    const-string v0, "ScanWorker"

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
    iput-object p1, p0, Lׅ/am1;->B:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p3, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 13
    .line 14
    iput-object p4, p0, Lׅ/am1;->X:[Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p5, p0, Lׅ/am1;->x:Z

    .line 17
    .line 18
    iput-boolean p6, p0, Lׅ/am1;->y:Z

    .line 19
    .line 20
    iput-boolean p7, p0, Lׅ/am1;->K:Z

    .line 21
    .line 22
    iput-object p8, p0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 23
    .line 24
    iput-object p9, p0, Lׅ/am1;->Р:Lׅ/X;

    .line 25
    .line 26
    iput-wide p10, p0, Lׅ/am1;->P:J

    .line 27
    .line 28
    invoke-static {p2, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lׅ/am1;->р:Ljava/lang/String;

    .line 33
    .line 34
    new-instance p1, Lׅ/gk1;

    .line 35
    .line 36
    invoke-direct {p1}, Lׅ/gk1;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lׅ/am1;->p:Lׅ/gk1;

    .line 40
    .line 41
    new-instance p1, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;

    .line 42
    .line 43
    invoke-direct {p1}, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lׅ/am1;->О:Lcom/maxmpz/audioplayer/scanner/folder/Dirent;

    .line 47
    .line 48
    new-instance p1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lׅ/am1;->O:Ljava/lang/StringBuilder;

    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lׅ/am1;->о:Ljava/lang/StringBuilder;

    .line 61
    .line 62
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lׅ/am1;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 68
    .line 69
    return-void
.end method

.method public static В(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-lez v1, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/16 v4, 0x2e

    .line 17
    .line 18
    if-ne v3, v4, :cond_3

    .line 19
    .line 20
    if-ne v1, v2, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const/4 v3, 0x2

    .line 28
    if-ne v1, v3, :cond_2

    .line 29
    .line 30
    if-ne p0, v4, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne p0, v1, :cond_4

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    if-nez v1, :cond_4

    .line 39
    .line 40
    :goto_0
    return v0

    .line 41
    :cond_4
    return v2
.end method


# virtual methods
.method public final A(Lׅ/ok1;Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;IILjava/lang/String;JZJLjava/lang/Object;ILjava/lang/String;I)I
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v13, p5

    move-object/from16 v2, p10

    move-object/from16 v9, p21

    move-object/from16 v10, p1

    move/from16 v11, p22

    .line 1
    iget-boolean v3, v10, Lׅ/ok1;->A:Z

    const/4 v12, 0x1

    iget-object v14, v0, Lׅ/am1;->A:Lׅ/ll1;

    if-eqz v14, :cond_1

    .line 2
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v4

    if-nez v4, :cond_1

    :goto_0
    move-object v1, v0

    :cond_0
    :goto_1
    const/16 v17, 0x1

    goto/16 :goto_17

    :cond_1
    const-wide/16 v4, 0x0

    if-nez p8, :cond_2

    cmp-long v7, p17, v4

    if-nez v7, :cond_2

    if-nez v3, :cond_2

    move-object v1, v0

    const/16 v16, 0x0

    goto/16 :goto_18

    .line 3
    :cond_2
    invoke-virtual/range {p2 .. p3}, Ljava/lang/StringBuilder;->setLength(I)V

    if-nez v3, :cond_3

    move-object/from16 v7, p4

    .line 4
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 5
    :cond_3
    invoke-static/range {p9 .. p9}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_2
    cmp-long v7, p6, v4

    if-gtz v7, :cond_4

    .line 6
    iget-wide v7, v0, Lׅ/am1;->P:J

    goto :goto_3

    :cond_4
    move-wide/from16 v7, p6

    :goto_3
    const/4 v15, -0x1

    const/4 v6, 0x2

    if-nez p8, :cond_1a

    if-eqz p16, :cond_18

    .line 7
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v9, p11, 0x1

    .line 8
    iget-object v10, v0, Lׅ/am1;->X:[Ljava/lang/String;

    if-eqz v10, :cond_7

    .line 9
    invoke-static {v13, v10}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    move-result v11

    if-ne v11, v15, :cond_5

    if-eqz v2, :cond_5

    .line 10
    invoke-static {v2, v10}, Lׅ/ww0;->О(Ljava/lang/String;[Ljava/lang/String;)I

    move-result v11

    :cond_5
    if-eqz p13, :cond_8

    if-eq v11, v15, :cond_6

    cmp-long v2, p14, v4

    if-gtz v2, :cond_8

    :cond_6
    const/16 v11, 0x17

    goto :goto_4

    :cond_7
    const/4 v11, -0x2

    :cond_8
    :goto_4
    if-eq v11, v15, :cond_16

    if-nez v3, :cond_14

    .line 11
    iget-boolean v3, v0, Lׅ/am1;->K:Z

    if-eqz v3, :cond_14

    const/4 v3, 0x6

    const/16 v4, 0x2e

    .line 12
    :try_start_0
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v5

    const/4 v9, 0x0

    :goto_5
    if-ge v9, v5, :cond_9

    .line 13
    invoke-virtual {v13, v9}, Ljava/lang/String;->charAt(I)C

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v10

    if-eqz v10, :cond_9

    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :catch_0
    nop

    goto/16 :goto_8

    :cond_9
    move v10, v9

    :goto_6
    if-ge v10, v5, :cond_a

    .line 14
    invoke-virtual {v13, v10}, Ljava/lang/String;->charAt(I)C

    move-result v15

    invoke-static {v15}, Ljava/lang/Character;->isDigit(C)Z

    move-result v15

    if-eqz v15, :cond_a

    add-int/lit8 v10, v10, 0x1

    goto :goto_6

    :cond_a
    const/16 v15, 0xa

    const/16 v2, 0x63

    if-le v10, v9, :cond_b

    if-gt v10, v5, :cond_b

    .line 15
    invoke-virtual {v13, v9, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    .line 16
    invoke-static {v15}, Lkotlin/text/CharsKt;->В(I)V

    invoke-static {v9, v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v9

    if-gt v9, v2, :cond_b

    goto :goto_9

    :cond_b
    const/4 v9, 0x0

    .line 17
    invoke-static {v13, v4, v9, v3}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    move-result v10

    sub-int/2addr v10, v12

    if-ltz v10, :cond_e

    const/4 v9, 0x0

    :goto_7
    if-ge v9, v5, :cond_c

    if-ltz v10, :cond_c

    const/16 v17, 0x1

    .line 18
    invoke-virtual {v13, v10}, Ljava/lang/String;->charAt(I)C

    move-result v12

    const/16 v3, 0x30

    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    move-result v3

    if-ltz v3, :cond_d

    const/16 v3, 0x39

    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    move-result v3

    if-gtz v3, :cond_d

    add-int/lit8 v9, v9, 0x1

    add-int/lit8 v10, v10, -0x1

    const/4 v3, 0x6

    const/4 v12, 0x1

    goto :goto_7

    :cond_c
    const/16 v17, 0x1

    :cond_d
    if-lez v9, :cond_e

    if-gt v9, v6, :cond_e

    if-gt v9, v5, :cond_e

    add-int/lit8 v3, v10, 0x1

    add-int/2addr v10, v9

    add-int/lit8 v10, v10, 0x1

    .line 19
    invoke-virtual {v13, v3, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    .line 20
    invoke-static {v15}, Lkotlin/text/CharsKt;->В(I)V

    invoke-static {v3, v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    if-gt v3, v2, :cond_e

    move v9, v3

    goto :goto_9

    :cond_e
    :goto_8
    const/4 v9, 0x0

    :goto_9
    if-eqz v9, :cond_13

    .line 21
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    :goto_a
    if-ge v3, v2, :cond_f

    .line 22
    invoke-virtual {v13, v3}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v10, 0x41

    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    move-result v10

    if-ltz v10, :cond_10

    const/16 v10, 0x5f

    if-ne v5, v10, :cond_f

    goto :goto_b

    :cond_f
    const/4 v2, 0x6

    const/4 v5, 0x0

    goto :goto_c

    :cond_10
    :goto_b
    add-int/lit8 v3, v3, 0x1

    goto :goto_a

    .line 23
    :goto_c
    invoke-static {v13, v4, v5, v2}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    move-result v2

    if-lez v2, :cond_11

    if-le v2, v3, :cond_11

    .line 24
    invoke-virtual {v13, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    goto :goto_d

    :cond_11
    if-lez v2, :cond_12

    .line 25
    invoke-virtual {v13, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    goto :goto_d

    :cond_12
    move-object v2, v13

    :goto_d
    move-object v12, v2

    move v4, v9

    goto :goto_f

    :cond_13
    const/4 v5, 0x0

    const/4 v4, 0x0

    :goto_e
    const/4 v12, 0x0

    goto :goto_f

    :cond_14
    const/4 v5, 0x0

    move v4, v9

    goto :goto_e

    :goto_f
    if-eqz v14, :cond_15

    .line 26
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v2

    if-nez v2, :cond_15

    const/4 v12, 0x0

    const/16 v16, 0x0

    goto :goto_10

    :cond_15
    move-object v2, v1

    .line 27
    iget-object v1, v0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    move/from16 v5, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p19

    move-wide v8, v7

    move v3, v11

    const/16 v16, 0x0

    move-wide/from16 v10, p6

    move-wide/from16 v6, p17

    invoke-interface/range {v1 .. v15}, Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;->fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z

    move-result v12

    goto :goto_10

    :cond_16
    const/16 v16, 0x0

    const/16 v17, 0x1

    const/4 v12, 0x1

    :goto_10
    if-eqz v12, :cond_17

    const/4 v6, 0x0

    goto :goto_11

    :cond_17
    const/4 v6, 0x2

    :goto_11
    return v6

    :cond_18
    const/16 v16, 0x0

    :cond_19
    :goto_12
    move-object v1, v0

    goto/16 :goto_18

    :cond_1a
    move-wide v5, v7

    const/16 v16, 0x0

    const/16 v17, 0x1

    .line 28
    iget-boolean v2, v0, Lׅ/am1;->y:Z

    if-eqz v2, :cond_19

    if-lez p20, :cond_19

    .line 29
    invoke-static {v1}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    if-nez v3, :cond_1b

    .line 31
    sget-object v1, Lׅ/tt0;->x:[Ljava/lang/String;

    aget-object v1, v1, v16

    move-object/from16 v12, p9

    .line 32
    invoke-static {v12, v1}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1c

    goto :goto_12

    :cond_1b
    move-object/from16 v12, p9

    :cond_1c
    if-eqz v3, :cond_1d

    add-int/lit8 v15, p11, 0x1

    move v7, v15

    goto :goto_13

    :cond_1d
    const/4 v7, -0x1

    .line 33
    :goto_13
    iget-object v1, v0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    const/4 v4, 0x0

    move-object/from16 v3, p5

    move-object/from16 v8, p19

    invoke-interface/range {v1 .. v8}, Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;->startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v14, :cond_1e

    .line 34
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v3

    if-nez v3, :cond_1e

    :goto_14
    move-object v1, v0

    goto/16 :goto_17

    :cond_1e
    iget-object v3, v0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    if-eqz v11, :cond_1f

    .line 35
    instance-of v4, v3, Lׅ/bj;

    if-eqz v4, :cond_1f

    .line 36
    const-string v4, "null cannot be cast to non-null type com.maxmpz.audioplayer.scanner.folder.CallbackSupportDirFlags"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v4, v3

    check-cast v4, Lׅ/bj;

    check-cast v4, Lׅ/jv0;

    .line 37
    iget-object v5, v4, Lׅ/jv0;->C:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-lez v5, :cond_1f

    iget-object v4, v4, Lׅ/jv0;->C:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lׅ/au;

    if-eqz v4, :cond_1f

    .line 38
    iput v11, v4, Lׅ/au;->X:I

    :cond_1f
    if-eqz v1, :cond_20

    const/4 v4, 0x2

    if-nez p16, :cond_21

    and-int/lit8 v5, v11, 0x2

    if-eqz v5, :cond_21

    :cond_20
    move-object v3, v1

    move-object v1, v0

    goto/16 :goto_16

    :cond_21
    if-eqz v14, :cond_22

    .line 39
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v5

    if-nez v5, :cond_22

    goto :goto_14

    :cond_22
    if-eqz v9, :cond_24

    .line 40
    instance-of v5, v3, Lׅ/dj;

    if-eqz v5, :cond_24

    .line 41
    const-string v5, "null cannot be cast to non-null type com.maxmpz.audioplayer.scanner.folder.CallbacksSupportDirThumbnail"

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Lׅ/dj;

    .line 42
    const-string v3, "tsd"

    if-ne v9, v3, :cond_23

    move-object v9, v2

    .line 43
    :cond_23
    move-object v3, v1

    check-cast v3, Lׅ/zt;

    .line 44
    iput-object v9, v3, Lׅ/zt;->у:Ljava/lang/String;

    :cond_24
    if-eqz v14, :cond_26

    .line 45
    new-instance v3, Lׅ/ol1;

    add-int/lit8 v5, p20, -0x1

    move-object/from16 p7, v1

    move-object/from16 p4, v2

    move-object/from16 p2, v3

    move/from16 p6, v5

    move-object/from16 p3, v10

    move-object/from16 p5, v12

    invoke-direct/range {p2 .. p7}, Lׅ/ol1;-><init>(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 46
    invoke-virtual {v14, v3}, Lׅ/ll1;->A(Lׅ/ql1;)Lׅ/sl1;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_19

    const/4 v5, 0x1

    if-eq v3, v5, :cond_26

    if-ne v3, v4, :cond_25

    goto/16 :goto_0

    :cond_25
    new-instance v1, Lׅ/zm;

    .line 47
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 48
    throw v1

    :cond_26
    if-eqz v14, :cond_27

    .line 49
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v3

    if-nez v3, :cond_27

    goto/16 :goto_0

    :cond_27
    const/4 v5, 0x1

    add-int/lit8 v3, p20, -0x1

    move-object/from16 p3, p1

    move-object/from16 p5, p9

    move-object/from16 p2, v0

    move-object/from16 p7, v1

    move-object/from16 p4, v2

    move/from16 p6, v3

    .line 50
    invoke-virtual/range {p2 .. p7}, Lׅ/am1;->X(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lׅ/bu;

    move-result-object v0

    move-object/from16 v1, p2

    move-object/from16 v3, p7

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2a

    if-eq v0, v5, :cond_2a

    if-eq v0, v4, :cond_2d

    const/4 v2, 0x3

    if-eq v0, v2, :cond_2d

    const/4 v2, 0x4

    if-eq v0, v2, :cond_29

    const/4 v2, 0x5

    if-ne v0, v2, :cond_28

    :goto_15
    goto/16 :goto_1

    :cond_28
    new-instance v0, Lׅ/zm;

    .line 51
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 52
    throw v0

    :cond_29
    if-eqz v14, :cond_0

    .line 53
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    invoke-virtual {v14, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V

    const/16 v17, 0x1

    return v17

    :cond_2a
    if-eqz v14, :cond_2b

    .line 54
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v0

    if-nez v0, :cond_2b

    goto/16 :goto_1

    .line 55
    :cond_2b
    invoke-virtual {v1, v3, v2}, Lׅ/am1;->B(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2d

    goto/16 :goto_1

    :goto_16
    if-eqz v14, :cond_2c

    .line 56
    invoke-virtual {v14}, Lׅ/ll1;->А()Z

    move-result v0

    if-nez v0, :cond_2c

    goto/16 :goto_1

    .line 57
    :cond_2c
    invoke-virtual {v1, v3, v2}, Lׅ/am1;->B(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2d

    goto :goto_15

    :goto_17
    return v17

    :cond_2d
    :goto_18
    return v16
.end method

.method public final B(Ljava/lang/Object;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 2
    .line 3
    invoke-interface {v0, p2, p1}, Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;->endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object p1, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    sget-boolean p2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 16
    .line 17
    sget-boolean p2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    sget-object p2, Lׅ/kl1;->A:Lׅ/kl1;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget-object p2, Lׅ/kl1;->X:Lׅ/kl1;

    .line 25
    .line 26
    :goto_0
    invoke-virtual {p1, p2}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public final X(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lׅ/bu;
    .locals 41

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    sget-object v4, Lׅ/s30;->x:Lׅ/s30;

    .line 8
    .line 9
    sget-object v0, Lׅ/s30;->B:Lׅ/s30;

    .line 10
    .line 11
    sget-object v25, Lׅ/s30;->X:Lׅ/s30;

    .line 12
    .line 13
    sget-object v26, Lׅ/bu;->K:Lׅ/bu;

    .line 14
    .line 15
    sget-object v5, Lׅ/bu;->B:Lׅ/bu;

    .line 16
    .line 17
    sget-object v6, Lׅ/s30;->A:Lׅ/s30;

    .line 18
    .line 19
    sget-object v27, Lׅ/bu;->A:Lׅ/bu;

    .line 20
    .line 21
    iget-boolean v7, v2, Lׅ/am1;->x:Z

    .line 22
    .line 23
    iget-object v8, v3, Lׅ/ok1;->B:Landroid/net/Uri;

    .line 24
    .line 25
    move-object v9, v4

    .line 26
    iget-object v4, v2, Lׅ/am1;->о:Ljava/lang/StringBuilder;

    .line 27
    .line 28
    iget-boolean v10, v3, Lׅ/ok1;->A:Z

    .line 29
    .line 30
    const/4 v11, 0x0

    .line 31
    if-nez v10, :cond_0

    .line 32
    .line 33
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 34
    .line 35
    .line 36
    move-object/from16 v10, p2

    .line 37
    .line 38
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-static {v4}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    move-object v12, v5

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    move-object/from16 v10, p2

    .line 47
    .line 48
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 49
    .line 50
    .line 51
    iget-object v12, v3, Lׅ/ok1;->х:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :goto_1
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    :try_start_0
    invoke-static {v8, v1}, Landroid/provider/DocumentsContract;->buildChildDocumentsUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 62
    .line 63
    .line 64
    move-result-object v14
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_b

    .line 65
    :try_start_1
    iget-object v13, v2, Lׅ/am1;->p:Lׅ/gk1;

    .line 66
    .line 67
    iget-object v15, v2, Lׅ/am1;->B:Landroid/content/Context;

    .line 68
    .line 69
    invoke-virtual {v13, v15, v8, v11}, Lׅ/gk1;->Р(Landroid/content/Context;Landroid/net/Uri;Z)Landroid/content/ContentProviderClient;

    .line 70
    .line 71
    .line 72
    move-result-object v13
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_a

    .line 73
    if-nez v13, :cond_1

    .line 74
    .line 75
    iget-object v0, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 76
    .line 77
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v3, "scanSAFDirImpl FAIL client for allowedUri="

    .line 80
    .line 81
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    return-object v27

    .line 95
    :cond_1
    iget-boolean v8, v3, Lׅ/ok1;->А:Z

    .line 96
    .line 97
    const/4 v15, 0x3

    .line 98
    const/4 v11, -0x1

    .line 99
    const-wide/16 v28, 0x0

    .line 100
    .line 101
    const-string v1, "uri="

    .line 102
    .line 103
    move-object/from16 v30, v1

    .line 104
    .line 105
    const-string v1, "close FAIL uri="

    .line 106
    .line 107
    move-object/from16 v31, v1

    .line 108
    .line 109
    const/4 v1, 0x1

    .line 110
    if-eqz v8, :cond_15

    .line 111
    .line 112
    iget-object v6, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 113
    .line 114
    :try_start_2
    iget-boolean v0, v3, Lׅ/ok1;->A:Z

    .line 115
    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    if-eqz v7, :cond_2

    .line 119
    .line 120
    sget-object v8, Lׅ/tt0;->K:[Ljava/lang/String;

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :catch_0
    move-exception v0

    .line 124
    move-object v4, v6

    .line 125
    move-object v8, v14

    .line 126
    move-object/from16 v3, v30

    .line 127
    .line 128
    goto/16 :goto_19

    .line 129
    .line 130
    :cond_2
    sget-object v8, Lׅ/tt0;->H:[Ljava/lang/String;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_3
    sget-object v8, Lׅ/tt0;->y:[Ljava/lang/String;

    .line 134
    .line 135
    :goto_2
    const/16 v17, 0x0

    .line 136
    .line 137
    const/16 v18, 0x0

    .line 138
    .line 139
    const/16 v16, 0x0

    .line 140
    .line 141
    move-object v15, v8

    .line 142
    const/4 v8, 0x3

    .line 143
    invoke-virtual/range {v13 .. v18}, Landroid/content/ContentProviderClient;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 144
    .line 145
    .line 146
    move-result-object v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 147
    if-nez v9, :cond_4

    .line 148
    .line 149
    return-object v27

    .line 150
    :cond_4
    move/from16 v18, v7

    .line 151
    .line 152
    :goto_3
    :try_start_3
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    if-eqz v7, :cond_13

    .line 157
    .line 158
    const/4 v7, 0x0

    .line 159
    const/4 v10, -0x1

    .line 160
    invoke-interface {v9, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    invoke-interface {v9, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v13
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 168
    move-object/from16 v16, v12

    .line 169
    .line 170
    const/4 v15, 0x2

    .line 171
    :try_start_4
    invoke-interface {v9, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    const/4 v15, 0x4

    .line 176
    invoke-interface {v9, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 177
    .line 178
    .line 179
    move-result-wide v19

    .line 180
    const/16 v15, 0x3e8

    .line 181
    .line 182
    move-object/from16 p3, v11

    .line 183
    .line 184
    int-to-long v10, v15

    .line 185
    div-long v19, v19, v10

    .line 186
    .line 187
    const-string v10, "vnd.android.document/directory"

    .line 188
    .line 189
    invoke-static {v12, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-eqz v10, :cond_5

    .line 194
    .line 195
    move-wide/from16 v21, v28

    .line 196
    .line 197
    :goto_4
    move-object v11, v13

    .line 198
    goto :goto_5

    .line 199
    :cond_5
    invoke-interface {v9, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 200
    .line 201
    .line 202
    move-result-wide v21

    .line 203
    goto :goto_4

    .line 204
    :goto_5
    invoke-interface {v9}, Landroid/database/Cursor;->getPosition()I

    .line 205
    .line 206
    .line 207
    move-result v13
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 208
    const/4 v15, 0x0

    .line 209
    if-eqz v0, :cond_9

    .line 210
    .line 211
    if-eqz v10, :cond_8

    .line 212
    .line 213
    const/4 v7, 0x7

    .line 214
    :try_start_5
    invoke-interface {v9, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    and-int/2addr v7, v1

    .line 219
    if-eqz v7, :cond_6

    .line 220
    .line 221
    const-string v7, "tsd"

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :catchall_0
    move-exception v0

    .line 225
    move-object v4, v6

    .line 226
    move-object/from16 v25, v9

    .line 227
    .line 228
    move-object v8, v14

    .line 229
    :goto_6
    move-object/from16 v11, v31

    .line 230
    .line 231
    goto/16 :goto_17

    .line 232
    .line 233
    :catch_1
    move-exception v0

    .line 234
    move-object/from16 v37, v6

    .line 235
    .line 236
    move-object/from16 v25, v9

    .line 237
    .line 238
    move-object/from16 v36, v14

    .line 239
    .line 240
    move-object/from16 v35, v16

    .line 241
    .line 242
    goto/16 :goto_14

    .line 243
    .line 244
    :cond_6
    move-object v7, v15

    .line 245
    :goto_7
    if-nez v18, :cond_7

    .line 246
    .line 247
    const/16 v8, 0x9

    .line 248
    .line 249
    invoke-interface {v9, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 250
    .line 251
    .line 252
    move-result v8

    .line 253
    move-object/from16 v17, v15

    .line 254
    .line 255
    move-object v15, v7

    .line 256
    move-object/from16 v7, v17

    .line 257
    .line 258
    move/from16 v24, v8

    .line 259
    .line 260
    move-object/from16 v25, v16

    .line 261
    .line 262
    move-wide/from16 v16, v28

    .line 263
    .line 264
    const/4 v8, -0x1

    .line 265
    :goto_8
    const/16 v32, 0x0

    .line 266
    .line 267
    goto :goto_b

    .line 268
    :cond_7
    move-object v8, v15

    .line 269
    move-object v15, v7

    .line 270
    move-object v7, v8

    .line 271
    :goto_9
    move-object/from16 v25, v16

    .line 272
    .line 273
    move-wide/from16 v16, v28

    .line 274
    .line 275
    const/4 v8, -0x1

    .line 276
    :goto_a
    const/16 v24, 0x0

    .line 277
    .line 278
    goto :goto_8

    .line 279
    :cond_8
    const/4 v7, 0x5

    .line 280
    invoke-interface {v9, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    const/4 v8, 0x6

    .line 285
    invoke-interface {v9, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 286
    .line 287
    .line 288
    move-result-wide v24

    .line 289
    const/16 v8, 0x8

    .line 290
    .line 291
    invoke-interface {v9, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 292
    .line 293
    .line 294
    move-result v8
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 295
    move-wide/from16 v39, v24

    .line 296
    .line 297
    move-object/from16 v25, v16

    .line 298
    .line 299
    move-wide/from16 v16, v39

    .line 300
    .line 301
    goto :goto_a

    .line 302
    :cond_9
    move-object v7, v15

    .line 303
    goto :goto_9

    .line 304
    :goto_b
    if-eqz p3, :cond_a

    .line 305
    .line 306
    :try_start_6
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->length()I

    .line 307
    .line 308
    .line 309
    move-result v33

    .line 310
    if-nez v33, :cond_b

    .line 311
    .line 312
    :cond_a
    move-object/from16 v37, v6

    .line 313
    .line 314
    move-object/from16 v36, v14

    .line 315
    .line 316
    move-object/from16 v35, v25

    .line 317
    .line 318
    goto :goto_f

    .line 319
    :cond_b
    if-nez v0, :cond_c

    .line 320
    .line 321
    :goto_c
    move-object/from16 v33, v6

    .line 322
    .line 323
    move-object v6, v11

    .line 324
    goto :goto_e

    .line 325
    :cond_c
    invoke-static/range {p3 .. p3}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v33
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 329
    if-eqz v11, :cond_e

    .line 330
    .line 331
    :try_start_7
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 332
    .line 333
    .line 334
    move-result v34
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 335
    if-nez v34, :cond_d

    .line 336
    .line 337
    goto :goto_d

    .line 338
    :cond_d
    move-object/from16 v39, v33

    .line 339
    .line 340
    move-object/from16 v33, v6

    .line 341
    .line 342
    move-object/from16 v6, v39

    .line 343
    .line 344
    goto :goto_e

    .line 345
    :cond_e
    :goto_d
    move-object/from16 v11, v33

    .line 346
    .line 347
    goto :goto_c

    .line 348
    :goto_e
    :try_start_8
    invoke-static {v11}, Lׅ/am1;->В(Ljava/lang/String;)Z

    .line 349
    .line 350
    .line 351
    move-result v34
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 352
    if-nez v34, :cond_f

    .line 353
    .line 354
    move-object/from16 v36, v14

    .line 355
    .line 356
    move-object/from16 v35, v25

    .line 357
    .line 358
    move-object/from16 v37, v33

    .line 359
    .line 360
    :goto_f
    move-object/from16 v25, v9

    .line 361
    .line 362
    goto/16 :goto_13

    .line 363
    .line 364
    :cond_f
    if-nez v11, :cond_10

    .line 365
    .line 366
    :try_start_9
    const-string v11, ""
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 367
    .line 368
    :cond_10
    move-object/from16 v36, v14

    .line 369
    .line 370
    move-object/from16 v23, v15

    .line 371
    .line 372
    move-object/from16 v35, v25

    .line 373
    .line 374
    move-object/from16 v37, v33

    .line 375
    .line 376
    move-object v15, v7

    .line 377
    move v14, v8

    .line 378
    move-object/from16 v25, v9

    .line 379
    .line 380
    move-object v7, v11

    .line 381
    move-wide/from16 v8, v19

    .line 382
    .line 383
    move-wide/from16 v19, v21

    .line 384
    .line 385
    move-object/from16 v11, p3

    .line 386
    .line 387
    move/from16 v22, p4

    .line 388
    .line 389
    move-object/from16 v21, p5

    .line 390
    .line 391
    goto :goto_10

    .line 392
    :catchall_1
    move-exception v0

    .line 393
    move-object/from16 v25, v9

    .line 394
    .line 395
    move-object v8, v14

    .line 396
    move-object/from16 v11, v31

    .line 397
    .line 398
    move-object/from16 v4, v33

    .line 399
    .line 400
    goto/16 :goto_17

    .line 401
    .line 402
    :goto_10
    :try_start_a
    invoke-virtual/range {v2 .. v24}, Lׅ/am1;->A(Lׅ/ok1;Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;IILjava/lang/String;JZJLjava/lang/Object;ILjava/lang/String;I)I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    if-eq v6, v1, :cond_12

    .line 407
    .line 408
    const/4 v15, 0x2

    .line 409
    if-eq v6, v15, :cond_11

    .line 410
    .line 411
    goto :goto_13

    .line 412
    :cond_11
    move-object/from16 v3, p1

    .line 413
    .line 414
    move-object/from16 v9, v25

    .line 415
    .line 416
    move-object/from16 v12, v35

    .line 417
    .line 418
    move-object/from16 v14, v36

    .line 419
    .line 420
    move-object/from16 v6, v37

    .line 421
    .line 422
    const/4 v8, 0x3

    .line 423
    const/4 v11, -0x1

    .line 424
    const/16 v18, 0x0

    .line 425
    .line 426
    goto/16 :goto_3

    .line 427
    .line 428
    :cond_12
    move-object/from16 v1, v26

    .line 429
    .line 430
    move-object/from16 v8, v36

    .line 431
    .line 432
    move-object/from16 v4, v37

    .line 433
    .line 434
    goto :goto_15

    .line 435
    :catchall_2
    move-exception v0

    .line 436
    :goto_11
    move-object/from16 v11, v31

    .line 437
    .line 438
    move-object/from16 v8, v36

    .line 439
    .line 440
    :goto_12
    move-object/from16 v4, v37

    .line 441
    .line 442
    goto/16 :goto_17

    .line 443
    .line 444
    :catchall_3
    move-exception v0

    .line 445
    move-object/from16 v25, v9

    .line 446
    .line 447
    move-object/from16 v36, v14

    .line 448
    .line 449
    move-object/from16 v37, v33

    .line 450
    .line 451
    goto :goto_11

    .line 452
    :catchall_4
    move-exception v0

    .line 453
    move-object/from16 v37, v6

    .line 454
    .line 455
    move-object/from16 v25, v9

    .line 456
    .line 457
    move-object/from16 v36, v14

    .line 458
    .line 459
    goto :goto_11

    .line 460
    :goto_13
    move-object/from16 v3, p1

    .line 461
    .line 462
    move-object/from16 v9, v25

    .line 463
    .line 464
    move-object/from16 v12, v35

    .line 465
    .line 466
    move-object/from16 v14, v36

    .line 467
    .line 468
    move-object/from16 v6, v37

    .line 469
    .line 470
    const/4 v8, 0x3

    .line 471
    const/4 v11, -0x1

    .line 472
    goto/16 :goto_3

    .line 473
    .line 474
    :catch_2
    move-exception v0

    .line 475
    move-object/from16 v37, v6

    .line 476
    .line 477
    move-object/from16 v25, v9

    .line 478
    .line 479
    move-object/from16 v35, v12

    .line 480
    .line 481
    move-object/from16 v36, v14

    .line 482
    .line 483
    goto :goto_14

    .line 484
    :cond_13
    move-object/from16 v25, v9

    .line 485
    .line 486
    move-object/from16 v35, v12

    .line 487
    .line 488
    move-object v4, v6

    .line 489
    move-object v8, v14

    .line 490
    move-object/from16 v1, v35

    .line 491
    .line 492
    goto :goto_15

    .line 493
    :goto_14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 494
    .line 495
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 496
    .line 497
    .line 498
    move-object/from16 v3, v30

    .line 499
    .line 500
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 501
    .line 502
    .line 503
    move-object/from16 v8, v36

    .line 504
    .line 505
    :try_start_b
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 512
    move-object/from16 v4, v37

    .line 513
    .line 514
    :try_start_c
    invoke-static {v4, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 515
    .line 516
    .line 517
    move-object/from16 v1, v27

    .line 518
    .line 519
    :goto_15
    :try_start_d
    invoke-interface/range {v25 .. v25}, Landroid/database/Cursor;->close()V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_3

    .line 520
    .line 521
    .line 522
    goto :goto_16

    .line 523
    :catch_3
    move-exception v0

    .line 524
    new-instance v3, Ljava/lang/StringBuilder;

    .line 525
    .line 526
    move-object/from16 v11, v31

    .line 527
    .line 528
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v3

    .line 538
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 539
    .line 540
    .line 541
    move-object/from16 v12, v35

    .line 542
    .line 543
    if-ne v1, v12, :cond_14

    .line 544
    .line 545
    goto :goto_1a

    .line 546
    :cond_14
    :goto_16
    move-object/from16 v27, v1

    .line 547
    .line 548
    goto :goto_1a

    .line 549
    :catchall_5
    move-exception v0

    .line 550
    goto/16 :goto_6

    .line 551
    .line 552
    :catchall_6
    move-exception v0

    .line 553
    move-object/from16 v11, v31

    .line 554
    .line 555
    goto :goto_12

    .line 556
    :goto_17
    :try_start_e
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 557
    :catchall_7
    move-exception v0

    .line 558
    move-object v1, v0

    .line 559
    :try_start_f
    invoke-interface/range {v25 .. v25}, Landroid/database/Cursor;->close()V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_4

    .line 560
    .line 561
    .line 562
    goto :goto_18

    .line 563
    :catch_4
    move-exception v0

    .line 564
    new-instance v3, Ljava/lang/StringBuilder;

    .line 565
    .line 566
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 573
    .line 574
    .line 575
    move-result-object v3

    .line 576
    invoke-static {v4, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 577
    .line 578
    .line 579
    :goto_18
    throw v1

    .line 580
    :goto_19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 581
    .line 582
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    .line 588
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v1

    .line 592
    invoke-static {v4, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 593
    .line 594
    .line 595
    :goto_1a
    return-object v27

    .line 596
    :cond_15
    move-object v8, v14

    .line 597
    move-object/from16 v3, v30

    .line 598
    .line 599
    move-object/from16 v11, v31

    .line 600
    .line 601
    :try_start_10
    const-string v14, "r"

    .line 602
    .line 603
    invoke-virtual {v13, v8, v14}, Landroid/content/ContentProviderClient;->openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    .line 604
    .line 605
    .line 606
    move-result-object v30
    :try_end_10
    .catch Ljava/lang/NullPointerException; {:try_start_10 .. :try_end_10} :catch_9
    .catch Ljava/io/FileNotFoundException; {:try_start_10 .. :try_end_10} :catch_8
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_7

    .line 607
    if-nez v30, :cond_16

    .line 608
    .line 609
    move-object/from16 v4, p1

    .line 610
    .line 611
    move-object/from16 v25, v6

    .line 612
    .line 613
    move-object/from16 v35, v12

    .line 614
    .line 615
    goto/16 :goto_29

    .line 616
    .line 617
    :cond_16
    :try_start_11
    invoke-virtual/range {v30 .. v30}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 618
    .line 619
    .line 620
    move-result v3

    .line 621
    invoke-static {v3}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->B(I)J

    .line 622
    .line 623
    .line 624
    move-result-wide v13
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    .line 625
    cmp-long v3, v13, v28

    .line 626
    .line 627
    if-eqz v3, :cond_1e

    .line 628
    .line 629
    :try_start_12
    iget-object v3, v2, Lׅ/am1;->О:Lcom/maxmpz/audioplayer/scanner/folder/Dirent;

    .line 630
    .line 631
    move/from16 v18, v7

    .line 632
    .line 633
    :goto_1b
    invoke-static {v13, v14, v3}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->А(JLcom/maxmpz/audioplayer/scanner/folder/Dirent;)I

    .line 634
    .line 635
    .line 636
    move-result v6

    .line 637
    if-ne v6, v1, :cond_1c

    .line 638
    .line 639
    move v7, v6

    .line 640
    iget-object v6, v3, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;->d_name:Ljava/lang/String;

    .line 641
    .line 642
    invoke-static {v6}, Lׅ/am1;->В(Ljava/lang/String;)Z

    .line 643
    .line 644
    .line 645
    move-result v15

    .line 646
    if-nez v15, :cond_18

    .line 647
    .line 648
    :cond_17
    move-object/from16 v31, v3

    .line 649
    .line 650
    move-object/from16 v17, v4

    .line 651
    .line 652
    move-object/from16 v36, v8

    .line 653
    .line 654
    move-object/from16 v29, v9

    .line 655
    .line 656
    move-object/from16 v38, v11

    .line 657
    .line 658
    move-object/from16 v35, v12

    .line 659
    .line 660
    move-wide/from16 v33, v13

    .line 661
    .line 662
    move-object/from16 v4, p1

    .line 663
    .line 664
    goto/16 :goto_1e

    .line 665
    .line 666
    :cond_18
    iget v15, v3, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;->st_mode:I

    .line 667
    .line 668
    const v16, 0x8000

    .line 669
    .line 670
    .line 671
    and-int v16, v15, v16

    .line 672
    .line 673
    if-eqz v16, :cond_19

    .line 674
    .line 675
    const/4 v10, 0x0

    .line 676
    goto :goto_1c

    .line 677
    :cond_19
    and-int/lit16 v15, v15, 0x4000

    .line 678
    .line 679
    if-eqz v15, :cond_17

    .line 680
    .line 681
    const/4 v10, 0x1

    .line 682
    :goto_1c
    iget-object v15, v2, Lׅ/am1;->O:Ljava/lang/StringBuilder;

    .line 683
    .line 684
    const/4 v1, 0x0

    .line 685
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 686
    .line 687
    .line 688
    move-object/from16 v1, p3

    .line 689
    .line 690
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    invoke-static {v15}, Lׅ/vp0;->o(Ljava/lang/StringBuilder;)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 697
    .line 698
    .line 699
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v15

    .line 703
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    .line 704
    .line 705
    .line 706
    move-object/from16 v36, v8

    .line 707
    .line 708
    move-object/from16 v16, v9

    .line 709
    .line 710
    :try_start_13
    iget-wide v8, v3, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;->st_mtime:J

    .line 711
    .line 712
    move-object/from16 v17, v4

    .line 713
    .line 714
    move/from16 v19, v5

    .line 715
    .line 716
    iget-wide v4, v3, Lcom/maxmpz/audioplayer/scanner/folder/Dirent;->st_size:J
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 717
    .line 718
    const/16 v23, 0x0

    .line 719
    .line 720
    const/16 v24, 0x0

    .line 721
    .line 722
    move-object/from16 v35, v12

    .line 723
    .line 724
    const/4 v12, 0x0

    .line 725
    move-wide/from16 v20, v13

    .line 726
    .line 727
    const/4 v13, 0x0

    .line 728
    const/4 v14, 0x0

    .line 729
    move-object/from16 v31, v11

    .line 730
    .line 731
    move-object v11, v15

    .line 732
    const/4 v15, 0x0

    .line 733
    move-object/from16 v22, v16

    .line 734
    .line 735
    move-wide/from16 v33, v20

    .line 736
    .line 737
    move-wide/from16 v39, v4

    .line 738
    .line 739
    move-object/from16 v4, v17

    .line 740
    .line 741
    move/from16 v5, v19

    .line 742
    .line 743
    move-wide/from16 v19, v39

    .line 744
    .line 745
    const-wide/16 v16, 0x0

    .line 746
    .line 747
    move/from16 v21, v7

    .line 748
    .line 749
    move-object v7, v6

    .line 750
    move/from16 v1, v21

    .line 751
    .line 752
    move-object/from16 v29, v22

    .line 753
    .line 754
    move-object/from16 v38, v31

    .line 755
    .line 756
    move/from16 v22, p4

    .line 757
    .line 758
    move-object/from16 v21, p5

    .line 759
    .line 760
    move-object/from16 v31, v3

    .line 761
    .line 762
    move-object/from16 v3, p1

    .line 763
    .line 764
    :try_start_14
    invoke-virtual/range {v2 .. v24}, Lׅ/am1;->A(Lׅ/ok1;Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;IILjava/lang/String;JZJLjava/lang/Object;ILjava/lang/String;I)I

    .line 765
    .line 766
    .line 767
    move-result v6
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    .line 768
    move-object/from16 v17, v4

    .line 769
    .line 770
    move-object v4, v3

    .line 771
    const/4 v3, 0x1

    .line 772
    if-eq v6, v3, :cond_1b

    .line 773
    .line 774
    const/4 v15, 0x2

    .line 775
    if-eq v6, v15, :cond_1a

    .line 776
    .line 777
    goto :goto_1e

    .line 778
    :cond_1a
    move-object/from16 v10, p2

    .line 779
    .line 780
    move-object/from16 v4, v17

    .line 781
    .line 782
    move-object/from16 v9, v29

    .line 783
    .line 784
    move-object/from16 v3, v31

    .line 785
    .line 786
    move-wide/from16 v13, v33

    .line 787
    .line 788
    move-object/from16 v12, v35

    .line 789
    .line 790
    move-object/from16 v8, v36

    .line 791
    .line 792
    move-object/from16 v11, v38

    .line 793
    .line 794
    const/4 v1, 0x1

    .line 795
    const/16 v18, 0x0

    .line 796
    .line 797
    goto/16 :goto_1b

    .line 798
    .line 799
    :cond_1b
    move-object/from16 v3, v29

    .line 800
    .line 801
    goto :goto_1f

    .line 802
    :catchall_8
    move-exception v0

    .line 803
    move-object v4, v3

    .line 804
    goto :goto_21

    .line 805
    :catchall_9
    move-exception v0

    .line 806
    move-object/from16 v4, p1

    .line 807
    .line 808
    :goto_1d
    move-object/from16 v38, v11

    .line 809
    .line 810
    move-wide/from16 v33, v13

    .line 811
    .line 812
    goto :goto_21

    .line 813
    :catchall_a
    move-exception v0

    .line 814
    move-object/from16 v4, p1

    .line 815
    .line 816
    move-object/from16 v36, v8

    .line 817
    .line 818
    goto :goto_1d

    .line 819
    :goto_1e
    move-object/from16 v10, p2

    .line 820
    .line 821
    move-object/from16 v4, v17

    .line 822
    .line 823
    move-object/from16 v9, v29

    .line 824
    .line 825
    move-object/from16 v3, v31

    .line 826
    .line 827
    move-wide/from16 v13, v33

    .line 828
    .line 829
    move-object/from16 v12, v35

    .line 830
    .line 831
    move-object/from16 v8, v36

    .line 832
    .line 833
    move-object/from16 v11, v38

    .line 834
    .line 835
    const/4 v1, 0x1

    .line 836
    goto/16 :goto_1b

    .line 837
    .line 838
    :cond_1c
    move-object/from16 v4, p1

    .line 839
    .line 840
    move v1, v6

    .line 841
    move-object/from16 v36, v8

    .line 842
    .line 843
    move-object/from16 v29, v9

    .line 844
    .line 845
    move-object/from16 v38, v11

    .line 846
    .line 847
    move-object/from16 v35, v12

    .line 848
    .line 849
    move-wide/from16 v33, v13

    .line 850
    .line 851
    move-object v3, v0

    .line 852
    :goto_1f
    if-ne v3, v0, :cond_1d

    .line 853
    .line 854
    const/4 v10, -0x1

    .line 855
    if-ne v1, v10, :cond_1d

    .line 856
    .line 857
    move-object/from16 v6, v25

    .line 858
    .line 859
    goto :goto_20

    .line 860
    :cond_1d
    move-object v6, v3

    .line 861
    :goto_20
    :try_start_15
    invoke-static/range {v33 .. v34}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->В(J)V

    .line 862
    .line 863
    .line 864
    goto :goto_22

    .line 865
    :catchall_b
    move-exception v0

    .line 866
    move-object/from16 v14, v36

    .line 867
    .line 868
    move-object/from16 v11, v38

    .line 869
    .line 870
    goto :goto_23

    .line 871
    :goto_21
    invoke-static/range {v33 .. v34}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->В(J)V

    .line 872
    .line 873
    .line 874
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_b

    .line 875
    :cond_1e
    move-object/from16 v4, p1

    .line 876
    .line 877
    move-object/from16 v36, v8

    .line 878
    .line 879
    move-object/from16 v29, v9

    .line 880
    .line 881
    move-object/from16 v38, v11

    .line 882
    .line 883
    move-object/from16 v35, v12

    .line 884
    .line 885
    :goto_22
    :try_start_16
    invoke-virtual/range {v30 .. v30}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_5

    .line 886
    .line 887
    .line 888
    goto/16 :goto_27

    .line 889
    .line 890
    :catch_5
    move-exception v0

    .line 891
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 892
    .line 893
    new-instance v3, Ljava/lang/StringBuilder;

    .line 894
    .line 895
    move-object/from16 v11, v38

    .line 896
    .line 897
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    move-object/from16 v14, v36

    .line 901
    .line 902
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 903
    .line 904
    .line 905
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v3

    .line 909
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 910
    .line 911
    .line 912
    const/4 v3, 0x1

    .line 913
    iput-boolean v3, v4, Lׅ/ok1;->А:Z

    .line 914
    .line 915
    move-object/from16 v9, v29

    .line 916
    .line 917
    if-eq v6, v9, :cond_1f

    .line 918
    .line 919
    goto :goto_29

    .line 920
    :catchall_c
    move-exception v0

    .line 921
    move-object/from16 v4, p1

    .line 922
    .line 923
    move-object v14, v8

    .line 924
    :goto_23
    :try_start_17
    throw v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_d

    .line 925
    :catchall_d
    move-exception v0

    .line 926
    move-object v1, v0

    .line 927
    :try_start_18
    invoke-virtual/range {v30 .. v30}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_6

    .line 928
    .line 929
    .line 930
    goto :goto_24

    .line 931
    :catch_6
    move-exception v0

    .line 932
    iget-object v3, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 933
    .line 934
    new-instance v5, Ljava/lang/StringBuilder;

    .line 935
    .line 936
    invoke-direct {v5, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 937
    .line 938
    .line 939
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 940
    .line 941
    .line 942
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 943
    .line 944
    .line 945
    move-result-object v5

    .line 946
    invoke-static {v3, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 947
    .line 948
    .line 949
    const/4 v3, 0x1

    .line 950
    iput-boolean v3, v4, Lׅ/ok1;->А:Z

    .line 951
    .line 952
    :goto_24
    throw v1

    .line 953
    :catch_7
    move-exception v0

    .line 954
    move-object/from16 v4, p1

    .line 955
    .line 956
    move-object v14, v8

    .line 957
    move-object/from16 v35, v12

    .line 958
    .line 959
    goto :goto_25

    .line 960
    :catch_8
    move-exception v0

    .line 961
    move-object/from16 v4, p1

    .line 962
    .line 963
    move-object/from16 v35, v12

    .line 964
    .line 965
    goto :goto_26

    .line 966
    :catch_9
    move-exception v0

    .line 967
    move-object/from16 v4, p1

    .line 968
    .line 969
    move-object/from16 v35, v12

    .line 970
    .line 971
    goto :goto_28

    .line 972
    :goto_25
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 973
    .line 974
    new-instance v5, Ljava/lang/StringBuilder;

    .line 975
    .line 976
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 980
    .line 981
    .line 982
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 983
    .line 984
    .line 985
    move-result-object v3

    .line 986
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 987
    .line 988
    .line 989
    goto :goto_29

    .line 990
    :goto_26
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 991
    .line 992
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 997
    .line 998
    .line 999
    :cond_1f
    :goto_27
    move-object/from16 v25, v6

    .line 1000
    .line 1001
    goto :goto_29

    .line 1002
    :goto_28
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 1003
    .line 1004
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v0

    .line 1008
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1009
    .line 1010
    .line 1011
    goto :goto_27

    .line 1012
    :goto_29
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Enum;->ordinal()I

    .line 1013
    .line 1014
    .line 1015
    move-result v0

    .line 1016
    if-eqz v0, :cond_24

    .line 1017
    .line 1018
    const/4 v3, 0x1

    .line 1019
    if-eq v0, v3, :cond_23

    .line 1020
    .line 1021
    const/4 v15, 0x2

    .line 1022
    if-eq v0, v15, :cond_21

    .line 1023
    .line 1024
    const/4 v8, 0x3

    .line 1025
    if-ne v0, v8, :cond_20

    .line 1026
    .line 1027
    goto :goto_2a

    .line 1028
    :cond_20
    new-instance v0, Lׅ/zm;

    .line 1029
    .line 1030
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1031
    .line 1032
    .line 1033
    throw v0

    .line 1034
    :cond_21
    iput-boolean v3, v4, Lׅ/ok1;->А:Z

    .line 1035
    .line 1036
    iget-object v0, v2, Lׅ/am1;->A:Lׅ/ll1;

    .line 1037
    .line 1038
    if-eqz v0, :cond_22

    .line 1039
    .line 1040
    invoke-virtual {v0}, Lׅ/ll1;->А()Z

    .line 1041
    .line 1042
    .line 1043
    move-result v0

    .line 1044
    if-eqz v0, :cond_25

    .line 1045
    .line 1046
    :cond_22
    invoke-virtual/range {p0 .. p5}, Lׅ/am1;->X(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lׅ/bu;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v26

    .line 1050
    goto :goto_2a

    .line 1051
    :cond_23
    move-object/from16 v26, v27

    .line 1052
    .line 1053
    goto :goto_2a

    .line 1054
    :cond_24
    move-object/from16 v26, v35

    .line 1055
    .line 1056
    :cond_25
    :goto_2a
    return-object v26

    .line 1057
    :catch_a
    move-exception v0

    .line 1058
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 1059
    .line 1060
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1061
    .line 1062
    const-string v4, "scanSAFDirImpl FAIL client allowedUri="

    .line 1063
    .line 1064
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v3

    .line 1074
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1075
    .line 1076
    .line 1077
    return-object v27

    .line 1078
    :catch_b
    move-exception v0

    .line 1079
    iget-object v1, v2, Lׅ/am1;->р:Ljava/lang/String;

    .line 1080
    .line 1081
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1082
    .line 1083
    const-string v4, "scanSAFDirImpl FAIL child documents uri allowedUri="

    .line 1084
    .line 1085
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1089
    .line 1090
    .line 1091
    const-string v4, " docId="

    .line 1092
    .line 1093
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    .line 1096
    move-object/from16 v4, p3

    .line 1097
    .line 1098
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v3

    .line 1105
    invoke-static {v1, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1106
    .line 1107
    .line 1108
    return-object v27
.end method

.method public final endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lׅ/kl1;->y:Lׅ/kl1;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v1, "Native one-level scan unexpectedly called endDirectory path="

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, " context="

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p2, p0, Lׅ/am1;->р:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    return p1
.end method

.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p14

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lׅ/am1;->А(Ljava/lang/Object;)Lׅ/nl1;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    return v1

    .line 13
    :cond_0
    iget-object v2, v0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 14
    .line 15
    iget-object v1, v1, Lׅ/nl1;->А:Ljava/lang/Object;

    .line 16
    .line 17
    move-object/from16 v3, p1

    .line 18
    .line 19
    move/from16 v4, p2

    .line 20
    .line 21
    move/from16 v5, p3

    .line 22
    .line 23
    move/from16 v6, p4

    .line 24
    .line 25
    move-wide/from16 v7, p5

    .line 26
    .line 27
    move-wide/from16 v9, p7

    .line 28
    .line 29
    move-wide/from16 v11, p9

    .line 30
    .line 31
    move-object/from16 v13, p11

    .line 32
    .line 33
    move-object/from16 v14, p12

    .line 34
    .line 35
    move-object/from16 v15, p13

    .line 36
    .line 37
    move-object/from16 v16, v1

    .line 38
    .line 39
    invoke-interface/range {v2 .. v16}, Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;->fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    return v1
.end method

.method public final run()V
    .locals 15

    .line 1
    sget-object v7, Lׅ/kl1;->x:Lׅ/kl1;

    .line 2
    .line 3
    sget-object v8, Lׅ/kl1;->y:Lׅ/kl1;

    .line 4
    .line 5
    const-string v9, "Failed scan worker teardown"

    .line 6
    .line 7
    const-string v10, "Failed scan worker release"

    .line 8
    .line 9
    iget-object v11, p0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 10
    .line 11
    iget-object v12, p0, Lׅ/am1;->р:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v13, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 14
    .line 15
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    :try_start_0
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V

    .line 23
    .line 24
    .line 25
    instance-of v2, v11, Lׅ/hv0;

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    move-object v2, v11

    .line 30
    check-cast v2, Lׅ/hv0;

    .line 31
    .line 32
    check-cast v2, Lcom/maxmpz/audioplayer/scanner/folder/В;

    .line 33
    .line 34
    iget-object v3, v2, Lcom/maxmpz/audioplayer/scanner/folder/В;->g:Ljava/lang/ThreadLocal;

    .line 35
    .line 36
    new-instance v4, Lׅ/eu;

    .line 37
    .line 38
    iget-object v2, v2, Lcom/maxmpz/audioplayer/scanner/folder/В;->С:Landroid/database/sqlite/SQLiteDatabase;

    .line 39
    .line 40
    invoke-direct {v4, v2}, Lׅ/eu;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto/16 :goto_b

    .line 49
    .line 50
    :cond_0
    :goto_0
    invoke-virtual {v13}, Lׅ/ll1;->x()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    move-object v14, v2

    .line 55
    check-cast v14, Lׅ/ql1;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    if-nez v14, :cond_1

    .line 58
    .line 59
    :try_start_1
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 65
    .line 66
    .line 67
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 68
    .line 69
    .line 70
    :goto_1
    instance-of v0, v11, Lׅ/hv0;

    .line 71
    .line 72
    if-eqz v0, :cond_a

    .line 73
    .line 74
    :try_start_2
    check-cast v11, Lׅ/hv0;

    .line 75
    .line 76
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;

    .line 77
    .line 78
    :goto_2
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/scanner/folder/В;->X()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 79
    .line 80
    .line 81
    goto/16 :goto_10

    .line 82
    .line 83
    :catchall_2
    move-exception v0

    .line 84
    invoke-static {v12, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 85
    .line 86
    .line 87
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_10

    .line 91
    .line 92
    :cond_1
    :try_start_3
    invoke-virtual {v13}, Lׅ/ll1;->А()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_2

    .line 97
    .line 98
    goto/16 :goto_6

    .line 99
    .line 100
    :cond_2
    instance-of v2, v14, Lׅ/ol1;

    .line 101
    .line 102
    if-eqz v2, :cond_3

    .line 103
    .line 104
    move-object v2, v14

    .line 105
    check-cast v2, Lׅ/ol1;

    .line 106
    .line 107
    iget-object v2, v2, Lׅ/ol1;->В:Lׅ/ok1;

    .line 108
    .line 109
    move-object v3, v14

    .line 110
    check-cast v3, Lׅ/ol1;

    .line 111
    .line 112
    iget-object v3, v3, Lׅ/ol1;->B:Ljava/lang/String;

    .line 113
    .line 114
    move-object v4, v14

    .line 115
    check-cast v4, Lׅ/ol1;

    .line 116
    .line 117
    iget-object v4, v4, Lׅ/ol1;->А:Ljava/lang/String;

    .line 118
    .line 119
    move-object v5, v14

    .line 120
    check-cast v5, Lׅ/ol1;

    .line 121
    .line 122
    iget v5, v5, Lׅ/ol1;->A:I

    .line 123
    .line 124
    move-object v6, v14

    .line 125
    check-cast v6, Lׅ/ol1;

    .line 126
    .line 127
    iget-object v6, v6, Lׅ/ol1;->х:Ljava/lang/Object;

    .line 128
    .line 129
    move-object v1, p0

    .line 130
    invoke-virtual/range {v1 .. v6}, Lׅ/am1;->X(Lׅ/ok1;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lׅ/bu;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    goto :goto_3

    .line 135
    :catchall_3
    move-exception v0

    .line 136
    goto/16 :goto_7

    .line 137
    .line 138
    :cond_3
    instance-of v2, v14, Lׅ/nl1;

    .line 139
    .line 140
    if-eqz v2, :cond_9

    .line 141
    .line 142
    move-object v2, v14

    .line 143
    check-cast v2, Lׅ/nl1;

    .line 144
    .line 145
    invoke-virtual {p0, v2}, Lׅ/am1;->Х(Lׅ/nl1;)Lׅ/bu;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    :goto_3
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_6

    .line 154
    .line 155
    if-eq v2, v0, :cond_6

    .line 156
    .line 157
    const/4 v3, 0x2

    .line 158
    if-eq v2, v3, :cond_8

    .line 159
    .line 160
    const/4 v3, 0x3

    .line 161
    if-eq v2, v3, :cond_6

    .line 162
    .line 163
    const/4 v3, 0x4

    .line 164
    if-eq v2, v3, :cond_5

    .line 165
    .line 166
    const/4 v3, 0x5

    .line 167
    if-ne v2, v3, :cond_4

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_4
    new-instance v0, Lׅ/zm;

    .line 171
    .line 172
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 173
    .line 174
    .line 175
    throw v0
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 176
    :cond_5
    :try_start_4
    invoke-virtual {v13}, Lׅ/ll1;->B()V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 177
    .line 178
    .line 179
    :try_start_5
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :catchall_4
    move-exception v0

    .line 184
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 185
    .line 186
    .line 187
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 188
    .line 189
    .line 190
    :goto_4
    instance-of v0, v11, Lׅ/hv0;

    .line 191
    .line 192
    if-eqz v0, :cond_a

    .line 193
    .line 194
    :try_start_6
    check-cast v11, Lׅ/hv0;

    .line 195
    .line 196
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_6
    :try_start_7
    invoke-virtual {v13}, Lׅ/ll1;->А()Z

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    if-nez v2, :cond_7

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_7
    invoke-virtual {v14}, Lׅ/ql1;->В()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v14}, Lׅ/ql1;->B()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {p0, v3, v2}, Lׅ/am1;->B(Ljava/lang/Object;Ljava/lang/String;)Z

    .line 215
    .line 216
    .line 217
    move-result v2
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 218
    if-nez v2, :cond_8

    .line 219
    .line 220
    :try_start_8
    invoke-virtual {v13}, Lׅ/ll1;->B()V
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 221
    .line 222
    .line 223
    :try_start_9
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 224
    .line 225
    .line 226
    goto :goto_5

    .line 227
    :catchall_5
    move-exception v0

    .line 228
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 229
    .line 230
    .line 231
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 232
    .line 233
    .line 234
    :goto_5
    instance-of v0, v11, Lׅ/hv0;

    .line 235
    .line 236
    if-eqz v0, :cond_a

    .line 237
    .line 238
    :try_start_a
    check-cast v11, Lׅ/hv0;

    .line 239
    .line 240
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 241
    .line 242
    goto/16 :goto_2

    .line 243
    .line 244
    :cond_8
    :goto_6
    :try_start_b
    invoke-virtual {v13}, Lׅ/ll1;->B()V
    :try_end_b
    .catch Ljava/lang/InterruptedException; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 245
    .line 246
    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :cond_9
    :try_start_c
    new-instance v0, Lׅ/zm;

    .line 250
    .line 251
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 252
    .line 253
    .line 254
    throw v0
    :try_end_c
    .catch Ljava/lang/InterruptedException; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 255
    :goto_7
    :try_start_d
    invoke-virtual {v14}, Lׅ/ql1;->В()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    new-instance v3, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v4, "Failed scan worker job dir="

    .line 265
    .line 266
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-static {v12, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 277
    .line 278
    .line 279
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 280
    .line 281
    .line 282
    :try_start_e
    invoke-virtual {v13}, Lׅ/ll1;->B()V
    :try_end_e
    .catch Ljava/lang/InterruptedException; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 283
    .line 284
    .line 285
    :try_start_f
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 286
    .line 287
    .line 288
    goto :goto_8

    .line 289
    :catchall_6
    move-exception v0

    .line 290
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 291
    .line 292
    .line 293
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 294
    .line 295
    .line 296
    :goto_8
    instance-of v0, v11, Lׅ/hv0;

    .line 297
    .line 298
    if-eqz v0, :cond_a

    .line 299
    .line 300
    :try_start_10
    check-cast v11, Lׅ/hv0;

    .line 301
    .line 302
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 303
    .line 304
    goto/16 :goto_2

    .line 305
    .line 306
    :catchall_7
    move-exception v0

    .line 307
    goto :goto_a

    .line 308
    :catch_0
    :try_start_11
    invoke-virtual {v13, v7}, Lׅ/ll1;->В(Lׅ/kl1;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_7

    .line 309
    .line 310
    .line 311
    :try_start_12
    invoke-virtual {v13}, Lׅ/ll1;->B()V
    :try_end_12
    .catch Ljava/lang/InterruptedException; {:try_start_12 .. :try_end_12} :catch_1
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 312
    .line 313
    .line 314
    :try_start_13
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 315
    .line 316
    .line 317
    goto :goto_9

    .line 318
    :catchall_8
    move-exception v0

    .line 319
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 320
    .line 321
    .line 322
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 323
    .line 324
    .line 325
    :goto_9
    instance-of v0, v11, Lׅ/hv0;

    .line 326
    .line 327
    if-eqz v0, :cond_a

    .line 328
    .line 329
    :try_start_14
    check-cast v11, Lׅ/hv0;

    .line 330
    .line 331
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 332
    .line 333
    goto/16 :goto_2

    .line 334
    .line 335
    :goto_a
    :try_start_15
    invoke-virtual {v13}, Lׅ/ll1;->B()V

    .line 336
    .line 337
    .line 338
    throw v0
    :try_end_15
    .catch Ljava/lang/InterruptedException; {:try_start_15 .. :try_end_15} :catch_1
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    .line 339
    :goto_b
    :try_start_16
    const-string v2, "Failed scan worker lifecycle"

    .line 340
    .line 341
    invoke-static {v12, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 342
    .line 343
    .line 344
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a

    .line 345
    .line 346
    .line 347
    :try_start_17
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_9

    .line 348
    .line 349
    .line 350
    goto :goto_c

    .line 351
    :catchall_9
    move-exception v0

    .line 352
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 353
    .line 354
    .line 355
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 356
    .line 357
    .line 358
    :goto_c
    instance-of v0, v11, Lׅ/hv0;

    .line 359
    .line 360
    if-eqz v0, :cond_a

    .line 361
    .line 362
    :goto_d
    :try_start_18
    check-cast v11, Lׅ/hv0;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_2

    .line 363
    .line 364
    goto :goto_f

    .line 365
    :catchall_a
    move-exception v0

    .line 366
    move-object v2, v0

    .line 367
    goto :goto_11

    .line 368
    :catch_1
    :try_start_19
    invoke-virtual {v13, v7}, Lׅ/ll1;->В(Lׅ/kl1;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_a

    .line 369
    .line 370
    .line 371
    :try_start_1a
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_b

    .line 372
    .line 373
    .line 374
    goto :goto_e

    .line 375
    :catchall_b
    move-exception v0

    .line 376
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 377
    .line 378
    .line 379
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 380
    .line 381
    .line 382
    :goto_e
    instance-of v0, v11, Lׅ/hv0;

    .line 383
    .line 384
    if-eqz v0, :cond_a

    .line 385
    .line 386
    goto :goto_d

    .line 387
    :goto_f
    :try_start_1b
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_2

    .line 388
    .line 389
    goto/16 :goto_2

    .line 390
    .line 391
    :cond_a
    :goto_10
    return-void

    .line 392
    :goto_11
    :try_start_1c
    invoke-virtual {p0}, Lׅ/am1;->х()V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_c

    .line 393
    .line 394
    .line 395
    goto :goto_12

    .line 396
    :catchall_c
    move-exception v0

    .line 397
    invoke-static {v12, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 398
    .line 399
    .line 400
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 401
    .line 402
    .line 403
    :goto_12
    instance-of v0, v11, Lׅ/hv0;

    .line 404
    .line 405
    if-eqz v0, :cond_b

    .line 406
    .line 407
    :try_start_1d
    check-cast v11, Lׅ/hv0;

    .line 408
    .line 409
    check-cast v11, Lcom/maxmpz/audioplayer/scanner/folder/В;

    .line 410
    .line 411
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/scanner/folder/В;->X()V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_d

    .line 412
    .line 413
    .line 414
    goto :goto_13

    .line 415
    :catchall_d
    move-exception v0

    .line 416
    invoke-static {v12, v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 417
    .line 418
    .line 419
    invoke-virtual {v13, v8}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 420
    .line 421
    .line 422
    :cond_b
    :goto_13
    throw v2
.end method

.method public final startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_1

    .line 7
    .line 8
    :cond_0
    move-object/from16 v2, p7

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lׅ/am1;->А(Ljava/lang/Object;)Lׅ/nl1;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_1
    iget-object v3, p0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 19
    .line 20
    iget-object v10, v2, Lׅ/nl1;->А:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v4, p1

    .line 23
    move-object v5, p2

    .line 24
    move-object v6, p3

    .line 25
    move-wide v7, p4

    .line 26
    move/from16 v9, p6

    .line 27
    .line 28
    invoke-interface/range {v3 .. v10}, Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;->startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {v1}, Lׅ/ll1;->А()Z

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    if-nez p3, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    if-nez p2, :cond_4

    .line 40
    .line 41
    invoke-virtual {p0, v0, p1}, Lׅ/am1;->B(Ljava/lang/Object;Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    sget-object p1, Lׅ/mr;->С:Ljava/lang/Object;

    .line 49
    .line 50
    return-object p1

    .line 51
    :cond_4
    new-instance p3, Lׅ/nl1;

    .line 52
    .line 53
    iget v2, v2, Lׅ/nl1;->B:I

    .line 54
    .line 55
    const/4 v3, 0x1

    .line 56
    sub-int/2addr v2, v3

    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-direct {p3, v2, p2, p1, v5}, Lׅ/nl1;-><init>(ILjava/lang/Object;Ljava/lang/String;Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, p3}, Lׅ/ll1;->A(Lׅ/ql1;)Lׅ/sl1;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_d

    .line 70
    .line 71
    const/4 v6, 0x2

    .line 72
    if-eq v2, v3, :cond_6

    .line 73
    .line 74
    if-ne v2, v6, :cond_5

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    new-instance p1, Lׅ/zm;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 80
    .line 81
    .line 82
    throw p1

    .line 83
    :cond_6
    invoke-virtual {v1}, Lׅ/ll1;->А()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_7

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_7
    invoke-virtual {p0, p3}, Lׅ/am1;->Х(Lׅ/nl1;)Lׅ/bu;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_9

    .line 99
    .line 100
    if-eq v2, v6, :cond_8

    .line 101
    .line 102
    const/4 v3, 0x3

    .line 103
    if-eq v2, v3, :cond_9

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_8
    invoke-virtual {v1}, Lׅ/ll1;->А()Z

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    goto :goto_0

    .line 111
    :cond_9
    invoke-virtual {v1}, Lׅ/ll1;->А()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_a

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_a
    invoke-virtual {p0, p2, p1}, Lׅ/am1;->B(Ljava/lang/Object;Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_b

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_b
    invoke-virtual {v1}, Lׅ/ll1;->А()Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    :goto_0
    if-eqz v5, :cond_c

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_c
    :goto_1
    return-object v0

    .line 133
    :cond_d
    :goto_2
    return-object p3
.end method

.method public final А(Ljava/lang/Object;)Lׅ/nl1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/am1;->р:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    const-string p1, "Direct-FS callback without a coordinator"

    .line 9
    .line 10
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual {v2}, Lׅ/ll1;->А()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_1
    instance-of v3, p1, Lׅ/nl1;

    .line 22
    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    move-object v1, p1

    .line 26
    check-cast v1, Lׅ/nl1;

    .line 27
    .line 28
    :cond_2
    if-nez v1, :cond_3

    .line 29
    .line 30
    sget-object v3, Lׅ/kl1;->y:Lׅ/kl1;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v3, "Unexpected direct-FS callback context="

    .line 38
    .line 39
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    :cond_3
    return-object v1
.end method

.method public final Х(Lׅ/nl1;)Lׅ/bu;
    .locals 7

    .line 1
    sget-object v0, Lׅ/kl1;->y:Lׅ/kl1;

    .line 2
    .line 3
    sget-object v1, Lׅ/bu;->y:Lׅ/bu;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/am1;->A:Lׅ/ll1;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    iget-object v3, p0, Lׅ/am1;->Р:Lׅ/X;

    .line 11
    .line 12
    if-nez v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 15
    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_1
    iget-object v4, p1, Lׅ/nl1;->В:Ljava/lang/String;

    .line 19
    .line 20
    iget v5, p1, Lׅ/nl1;->B:I

    .line 21
    .line 22
    iget-object v3, v3, Lׅ/X;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 25
    .line 26
    sget-boolean v6, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->о:Z

    .line 27
    .line 28
    invoke-virtual {v3, v4, v5, p1, p0}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->B(Ljava/lang/String;ILׅ/nl1;Lׅ/am1;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne v3, v4, :cond_2

    .line 34
    .line 35
    sget-object p1, Lׅ/bu;->X:Lׅ/bu;

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    const/4 v5, 0x2

    .line 39
    if-ne v3, v5, :cond_3

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const/4 v5, 0x0

    .line 44
    :goto_0
    if-eqz v5, :cond_6

    .line 45
    .line 46
    iget-boolean v6, p1, Lׅ/nl1;->A:Z

    .line 47
    .line 48
    if-nez v6, :cond_6

    .line 49
    .line 50
    iget-object v0, p0, Lׅ/am1;->H:Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;

    .line 51
    .line 52
    instance-of v1, v0, Lׅ/ej;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    check-cast v0, Lׅ/ej;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    const/4 v0, 0x0

    .line 60
    :goto_1
    if-eqz v0, :cond_5

    .line 61
    .line 62
    iget-object p1, p1, Lׅ/nl1;->А:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Lׅ/zt;

    .line 65
    .line 66
    iput-boolean v4, p1, Lׅ/zt;->p:Z

    .line 67
    .line 68
    :cond_5
    sget-object p1, Lׅ/bu;->x:Lׅ/bu;

    .line 69
    .line 70
    return-object p1

    .line 71
    :cond_6
    if-ltz v3, :cond_7

    .line 72
    .line 73
    if-nez v5, :cond_7

    .line 74
    .line 75
    sget-object p1, Lׅ/bu;->B:Lׅ/bu;

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_7
    invoke-virtual {v2}, Lׅ/ll1;->А()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_8

    .line 83
    .line 84
    invoke-virtual {v2, v0}, Lׅ/ll1;->В(Lׅ/kl1;)V

    .line 85
    .line 86
    .line 87
    return-object v1

    .line 88
    :cond_8
    sget-object p1, Lׅ/bu;->K:Lׅ/bu;

    .line 89
    .line 90
    return-object p1
.end method

.method public final х()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lׅ/am1;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/am1;->p:Lׅ/gk1;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/gk1;->close()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
