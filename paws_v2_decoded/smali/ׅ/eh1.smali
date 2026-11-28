.class public final Lׅ/eh1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/mc1;


# static fields
.field public static QUEUE_UPDATED_DO_NOTHING:I = 0x0

.field public static QUEUE_UPDATED_LOAD_NP:I = 0x2

.field public static QUEUE_UPDATED_NEXT:I = 0x1

.field static final mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

.field private static final sNPSerialCounterAtomic:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field private mActualLoadedFilesEntity:Lׅ/ie1;

.field private mActualLoadedFilesListUri:Landroid/net/Uri;

.field private mCatCursor:Landroid/database/Cursor;

.field private mCatUriMatch:Lׅ/ii1;

.field private final mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field private final mContext:Landroid/content/Context;

.field private mCurrentTrack:Lׅ/m22;

.field private mDb:Landroid/database/sqlite/SQLiteDatabase;

.field private mDefaultByteBuffer:Ljava/nio/ByteBuffer;

.field private mDefaultFloatBuffer:Ljava/nio/FloatBuffer;

.field private mFakeFilesCursor:Landroid/database/MatrixCursor;

.field private mFilesCursor:Landroid/database/Cursor;

.field private mFilesEntity:Lׅ/ie1;

.field private mFilesUri:Landroid/net/Uri;

.field private mHasPendingQueue:Z

.field private mLastStoredStateTrack:Lׅ/m22;

.field private mListMeta:Lׅ/dg1;

.field private mMetaTrackInfo:Ljava/lang/String;

.field private mNPSerialId:I

.field private mNextCategoryLabel:Ljava/lang/String;

.field private final mPlayerMsgBus:Lcom/maxmpz/widget/MsgBus;

.field private final mPrefetchInfo:Lׅ/p71;

.field private mPrevCategoryLabel:Ljava/lang/String;

.field private mQueueUnplayedCountSt:Landroid/database/sqlite/SQLiteStatement;

.field private mRawFileMode:Z

.field private mRawFileSt:Landroid/database/sqlite/SQLiteStatement;

.field private mRepeat:I

.field private final mRestLibrary:Lׅ/bf1;

.field private final mSafCtx:Lׅ/gk1;

.field private mShuffle:I

.field private final mStringBuilder:Ljava/lang/StringBuilder;

.field private final mTrackCursorOneArg:[Ljava/lang/String;

.field private final mTrackCursors:[Landroid/database/Cursor;

.field private mTrackMetaProcessor:Lׅ/p11;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/eh1;->sNPSerialCounterAtomic:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lׅ/eh1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/bf1;Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/m22;Lcom/maxmpz/widget/MsgBus;Lׅ/gk1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/p71;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/eh1;->mPrefetchInfo:Lׅ/p71;

    .line 10
    .line 11
    sget-object v0, Lׅ/eh1;->sNPSerialCounterAtomic:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lׅ/eh1;->mNPSerialId:I

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    new-array v0, v0, [Landroid/database/Cursor;

    .line 21
    .line 22
    iput-object v0, p0, Lׅ/eh1;->mTrackCursors:[Landroid/database/Cursor;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    new-array v0, v0, [Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lׅ/eh1;->mTrackCursorOneArg:[Ljava/lang/String;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/eh1;->mStringBuilder:Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput v0, p0, Lׅ/eh1;->mShuffle:I

    .line 38
    .line 39
    iput v0, p0, Lׅ/eh1;->mRepeat:I

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    iput-object p2, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 48
    .line 49
    iput-object p3, p0, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 50
    .line 51
    iget-object p1, p2, Lׅ/bf1;->X:Lׅ/ii1;

    .line 52
    .line 53
    iput-object p1, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 54
    .line 55
    iput-object p4, p0, Lׅ/eh1;->mLastStoredStateTrack:Lׅ/m22;

    .line 56
    .line 57
    iput-object p5, p0, Lׅ/eh1;->mPlayerMsgBus:Lcom/maxmpz/widget/MsgBus;

    .line 58
    .line 59
    iput-object p6, p0, Lׅ/eh1;->mSafCtx:Lׅ/gk1;

    .line 60
    .line 61
    invoke-virtual {p2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 66
    .line 67
    return-void
.end method

.method private bytesToFloats([B)[F
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    div-int/lit8 v0, v0, 0x4

    .line 3
    .line 4
    new-array v1, v0, [F

    .line 5
    .line 6
    const/16 v2, 0x64

    .line 7
    .line 8
    if-ne v0, v2, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/eh1;->mDefaultByteBuffer:Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/eh1;->mDefaultFloatBuffer:Ljava/nio/FloatBuffer;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v2, v3}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    const/16 v0, 0x190

    .line 28
    .line 29
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lׅ/eh1;->mDefaultByteBuffer:Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iput-object v2, p0, Lׅ/eh1;->mDefaultFloatBuffer:Ljava/nio/FloatBuffer;

    .line 40
    .line 41
    :goto_1
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/nio/FloatBuffer;->get([F)Ljava/nio/FloatBuffer;

    .line 45
    .line 46
    .line 47
    return-object v1

    .line 48
    :cond_2
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v1}, Ljava/nio/FloatBuffer;->get([F)Ljava/nio/FloatBuffer;

    .line 57
    .line 58
    .line 59
    return-object v1
.end method

.method private closeCatCursor()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private closeFilesCursor()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private closeNowPlaying()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->closeCatCursor()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lׅ/eh1;->closeFilesCursor()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lׅ/eh1;->mTrackCursors:[Landroid/database/Cursor;

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    aget-object v1, v1, v0

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v1, p0, Lׅ/eh1;->mTrackCursors:[Landroid/database/Cursor;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object v2, v1, v0

    .line 24
    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method private commitShuffle(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/eh1;->mShuffle:I

    .line 2
    .line 3
    return-void
.end method

.method private exitQueueImpl()I
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lׅ/eh1;->restoreNP(Z)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lez v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lׅ/eh1;->getQueueStats()[I

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    const v3, 0x7f0d0033

    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x0

    .line 22
    aget v4, v1, v3

    .line 23
    .line 24
    aget v1, v1, v0

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const v6, 0x7f0d009f

    .line 28
    .line 29
    .line 30
    invoke-interface {v2, v6, v4, v1, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0, v3}, Lׅ/eh1;->showQueueToast(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, v3}, Lׅ/eh1;->next(ZZ)I

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    return v0

    .line 41
    :cond_0
    const/4 v0, -0x6

    .line 42
    return v0
.end method

.method private forceNPSerial(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/eh1;->mNPSerialId:I

    .line 2
    .line 3
    return-void
.end method

.method private generateMissingTrack(JIIILׅ/rg1;Lׅ/p71;Landroid/net/Uri;Landroid/net/Uri;Lׅ/rg1;Landroid/net/Uri;)Lׅ/m22;
    .locals 62

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const v3, 0x7f080405

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v28

    .line 14
    new-instance v4, Lׅ/m22;

    .line 15
    .line 16
    iget v2, v0, Lׅ/eh1;->mNPSerialId:I

    .line 17
    .line 18
    iget-object v3, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-interface/range {p6 .. p6}, Lׅ/ae1;->E0()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v25

    .line 28
    iget-object v3, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-interface/range {p6 .. p6}, Lׅ/rg1;->Z()I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    invoke-static {v3, v5}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 35
    .line 36
    .line 37
    move-result v26

    .line 38
    iget v3, v0, Lׅ/eh1;->mShuffle:I

    .line 39
    .line 40
    iget-object v5, v1, Lׅ/p71;->B:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v6, v0, Lׅ/eh1;->mPrevCategoryLabel:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v7, v0, Lׅ/eh1;->mNextCategoryLabel:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 47
    .line 48
    .line 49
    move-result v41

    .line 50
    sget-object v8, Lׅ/eh1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 51
    .line 52
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 53
    .line 54
    .line 55
    move-result v52

    .line 56
    iget-object v8, v0, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 57
    .line 58
    iget-wide v9, v1, Lׅ/p71;->В:J

    .line 59
    .line 60
    iget-object v1, v0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 61
    .line 62
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 63
    .line 64
    const/16 v60, 0x0

    .line 65
    .line 66
    const/16 v61, 0x0

    .line 67
    .line 68
    move-object/from16 v38, v5

    .line 69
    .line 70
    move-object/from16 v39, v6

    .line 71
    .line 72
    const-wide/16 v5, -0x3

    .line 73
    .line 74
    move-wide/from16 v56, v9

    .line 75
    .line 76
    const-wide/16 v9, 0x0

    .line 77
    .line 78
    const-wide/16 v11, 0x0

    .line 79
    .line 80
    const-wide/16 v13, 0x0

    .line 81
    .line 82
    const-wide/16 v15, 0x0

    .line 83
    .line 84
    const-string v20, ""

    .line 85
    .line 86
    const-wide/16 v21, 0x0

    .line 87
    .line 88
    const/16 v23, 0x0

    .line 89
    .line 90
    const/16 v32, 0x0

    .line 91
    .line 92
    const/16 v33, 0x0

    .line 93
    .line 94
    const/16 v34, 0x0

    .line 95
    .line 96
    const/16 v35, 0x0

    .line 97
    .line 98
    const/16 v36, 0x0

    .line 99
    .line 100
    const/16 v37, 0x0

    .line 101
    .line 102
    const/16 v42, 0x0

    .line 103
    .line 104
    const/16 v43, -0x1

    .line 105
    .line 106
    const/16 v44, 0x0

    .line 107
    .line 108
    const/16 v45, 0x0

    .line 109
    .line 110
    const-wide/16 v46, 0x0

    .line 111
    .line 112
    const/16 v50, 0x0

    .line 113
    .line 114
    const/16 v51, 0x0

    .line 115
    .line 116
    const/16 v53, 0x0

    .line 117
    .line 118
    move-object/from16 v29, v28

    .line 119
    .line 120
    move-object/from16 v30, v28

    .line 121
    .line 122
    move-object/from16 v31, v28

    .line 123
    .line 124
    move/from16 v18, p3

    .line 125
    .line 126
    move/from16 v19, p4

    .line 127
    .line 128
    move/from16 v24, p5

    .line 129
    .line 130
    move-object/from16 v48, p8

    .line 131
    .line 132
    move-object/from16 v49, p9

    .line 133
    .line 134
    move-object/from16 v54, p10

    .line 135
    .line 136
    move-object/from16 v58, p11

    .line 137
    .line 138
    move-object/from16 v59, v1

    .line 139
    .line 140
    move/from16 v17, v2

    .line 141
    .line 142
    move/from16 v27, v3

    .line 143
    .line 144
    move-object/from16 v40, v7

    .line 145
    .line 146
    move-object/from16 v55, v8

    .line 147
    .line 148
    move-wide/from16 v7, p1

    .line 149
    .line 150
    invoke-direct/range {v4 .. v61}, Lׅ/m22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/rg1;Lׅ/ie1;JLandroid/net/Uri;Lׅ/rg1;Lׅ/cy0;[B)V

    .line 151
    .line 152
    .line 153
    return-object v4
.end method

.method private getCurrentId()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/m22;->X()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    return-wide v0
.end method

.method private getCurrentPosHint()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lׅ/m22;->y:I

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, -0x1

    .line 9
    return v0
.end method

.method private getCurrentTrack()Lׅ/m22;
    .locals 77

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v13, "RestNowPlaying"

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/database/Cursor;->isAfterLast()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    :cond_0
    :goto_0
    const/16 v73, 0x0

    .line 22
    .line 23
    goto/16 :goto_21

    .line 24
    .line 25
    :cond_1
    iget-object v12, v1, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 26
    .line 27
    if-nez v12, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/4 v2, 0x0

    .line 31
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 32
    .line 33
    .line 34
    move-result-wide v16

    .line 35
    iget-object v3, v1, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 36
    .line 37
    invoke-virtual {v3}, Lׅ/je1;->p1()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sub-int/2addr v3, v4

    .line 49
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 55
    .line 56
    .line 57
    move-result-wide v5

    .line 58
    :goto_1
    iget-object v15, v1, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 59
    .line 60
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 61
    .line 62
    .line 63
    move-result v26

    .line 64
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 65
    .line 66
    .line 67
    move-result v27

    .line 68
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-le v3, v4, :cond_4

    .line 73
    .line 74
    sub-int/2addr v3, v4

    .line 75
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 76
    .line 77
    .line 78
    move-result-wide v7

    .line 79
    :goto_2
    move-wide/from16 v18, v7

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_4
    const-wide/16 v7, 0x0

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :goto_3
    iget-object v0, v1, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 86
    .line 87
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 88
    .line 89
    iget-object v3, v1, Lׅ/eh1;->mActualLoadedFilesListUri:Landroid/net/Uri;

    .line 90
    .line 91
    iget-object v7, v1, Lׅ/eh1;->mPrefetchInfo:Lׅ/p71;

    .line 92
    .line 93
    invoke-direct {v1, v7}, Lׅ/eh1;->getNextTrackInfoString(Lׅ/p71;)V

    .line 94
    .line 95
    .line 96
    iget v8, v1, Lׅ/eh1;->mShuffle:I

    .line 97
    .line 98
    const/4 v9, 0x2

    .line 99
    if-ne v8, v9, :cond_5

    .line 100
    .line 101
    sget-object v8, Lׅ/p20;->V:Lׅ/mt1;

    .line 102
    .line 103
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 104
    .line 105
    if-eqz v8, :cond_5

    .line 106
    .line 107
    instance-of v8, v12, Lׅ/te1;

    .line 108
    .line 109
    if-eqz v8, :cond_5

    .line 110
    .line 111
    const/16 v20, 0x1

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    const/16 v20, 0x0

    .line 115
    .line 116
    :goto_4
    :try_start_0
    iget-object v8, v1, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 117
    .line 118
    invoke-direct {v1, v8, v5, v6}, Lׅ/eh1;->getCurrentTrackCursor(Lׅ/ie1;J)Landroid/database/Cursor;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    if-eqz v5, :cond_21

    .line 123
    .line 124
    invoke-interface {v5}, Landroid/database/Cursor;->moveToFirst()Z

    .line 125
    .line 126
    .line 127
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    if-eqz v6, :cond_1f

    .line 129
    .line 130
    :try_start_1
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    const/16 v8, 0x17

    .line 135
    .line 136
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 144
    if-nez v10, :cond_7

    .line 145
    .line 146
    :try_start_2
    const-string v10, "__dynamic_url"

    .line 147
    .line 148
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v10

    .line 152
    if-eqz v10, :cond_6

    .line 153
    .line 154
    new-instance v8, Lׅ/bx;

    .line 155
    .line 156
    const-class v10, Ljava/lang/String;

    .line 157
    .line 158
    const/16 v11, 0x8

    .line 159
    .line 160
    invoke-direct {v8, v4, v11, v10}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 161
    .line 162
    .line 163
    iget-object v10, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 164
    .line 165
    iget-object v11, v1, Lׅ/eh1;->mSafCtx:Lׅ/gk1;

    .line 166
    .line 167
    invoke-static {v6, v8, v10, v11}, Lׅ/ww0;->M(Ljava/lang/String;Lׅ/bx;Landroid/content/Context;Lׅ/gk1;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 171
    move-object/from16 v34, v8

    .line 172
    .line 173
    goto :goto_6

    .line 174
    :catchall_0
    move-exception v0

    .line 175
    move-object v15, v13

    .line 176
    move-wide/from16 v13, v16

    .line 177
    .line 178
    :goto_5
    const/16 v73, 0x0

    .line 179
    .line 180
    goto/16 :goto_20

    .line 181
    .line 182
    :cond_6
    move-object v6, v8

    .line 183
    :cond_7
    const/16 v34, 0x0

    .line 184
    .line 185
    :goto_6
    const/4 v8, 0x5

    .line 186
    :try_start_3
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    const/4 v10, 0x6

    .line 191
    invoke-interface {v5, v10}, Landroid/database/Cursor;->isNull(I)Z

    .line 192
    .line 193
    .line 194
    move-result v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 195
    if-nez v11, :cond_8

    .line 196
    .line 197
    :try_start_4
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 198
    .line 199
    .line 200
    move-result v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 201
    goto :goto_7

    .line 202
    :cond_8
    :try_start_5
    iget-object v11, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 203
    .line 204
    invoke-static {v11, v6}, Lׅ/ww0;->L(Landroid/content/Context;Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    move-result v11

    .line 208
    :goto_7
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v21
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 212
    const-string v22, ""

    .line 213
    .line 214
    if-eqz v21, :cond_9

    .line 215
    .line 216
    goto :goto_8

    .line 217
    :cond_9
    move-object/from16 v21, v22

    .line 218
    .line 219
    :goto_8
    :try_start_6
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    const/4 v14, 0x3

    .line 224
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v14

    .line 228
    const/16 v23, 0x1

    .line 229
    .line 230
    const/16 v4, 0x13

    .line 231
    .line 232
    invoke-interface {v5, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    const/16 v2, 0xb

    .line 237
    .line 238
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    const/4 v10, 0x4

    .line 243
    invoke-interface {v5, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v10

    .line 247
    move-object/from16 v28, v0

    .line 248
    .line 249
    const/16 v0, 0x9

    .line 250
    .line 251
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_a

    .line 256
    .line 257
    const/16 v31, 0x1

    .line 258
    .line 259
    goto :goto_9

    .line 260
    :cond_a
    const/16 v31, 0x0

    .line 261
    .line 262
    :goto_9
    const/16 v0, 0xa

    .line 263
    .line 264
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 265
    .line 266
    .line 267
    move-result v32

    .line 268
    const/16 v0, 0xe

    .line 269
    .line 270
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 271
    .line 272
    .line 273
    move-result-wide v57

    .line 274
    const/16 v0, 0xf

    .line 275
    .line 276
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 277
    .line 278
    .line 279
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 280
    move-object/from16 v29, v12

    .line 281
    .line 282
    move-object/from16 v74, v13

    .line 283
    .line 284
    int-to-long v12, v0

    .line 285
    const/16 v0, 0x12

    .line 286
    .line 287
    :try_start_7
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 288
    .line 289
    .line 290
    move-result v48

    .line 291
    const/4 v0, 0x7

    .line 292
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 293
    .line 294
    .line 295
    move-result-wide v35

    .line 296
    const/16 v0, 0xd

    .line 297
    .line 298
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 299
    .line 300
    .line 301
    move-result-wide v37

    .line 302
    const/16 v0, 0x14

    .line 303
    .line 304
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 305
    .line 306
    .line 307
    move-result-wide v39

    .line 308
    const/16 v0, 0xc

    .line 309
    .line 310
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 311
    .line 312
    .line 313
    move-result-wide v41

    .line 314
    const/16 v0, 0x15

    .line 315
    .line 316
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    if-eqz v0, :cond_b

    .line 321
    .line 322
    invoke-direct {v1, v0}, Lׅ/eh1;->bytesToFloats([B)[F

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    move-object/from16 v53, v0

    .line 327
    .line 328
    goto :goto_c

    .line 329
    :catchall_1
    move-exception v0

    .line 330
    :goto_a
    move-wide/from16 v13, v16

    .line 331
    .line 332
    :goto_b
    move-object/from16 v15, v74

    .line 333
    .line 334
    goto/16 :goto_5

    .line 335
    .line 336
    :cond_b
    const/16 v53, 0x0

    .line 337
    .line 338
    :goto_c
    const/16 v0, 0x16

    .line 339
    .line 340
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 341
    .line 342
    .line 343
    move-result v46

    .line 344
    const/16 v0, 0x18

    .line 345
    .line 346
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    move/from16 v30, v0

    .line 351
    .line 352
    const/16 v0, 0x19

    .line 353
    .line 354
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v61

    .line 358
    const/16 v0, 0x1a

    .line 359
    .line 360
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    if-eqz v0, :cond_c

    .line 365
    .line 366
    const/16 v33, 0x1

    .line 367
    .line 368
    goto :goto_d

    .line 369
    :cond_c
    const/16 v33, 0x0

    .line 370
    .line 371
    :goto_d
    const/16 v0, 0x1b

    .line 372
    .line 373
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_d

    .line 378
    .line 379
    const/16 v64, 0x1

    .line 380
    .line 381
    goto :goto_e

    .line 382
    :cond_d
    const/16 v64, 0x0

    .line 383
    .line 384
    :goto_e
    const/16 v0, 0x1c

    .line 385
    .line 386
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v43

    .line 390
    if-nez v8, :cond_11

    .line 391
    .line 392
    if-nez v31, :cond_11

    .line 393
    .line 394
    invoke-static {v11}, Lׅ/ww0;->k(I)Z

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    if-nez v0, :cond_11

    .line 399
    .line 400
    iget-object v0, v1, Lׅ/eh1;->mTrackMetaProcessor:Lׅ/p11;

    .line 401
    .line 402
    iget-object v0, v0, Lׅ/p11;->В:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 403
    .line 404
    const/16 v5, 0x1127

    .line 405
    .line 406
    invoke-virtual {v0, v6, v11, v5}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-eqz v5, :cond_e

    .line 411
    .line 412
    iget-object v0, v0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 413
    .line 414
    goto :goto_f

    .line 415
    :cond_e
    const/4 v0, 0x0

    .line 416
    :goto_f
    if-eqz v0, :cond_11

    .line 417
    .line 418
    iget-object v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 419
    .line 420
    iget-object v9, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 421
    .line 422
    iget-object v14, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 423
    .line 424
    iget-object v4, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 425
    .line 426
    iget v5, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 427
    .line 428
    iget v10, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 429
    .line 430
    iget v8, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 431
    .line 432
    if-nez v33, :cond_10

    .line 433
    .line 434
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->detectedLyrics()Z

    .line 435
    .line 436
    .line 437
    move-result v0

    .line 438
    if-eqz v0, :cond_f

    .line 439
    .line 440
    goto :goto_10

    .line 441
    :cond_f
    const/4 v0, 0x0

    .line 442
    goto :goto_11

    .line 443
    :cond_10
    :goto_10
    const/4 v0, 0x1

    .line 444
    :goto_11
    move/from16 v62, v0

    .line 445
    .line 446
    move-object/from16 v21, v2

    .line 447
    .line 448
    move/from16 v47, v5

    .line 449
    .line 450
    move/from16 v45, v8

    .line 451
    .line 452
    move-wide/from16 v75, v41

    .line 453
    .line 454
    move-object/from16 v42, v4

    .line 455
    .line 456
    move-wide/from16 v4, v75

    .line 457
    .line 458
    move/from16 v44, v10

    .line 459
    .line 460
    move/from16 v54, v11

    .line 461
    .line 462
    move-wide/from16 v10, v39

    .line 463
    .line 464
    move-object/from16 v40, v9

    .line 465
    .line 466
    move-object/from16 v41, v14

    .line 467
    .line 468
    goto :goto_12

    .line 469
    :cond_11
    move-wide/from16 v44, v41

    .line 470
    .line 471
    move-object/from16 v42, v4

    .line 472
    .line 473
    move-wide/from16 v4, v44

    .line 474
    .line 475
    move/from16 v47, v2

    .line 476
    .line 477
    move/from16 v45, v30

    .line 478
    .line 479
    move/from16 v62, v33

    .line 480
    .line 481
    move/from16 v44, v10

    .line 482
    .line 483
    move/from16 v54, v11

    .line 484
    .line 485
    move-object/from16 v41, v14

    .line 486
    .line 487
    move-wide/from16 v10, v39

    .line 488
    .line 489
    move-object/from16 v40, v9

    .line 490
    .line 491
    :goto_12
    if-eqz v21, :cond_13

    .line 492
    .line 493
    invoke-virtual/range {v21 .. v21}, Ljava/lang/String;->length()I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    if-nez v0, :cond_12

    .line 498
    .line 499
    goto :goto_13

    .line 500
    :cond_12
    move-object/from16 v39, v21

    .line 501
    .line 502
    goto :goto_16

    .line 503
    :cond_13
    :goto_13
    iget-object v0, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 504
    .line 505
    const v2, 0x7f080a51

    .line 506
    .line 507
    .line 508
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 512
    :try_start_8
    sget-object v2, Lׅ/a20;->a:Lׅ/mt1;

    .line 513
    .line 514
    iget-boolean v2, v2, Lׅ/hh;->А:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 515
    .line 516
    :try_start_9
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 517
    .line 518
    .line 519
    move-result v2

    .line 520
    if-lez v2, :cond_16

    .line 521
    .line 522
    const/16 v0, 0x2f

    .line 523
    .line 524
    const/4 v2, 0x6

    .line 525
    const/4 v8, 0x0

    .line 526
    invoke-static {v6, v0, v8, v2}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    const/4 v2, -0x1

    .line 531
    if-eq v0, v2, :cond_15

    .line 532
    .line 533
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    add-int/lit8 v2, v2, -0x1

    .line 538
    .line 539
    if-ne v0, v2, :cond_14

    .line 540
    .line 541
    goto :goto_14

    .line 542
    :cond_14
    add-int/lit8 v0, v0, 0x1

    .line 543
    .line 544
    invoke-virtual {v6, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v22
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 548
    goto :goto_15

    .line 549
    :cond_15
    :goto_14
    move-object/from16 v22, v6

    .line 550
    .line 551
    goto :goto_15

    .line 552
    :cond_16
    if-nez v0, :cond_17

    .line 553
    .line 554
    goto :goto_15

    .line 555
    :cond_17
    move-object/from16 v22, v0

    .line 556
    .line 557
    :goto_15
    move-object/from16 v39, v22

    .line 558
    .line 559
    :goto_16
    :try_start_a
    iget v0, v1, Lׅ/eh1;->mShuffle:I

    .line 560
    .line 561
    const/4 v2, 0x1

    .line 562
    if-ne v0, v2, :cond_19

    .line 563
    .line 564
    invoke-direct {v1}, Lׅ/eh1;->isQueueMode()Z

    .line 565
    .line 566
    .line 567
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 568
    if-eqz v0, :cond_18

    .line 569
    .line 570
    goto :goto_18

    .line 571
    :cond_18
    :goto_17
    move-object/from16 v33, v3

    .line 572
    .line 573
    move-object v0, v7

    .line 574
    move-wide/from16 v2, v16

    .line 575
    .line 576
    move-object/from16 v14, v28

    .line 577
    .line 578
    move-wide/from16 v8, v37

    .line 579
    .line 580
    move-object/from16 v28, v6

    .line 581
    .line 582
    move-wide v6, v4

    .line 583
    move-wide/from16 v4, v35

    .line 584
    .line 585
    goto :goto_19

    .line 586
    :cond_19
    :goto_18
    if-eqz v20, :cond_1b

    .line 587
    .line 588
    goto :goto_17

    .line 589
    :goto_19
    :try_start_b
    invoke-direct/range {v1 .. v11}, Lׅ/eh1;->resolveTrackFilesUriForCatUriMatch(JJJJJ)Landroid/net/Uri;

    .line 590
    .line 591
    .line 592
    move-result-object v16

    .line 593
    move-wide/from16 v22, v8

    .line 594
    .line 595
    if-nez v16, :cond_1a

    .line 596
    .line 597
    iget-object v8, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 598
    .line 599
    invoke-virtual {v8}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 600
    .line 601
    .line 602
    move-result-object v8

    .line 603
    iget-object v9, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 604
    .line 605
    invoke-virtual {v9}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 606
    .line 607
    .line 608
    move-result-object v9

    .line 609
    invoke-virtual {v9}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 610
    .line 611
    .line 612
    move-result-object v9

    .line 613
    iget-object v14, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 614
    .line 615
    invoke-virtual {v14}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 616
    .line 617
    .line 618
    move-result-object v14

    .line 619
    move-object/from16 v59, v9

    .line 620
    .line 621
    move-object/from16 v65, v14

    .line 622
    .line 623
    move-object v14, v8

    .line 624
    goto :goto_1b

    .line 625
    :catchall_2
    move-exception v0

    .line 626
    move-wide v13, v2

    .line 627
    goto/16 :goto_b

    .line 628
    .line 629
    :cond_1a
    move-object/from16 v59, v16

    .line 630
    .line 631
    :goto_1a
    move-object/from16 v65, v29

    .line 632
    .line 633
    goto :goto_1b

    .line 634
    :cond_1b
    move-object/from16 v33, v3

    .line 635
    .line 636
    move-object v0, v7

    .line 637
    move-wide/from16 v2, v16

    .line 638
    .line 639
    move-object/from16 v14, v28

    .line 640
    .line 641
    move-wide/from16 v22, v37

    .line 642
    .line 643
    move-object/from16 v28, v6

    .line 644
    .line 645
    move-wide v6, v4

    .line 646
    move-wide/from16 v4, v35

    .line 647
    .line 648
    iget-object v8, v1, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 649
    .line 650
    move-object/from16 v59, v8

    .line 651
    .line 652
    goto :goto_1a

    .line 653
    :goto_1b
    if-eqz v20, :cond_1c

    .line 654
    .line 655
    move-object/from16 v69, v33

    .line 656
    .line 657
    :goto_1c
    move-object v8, v15

    .line 658
    goto :goto_1d

    .line 659
    :cond_1c
    move-object/from16 v69, v59

    .line 660
    .line 661
    goto :goto_1c

    .line 662
    :goto_1d
    iget-object v15, v1, Lׅ/eh1;->mLastStoredStateTrack:Lׅ/m22;

    .line 663
    .line 664
    invoke-interface {v14}, Lׅ/rg1;->k()I

    .line 665
    .line 666
    .line 667
    move-result v35
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 668
    if-eqz v15, :cond_1e

    .line 669
    .line 670
    move-wide/from16 v16, v2

    .line 671
    .line 672
    move-wide/from16 v20, v4

    .line 673
    .line 674
    move-wide/from16 v24, v6

    .line 675
    .line 676
    move/from16 v29, v35

    .line 677
    .line 678
    move/from16 v30, v54

    .line 679
    .line 680
    :try_start_c
    invoke-static/range {v15 .. v33}, Lׅ/m22;->B(Lׅ/m22;JJJJJIILjava/lang/String;IIZILandroid/net/Uri;)Z

    .line 681
    .line 682
    .line 683
    move-result v2

    .line 684
    move/from16 v4, v26

    .line 685
    .line 686
    move/from16 v5, v27

    .line 687
    .line 688
    if-eqz v2, :cond_1d

    .line 689
    .line 690
    iget v2, v1, Lׅ/eh1;->mShuffle:I

    .line 691
    .line 692
    iget v3, v15, Lׅ/m22;->Р:I

    .line 693
    .line 694
    if-ne v2, v3, :cond_1d

    .line 695
    .line 696
    iget v2, v15, Lׅ/m22;->X:I

    .line 697
    .line 698
    invoke-direct {v1, v2}, Lׅ/eh1;->forceNPSerial(I)V

    .line 699
    .line 700
    .line 701
    :cond_1d
    const/4 v2, 0x0

    .line 702
    iput-object v2, v1, Lׅ/eh1;->mLastStoredStateTrack:Lׅ/m22;

    .line 703
    .line 704
    goto :goto_1e

    .line 705
    :cond_1e
    move-wide/from16 v16, v2

    .line 706
    .line 707
    move-wide/from16 v20, v4

    .line 708
    .line 709
    move/from16 v4, v26

    .line 710
    .line 711
    move/from16 v5, v27

    .line 712
    .line 713
    :goto_1e
    new-instance v15, Lׅ/m22;

    .line 714
    .line 715
    iget v2, v1, Lׅ/eh1;->mNPSerialId:I

    .line 716
    .line 717
    iget-object v3, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 718
    .line 719
    invoke-interface {v14}, Lׅ/ae1;->E0()I

    .line 720
    .line 721
    .line 722
    move-result v9

    .line 723
    invoke-virtual {v3, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v36

    .line 727
    iget-object v3, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 728
    .line 729
    invoke-interface {v14}, Lׅ/rg1;->Z()I

    .line 730
    .line 731
    .line 732
    move-result v9

    .line 733
    invoke-static {v3, v9}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 734
    .line 735
    .line 736
    move-result v37

    .line 737
    iget v3, v1, Lׅ/eh1;->mShuffle:I

    .line 738
    .line 739
    iget-object v9, v0, Lׅ/p71;->B:Ljava/lang/String;

    .line 740
    .line 741
    iget-object v14, v1, Lׅ/eh1;->mPrevCategoryLabel:Ljava/lang/String;

    .line 742
    .line 743
    move/from16 v24, v2

    .line 744
    .line 745
    iget-object v2, v1, Lׅ/eh1;->mNextCategoryLabel:Ljava/lang/String;

    .line 746
    .line 747
    invoke-virtual {v1}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 748
    .line 749
    .line 750
    move-result v52

    .line 751
    sget-object v25, Lׅ/eh1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 752
    .line 753
    invoke-virtual/range {v25 .. v25}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 754
    .line 755
    .line 756
    move-result v63

    .line 757
    move-object/from16 v51, v2

    .line 758
    .line 759
    iget-object v2, v1, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 760
    .line 761
    move-object/from16 v66, v2

    .line 762
    .line 763
    move/from16 v38, v3

    .line 764
    .line 765
    iget-wide v2, v0, Lׅ/p71;->В:J

    .line 766
    .line 767
    iget-object v0, v1, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 768
    .line 769
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 770
    .line 771
    invoke-static/range {v34 .. v34}, Lׅ/m22;->А(Lׅ/bx;)[B

    .line 772
    .line 773
    .line 774
    move-result-object v72

    .line 775
    const/16 v34, 0x0

    .line 776
    .line 777
    const/16 v71, 0x0

    .line 778
    .line 779
    move-object/from16 v70, v0

    .line 780
    .line 781
    move-wide/from16 v67, v2

    .line 782
    .line 783
    move/from16 v29, v4

    .line 784
    .line 785
    move/from16 v30, v5

    .line 786
    .line 787
    move-wide/from16 v26, v6

    .line 788
    .line 789
    move-object/from16 v49, v9

    .line 790
    .line 791
    move-object/from16 v50, v14

    .line 792
    .line 793
    move/from16 v55, v31

    .line 794
    .line 795
    move/from16 v56, v32

    .line 796
    .line 797
    move-object/from16 v60, v33

    .line 798
    .line 799
    move-wide/from16 v32, v12

    .line 800
    .line 801
    move-object/from16 v31, v28

    .line 802
    .line 803
    move/from16 v28, v24

    .line 804
    .line 805
    move-wide/from16 v24, v10

    .line 806
    .line 807
    invoke-direct/range {v15 .. v72}, Lׅ/m22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/rg1;Lׅ/ie1;JLandroid/net/Uri;Lׅ/rg1;Lׅ/cy0;[B)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 808
    .line 809
    .line 810
    move-wide/from16 v13, v16

    .line 811
    .line 812
    move-object v0, v8

    .line 813
    move-object v2, v15

    .line 814
    move-object/from16 v15, v74

    .line 815
    .line 816
    goto :goto_1f

    .line 817
    :catchall_3
    move-exception v0

    .line 818
    goto/16 :goto_a

    .line 819
    .line 820
    :catchall_4
    move-exception v0

    .line 821
    goto/16 :goto_a

    .line 822
    .line 823
    :catchall_5
    move-exception v0

    .line 824
    move-object/from16 v74, v13

    .line 825
    .line 826
    goto/16 :goto_a

    .line 827
    .line 828
    :cond_1f
    move-object/from16 v33, v3

    .line 829
    .line 830
    move-object v0, v7

    .line 831
    move-object/from16 v74, v13

    .line 832
    .line 833
    move-object v8, v15

    .line 834
    move-wide/from16 v13, v16

    .line 835
    .line 836
    move/from16 v4, v26

    .line 837
    .line 838
    move/from16 v5, v27

    .line 839
    .line 840
    :try_start_d
    const-string v2, "getCurrentTrack empty cursor =>missing track"
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 841
    .line 842
    move-object/from16 v15, v74

    .line 843
    .line 844
    :try_start_e
    invoke-static {v15, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 845
    .line 846
    .line 847
    iget-object v2, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 848
    .line 849
    invoke-virtual {v2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 850
    .line 851
    .line 852
    move-result-object v7

    .line 853
    iget-object v2, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 854
    .line 855
    invoke-virtual {v2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 860
    .line 861
    .line 862
    move-result-object v9

    .line 863
    iget-object v2, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 864
    .line 865
    invoke-virtual {v2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 866
    .line 867
    .line 868
    move-result-object v11

    .line 869
    invoke-interface {v7}, Lׅ/rg1;->k()I

    .line 870
    .line 871
    .line 872
    move-result v6

    .line 873
    move-object/from16 v12, v33

    .line 874
    .line 875
    move-object v2, v8

    .line 876
    move-object v8, v0

    .line 877
    move-object v0, v2

    .line 878
    move-wide/from16 v2, v18

    .line 879
    .line 880
    move-object/from16 v10, v33

    .line 881
    .line 882
    invoke-direct/range {v1 .. v12}, Lׅ/eh1;->generateMissingTrack(JIIILׅ/rg1;Lׅ/p71;Landroid/net/Uri;Landroid/net/Uri;Lׅ/rg1;Landroid/net/Uri;)Lׅ/m22;

    .line 883
    .line 884
    .line 885
    move-result-object v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 886
    :goto_1f
    :try_start_f
    invoke-virtual {v2, v0}, Lׅ/m22;->equals(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    move-result v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 890
    if-eqz v1, :cond_20

    .line 891
    .line 892
    return-object v0

    .line 893
    :cond_20
    return-object v2

    .line 894
    :catchall_6
    move-exception v0

    .line 895
    move-object/from16 v73, v2

    .line 896
    .line 897
    goto :goto_20

    .line 898
    :catchall_7
    move-exception v0

    .line 899
    goto/16 :goto_5

    .line 900
    .line 901
    :catchall_8
    move-exception v0

    .line 902
    goto/16 :goto_b

    .line 903
    .line 904
    :cond_21
    move-object v15, v13

    .line 905
    move-wide/from16 v13, v16

    .line 906
    .line 907
    :try_start_10
    const-string v0, "getCurrentTrack null cursor"

    .line 908
    .line 909
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 910
    .line 911
    .line 912
    const/16 v73, 0x0

    .line 913
    .line 914
    return-object v73

    .line 915
    :goto_20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 916
    .line 917
    const-string v2, "id="

    .line 918
    .line 919
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 923
    .line 924
    .line 925
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v1

    .line 929
    invoke-static {v15, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 930
    .line 931
    .line 932
    :goto_21
    return-object v73
.end method

.method private getCurrentTrackCursor(Lׅ/ie1;J)Landroid/database/Cursor;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lׅ/je1;->j1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/eh1;->mTrackCursors:[Landroid/database/Cursor;

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/eh1;->mTrackCursorOneArg:[Ljava/lang/String;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    aput-object p2, v2, v3

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    iget-object p2, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 21
    .line 22
    invoke-virtual {p1, p2, v2}, Lׅ/je1;->d1(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p2, p0, Lׅ/eh1;->mTrackCursors:[Landroid/database/Cursor;

    .line 27
    .line 28
    aput-object p1, p2, v0

    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    move-object p1, v1

    .line 32
    check-cast p1, Landroid/database/sqlite/SQLiteCursor;

    .line 33
    .line 34
    invoke-virtual {p1, v2}, Landroid/database/sqlite/SQLiteCursor;->setSelectionArguments([Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteCursor;->requery()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    return-object p1
.end method

.method private getNextTrackInfoString(Lׅ/p71;)V
    .locals 10

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "RestNowPlaying"

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    iput-wide v2, p1, Lׅ/p71;->В:J

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-object v2, p1, Lׅ/p71;->B:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 13
    .line 14
    if-eqz v3, :cond_8

    .line 15
    .line 16
    invoke-interface {v3}, Landroid/database/Cursor;->isAfterLast()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-nez v4, :cond_8

    .line 21
    .line 22
    invoke-interface {v3}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :cond_0
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    iget-object v5, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    :try_start_0
    invoke-virtual {p0, v6, v6}, Lׅ/eh1;->next(ZZ)I

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-ltz v7, :cond_4

    .line 42
    .line 43
    invoke-interface {v3}, Landroid/database/Cursor;->isAfterLast()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    invoke-interface {v3}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 v2, 0x0

    .line 57
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 58
    .line 59
    .line 60
    move-result-wide v7

    .line 61
    iget-object v5, p0, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 62
    .line 63
    invoke-virtual {v5}, Lׅ/je1;->p1()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_2

    .line 68
    .line 69
    invoke-interface {v3}, Landroid/database/Cursor;->getColumnCount()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    sub-int/2addr v2, v6

    .line 74
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v5

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    invoke-interface {v3, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 80
    .line 81
    .line 82
    move-result-wide v5

    .line 83
    :goto_0
    iget-object v2, p0, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 84
    .line 85
    invoke-direct {p0, v2, v5, v6}, Lׅ/eh1;->getCurrentTrackCursor(Lׅ/ie1;J)Landroid/database/Cursor;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_7

    .line 90
    .line 91
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_7

    .line 96
    .line 97
    iget-object v5, p0, Lׅ/eh1;->mStringBuilder:Ljava/lang/StringBuilder;

    .line 98
    .line 99
    iget-object v6, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 100
    .line 101
    invoke-static {v2, p1, v5, v6}, Lׅ/ww0;->о(Landroid/database/Cursor;Lׅ/p71;Ljava/lang/StringBuilder;Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    iput-wide v7, p1, Lׅ/p71;->В:J
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    :cond_3
    :goto_1
    :try_start_1
    invoke-interface {v3, v4}, Landroid/database/Cursor;->moveToPosition(I)Z
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :catch_0
    move-exception p1

    .line 111
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :catchall_0
    move-exception p1

    .line 116
    goto :goto_3

    .line 117
    :catch_1
    move-exception p1

    .line 118
    goto :goto_2

    .line 119
    :catch_2
    move-exception p1

    .line 120
    goto :goto_2

    .line 121
    :cond_4
    const/16 v8, -0xb

    .line 122
    .line 123
    if-ne v7, v8, :cond_6

    .line 124
    .line 125
    if-nez v5, :cond_5

    .line 126
    .line 127
    :try_start_2
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-eqz v8, :cond_6

    .line 132
    .line 133
    :cond_5
    iget-object v2, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 134
    .line 135
    iget-object v8, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 136
    .line 137
    iget-object v9, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 138
    .line 139
    invoke-static {v5, v2, v6, v8, v9}, Lׅ/ww0;->c(Landroid/database/Cursor;Lׅ/ii1;ZLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    :cond_6
    iget-object v5, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 144
    .line 145
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    invoke-static {v7, v5, v2}, Lׅ/ww0;->o(ILandroid/content/res/Resources;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    iput-object v2, p1, Lׅ/p71;->B:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 154
    .line 155
    :cond_7
    :try_start_3
    invoke-interface {v3, v4}, Landroid/database/Cursor;->moveToPosition(I)Z
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_3

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :catch_3
    move-exception p1

    .line 160
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 161
    .line 162
    .line 163
    goto :goto_5

    .line 164
    :goto_2
    :try_start_4
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 165
    .line 166
    .line 167
    :try_start_5
    invoke-interface {v3, v4}, Landroid/database/Cursor;->moveToPosition(I)Z
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_3

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :goto_3
    :try_start_6
    invoke-interface {v3, v4}, Landroid/database/Cursor;->moveToPosition(I)Z
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_4

    .line 172
    .line 173
    .line 174
    goto :goto_4

    .line 175
    :catch_4
    move-exception v2

    .line 176
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 177
    .line 178
    .line 179
    :goto_4
    throw p1

    .line 180
    :cond_8
    :goto_5
    return-void
.end method

.method private getQueueStats()[I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 5
    .line 6
    invoke-virtual {v1}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v2, v0}, Lׅ/jh1;->x1(Lcom/maxmpz/audioplayer/rest/RestProvider;[I)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method private getQueueUnplayedSongs()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mQueueUnplayedCountSt:Landroid/database/sqlite/SQLiteStatement;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    long-to-int v1, v0

    .line 8
    return v1

    .line 9
    :catchall_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private getRawFilesFakeCursor()Landroid/database/Cursor;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mFakeFilesCursor:Landroid/database/MatrixCursor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/database/MatrixCursor;

    .line 6
    .line 7
    const-string v1, "folder_files._id"

    .line 8
    .line 9
    filled-new-array {v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/eh1;->mFakeFilesCursor:Landroid/database/MatrixCursor;

    .line 17
    .line 18
    const-wide/16 v1, -0x2

    .line 19
    .line 20
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x1

    .line 25
    new-array v2, v2, [Ljava/lang/Long;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object v1, v2, v3

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/database/MatrixCursor;->addRow([Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-object v0
.end method

.method private getTotalCount()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method private incNPSerial()V
    .locals 1

    .line 1
    sget-object v0, Lׅ/eh1;->sNPSerialCounterAtomic:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lׅ/eh1;->mNPSerialId:I

    .line 8
    .line 9
    return-void
.end method

.method private initSql()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "REPLACE INTO raw_files (_id, track_number, track_tag, tag_status, wave, file_path, name, name_without_number, title_tag, album_tag, artist_tag, duration, file_type, aa_status, bit_rate, meta, "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "has_lyrics_tag"

    .line 17
    .line 18
    invoke-static {v2}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, ")  VALUES (-2, 0, 0, 1, NULL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iput-object v1, p0, Lׅ/eh1;->mRawFileSt:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    const-string v1, "SELECT COUNT(*) FROM queue INNER JOIN folder_files ON folder_files._id=queue.folder_file_id WHERE folder_files.played_at < queue.created_at"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lׅ/eh1;->mQueueUnplayedCountSt:Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    new-instance v0, Lׅ/p11;

    .line 49
    .line 50
    iget-object v1, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    iget-object v2, p0, Lׅ/eh1;->mSafCtx:Lׅ/gk1;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2}, Lׅ/p11;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lׅ/eh1;->mTrackMetaProcessor:Lׅ/p11;

    .line 58
    .line 59
    return-void
.end method

.method private isQueueMode()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 2
    .line 3
    instance-of v0, v0, Lׅ/jh1;

    .line 4
    .line 5
    return v0
.end method

.method private loadFilesCursorAndSetState(Landroid/net/Uri;Lׅ/ie1;Landroid/database/Cursor;Lׅ/ii1;IZZIZZ)I
    .locals 19

    .line 1
    move-object/from16 v6, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move/from16 v0, p8

    .line 6
    .line 7
    const-string v7, "RestNowPlaying"

    .line 8
    .line 9
    const/4 v8, -0x6

    .line 10
    const/4 v9, 0x1

    .line 11
    if-nez p7, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2, v6}, Lׅ/je1;->q1(Landroid/net/Uri;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object/from16 v0, p0

    .line 21
    .line 22
    move/from16 v11, p5

    .line 23
    .line 24
    move-object v10, v2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    if-eqz p3, :cond_0

    .line 27
    .line 28
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_4

    .line 33
    .line 34
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->isAfterLast()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_4

    .line 39
    .line 40
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->getCount()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    goto/16 :goto_b

    .line 47
    .line 48
    :cond_2
    const/4 v1, 0x3

    .line 49
    if-ge v0, v1, :cond_3

    .line 50
    .line 51
    add-int/lit8 v6, v0, 0x1

    .line 52
    .line 53
    move-object/from16 v0, p0

    .line 54
    .line 55
    move-object/from16 v1, p3

    .line 56
    .line 57
    move-object/from16 v3, p4

    .line 58
    .line 59
    move/from16 v4, p5

    .line 60
    .line 61
    move/from16 v5, p6

    .line 62
    .line 63
    move/from16 v7, p9

    .line 64
    .line 65
    move/from16 v8, p10

    .line 66
    .line 67
    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    return v1

    .line 72
    :cond_3
    move-object/from16 v0, p0

    .line 73
    .line 74
    move-object v10, v2

    .line 75
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v2, "loadFilesCursorAndSetState too much self calls filesEntity="

    .line 78
    .line 79
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, " filesUri="

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-static {v7, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    return v8

    .line 101
    :cond_4
    move-object/from16 v0, p0

    .line 102
    .line 103
    goto/16 :goto_b

    .line 104
    .line 105
    :goto_1
    invoke-virtual {v6}, Landroid/net/Uri;->getEncodedFragment()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-static {v1}, Lcom/maxmpz/utils/ParseUtils;->х(Ljava/lang/String;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v1

    .line 113
    const-wide/16 v3, 0x0

    .line 114
    .line 115
    if-ne v11, v9, :cond_5

    .line 116
    .line 117
    cmp-long v5, v1, v3

    .line 118
    .line 119
    if-eqz v5, :cond_5

    .line 120
    .line 121
    instance-of v5, v10, Lׅ/qg1;

    .line 122
    .line 123
    if-eqz v5, :cond_5

    .line 124
    .line 125
    move-object v5, v10

    .line 126
    check-cast v5, Lׅ/qg1;

    .line 127
    .line 128
    iget-object v12, v0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 129
    .line 130
    invoke-interface {v5, v12, v1, v2}, Lׅ/qg1;->M0(Landroid/database/sqlite/SQLiteDatabase;J)J

    .line 131
    .line 132
    .line 133
    move-result-wide v12

    .line 134
    goto :goto_2

    .line 135
    :cond_5
    move-wide v12, v1

    .line 136
    :goto_2
    if-eq v11, v9, :cond_6

    .line 137
    .line 138
    const/4 v3, 0x2

    .line 139
    if-eq v11, v3, :cond_8

    .line 140
    .line 141
    const/4 v3, 0x4

    .line 142
    if-eq v11, v3, :cond_8

    .line 143
    .line 144
    move-object v13, v6

    .line 145
    move-object v4, v10

    .line 146
    goto :goto_4

    .line 147
    :cond_6
    instance-of v5, v10, Lׅ/jh1;

    .line 148
    .line 149
    if-nez v5, :cond_8

    .line 150
    .line 151
    iget-object v1, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 152
    .line 153
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    iget-object v1, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 158
    .line 159
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    cmp-long v5, v12, v3

    .line 172
    .line 173
    if-eqz v5, :cond_7

    .line 174
    .line 175
    invoke-static {v12, v13}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-virtual {v1, v3}, Landroid/net/Uri$Builder;->encodedFragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 180
    .line 181
    .line 182
    :cond_7
    const-string v3, "shs"

    .line 183
    .line 184
    const-string v4, "1"

    .line 185
    .line 186
    invoke-virtual {v1, v3, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    move-object v4, v1

    .line 194
    move-object v3, v2

    .line 195
    move-wide v1, v12

    .line 196
    goto :goto_3

    .line 197
    :cond_8
    move-object v4, v6

    .line 198
    move-object v3, v10

    .line 199
    :goto_3
    if-eqz p6, :cond_9

    .line 200
    .line 201
    move/from16 v5, p9

    .line 202
    .line 203
    invoke-direct/range {v0 .. v5}, Lׅ/eh1;->reshuffleEntity(JLׅ/ae1;Landroid/net/Uri;Z)V

    .line 204
    .line 205
    .line 206
    :cond_9
    move-object v13, v4

    .line 207
    move-object v4, v3

    .line 208
    :goto_4
    iget-object v12, v0, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 209
    .line 210
    const/16 v16, 0x0

    .line 211
    .line 212
    const/16 v18, 0x0

    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    const/4 v15, 0x0

    .line 216
    const/16 v17, 0x0

    .line 217
    .line 218
    invoke-virtual/range {v12 .. v18}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    if-eqz v1, :cond_b

    .line 223
    .line 224
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-nez v2, :cond_a

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_a
    move-object/from16 v2, p3

    .line 232
    .line 233
    move-object/from16 v3, p4

    .line 234
    .line 235
    move-object v5, v10

    .line 236
    goto :goto_7

    .line 237
    :cond_b
    :goto_5
    instance-of v2, v10, Lׅ/te1;

    .line 238
    .line 239
    if-eqz v2, :cond_a

    .line 240
    .line 241
    if-eqz p3, :cond_a

    .line 242
    .line 243
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->getPosition()I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_c

    .line 252
    .line 253
    invoke-interface/range {p3 .. p3}, Landroid/database/Cursor;->getPosition()I

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    if-ne v1, v2, :cond_d

    .line 258
    .line 259
    :cond_c
    move-object/from16 v2, p3

    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_d
    const/4 v6, 0x0

    .line 263
    move-object/from16 v1, p3

    .line 264
    .line 265
    move-object/from16 v3, p4

    .line 266
    .line 267
    move/from16 v5, p6

    .line 268
    .line 269
    move/from16 v7, p9

    .line 270
    .line 271
    move/from16 v8, p10

    .line 272
    .line 273
    move-object v2, v10

    .line 274
    move v4, v11

    .line 275
    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    return v1

    .line 280
    :goto_6
    invoke-interface {v2, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 281
    .line 282
    .line 283
    return v8

    .line 284
    :goto_7
    if-eqz v1, :cond_13

    .line 285
    .line 286
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    if-nez v10, :cond_e

    .line 291
    .line 292
    goto :goto_a

    .line 293
    :cond_e
    invoke-interface {v1}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 294
    .line 295
    .line 296
    move-result v7

    .line 297
    if-eqz v7, :cond_f

    .line 298
    .line 299
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 300
    .line 301
    .line 302
    :cond_f
    invoke-direct {v0, v3, v6}, Lׅ/eh1;->loadListMeta(Lׅ/ii1;Landroid/net/Uri;)Lׅ/dg1;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    invoke-direct {v0, v11}, Lׅ/eh1;->modesSupportCategoryNavigation(I)Z

    .line 307
    .line 308
    .line 309
    move-result v7

    .line 310
    if-eqz v7, :cond_10

    .line 311
    .line 312
    if-nez v2, :cond_11

    .line 313
    .line 314
    :cond_10
    instance-of v7, v5, Lׅ/jh1;

    .line 315
    .line 316
    if-eqz v7, :cond_12

    .line 317
    .line 318
    :cond_11
    iget-object v7, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 319
    .line 320
    iget-object v10, v0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 321
    .line 322
    invoke-static {v2, v3, v9, v7, v10}, Lׅ/ww0;->c(Landroid/database/Cursor;Lׅ/ii1;ZLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    iget-object v10, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 327
    .line 328
    iget-object v11, v0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 329
    .line 330
    const/4 v12, 0x0

    .line 331
    invoke-static {v2, v3, v12, v10, v11}, Lׅ/ww0;->c(Landroid/database/Cursor;Lׅ/ii1;ZLandroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    move-object v3, v6

    .line 336
    move-object v6, v2

    .line 337
    move-object v2, v3

    .line 338
    :goto_8
    move-object v3, v13

    .line 339
    goto :goto_9

    .line 340
    :cond_12
    const/4 v7, 0x0

    .line 341
    move-object v2, v6

    .line 342
    move-object v6, v7

    .line 343
    goto :goto_8

    .line 344
    :goto_9
    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->setFilesLoadedStateAndIncNPSerial(Landroid/database/Cursor;Landroid/net/Uri;Landroid/net/Uri;Lׅ/ie1;Lׅ/ie1;Ljava/lang/String;Ljava/lang/String;Lׅ/dg1;)V

    .line 345
    .line 346
    .line 347
    return v9

    .line 348
    :cond_13
    :goto_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    const-string v2, "loadFilesCursorAndSetState got null/empty filesCursor="

    .line 351
    .line 352
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    const-string v2, " uriToLoad="

    .line 359
    .line 360
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 371
    .line 372
    .line 373
    if-eqz v1, :cond_14

    .line 374
    .line 375
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 376
    .line 377
    .line 378
    :cond_14
    :goto_b
    return v8
.end method

.method private loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 3
    .line 4
    .line 5
    move-result-wide v6

    .line 6
    invoke-interface {p1}, Landroid/database/Cursor;->getColumnCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    :goto_0
    move-wide v8, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :goto_1
    iget-object v0, p3, Lׅ/ii1;->В:Lׅ/rg1;

    .line 24
    .line 25
    move-object v5, v0

    .line 26
    check-cast v5, Lׅ/qf1;

    .line 27
    .line 28
    const/4 v10, -0x1

    .line 29
    invoke-interface/range {v5 .. v10}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {p2, v0, p4}, Lׅ/ww0;->z(Lׅ/ie1;Landroid/net/Uri;I)Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p2, v1}, Lׅ/je1;->q1(Landroid/net/Uri;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v2, "loadFilesCursorFromCatCursor bad newFilesUri="

    .line 50
    .line 51
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "RestNowPlaying"

    .line 62
    .line 63
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    const/4 v0, -0x6

    .line 67
    return v0

    .line 68
    :cond_1
    const/4 v7, 0x0

    .line 69
    move-object v0, p0

    .line 70
    move-object v3, p1

    .line 71
    move-object v2, p2

    .line 72
    move-object v4, p3

    .line 73
    move v5, p4

    .line 74
    move/from16 v6, p5

    .line 75
    .line 76
    move/from16 v8, p6

    .line 77
    .line 78
    move/from16 v9, p7

    .line 79
    .line 80
    move/from16 v10, p8

    .line 81
    .line 82
    invoke-direct/range {v0 .. v10}, Lׅ/eh1;->loadFilesCursorAndSetState(Landroid/net/Uri;Lׅ/ie1;Landroid/database/Cursor;Lׅ/ii1;IZZIZZ)I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    iget-object v3, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 87
    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    iget-object v4, p3, Lׅ/ii1;->В:Lׅ/rg1;

    .line 91
    .line 92
    instance-of v5, v4, Lׅ/yf1;

    .line 93
    .line 94
    if-eqz v5, :cond_2

    .line 95
    .line 96
    check-cast v4, Lׅ/yf1;

    .line 97
    .line 98
    invoke-direct {p0, v3, v4, v1}, Lׅ/eh1;->moveFilesCursorToListMemorizedPosition(Landroid/database/Cursor;Lׅ/yf1;Landroid/net/Uri;)Z

    .line 99
    .line 100
    .line 101
    :cond_2
    return v2
.end method

.method private loadListMeta(Lׅ/ii1;Landroid/net/Uri;)Lׅ/dg1;
    .locals 1

    .line 1
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 2
    .line 3
    instance-of v0, p1, Lׅ/yf1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lׅ/yf1;

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    invoke-interface {p1, v0, p2}, Lׅ/yf1;->g0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)Lׅ/dg1;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method private loadNP(Z)I
    .locals 9

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lׅ/v01;->p:Lׅ/fn0;

    .line 10
    .line 11
    iget-wide v0, p1, Lׅ/gn0;->B:J

    .line 12
    .line 13
    sget-object p1, Lׅ/v01;->О:Lׅ/yf0;

    .line 14
    .line 15
    iget p1, p1, Lׅ/zf0;->А:I

    .line 16
    .line 17
    sget-object v2, Lׅ/v01;->O:Lׅ/yx1;

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 20
    .line 21
    iget v3, p0, Lׅ/eh1;->mShuffle:I

    .line 22
    .line 23
    :goto_0
    move v6, v3

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    sget-object p1, Lׅ/v01;->H:Lׅ/fn0;

    .line 26
    .line 27
    iget-wide v0, p1, Lׅ/gn0;->B:J

    .line 28
    .line 29
    sget-object p1, Lׅ/v01;->Р:Lׅ/yf0;

    .line 30
    .line 31
    iget p1, p1, Lׅ/zf0;->А:I

    .line 32
    .line 33
    sget-object v2, Lׅ/v01;->P:Lׅ/yx1;

    .line 34
    .line 35
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {p0}, Lׅ/eh1;->loadSavedShuffle()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    goto :goto_0

    .line 42
    :goto_1
    const-wide/16 v3, 0x0

    .line 43
    .line 44
    const/4 v5, -0x6

    .line 45
    cmp-long v7, v0, v3

    .line 46
    .line 47
    if-nez v7, :cond_1

    .line 48
    .line 49
    return v5

    .line 50
    :cond_1
    if-nez v2, :cond_2

    .line 51
    .line 52
    return v5

    .line 53
    :cond_2
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object v3, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 58
    .line 59
    invoke-virtual {v3, v2}, Lׅ/bf1;->x(Landroid/net/Uri;)Lׅ/ae1;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-nez v3, :cond_3

    .line 64
    .line 65
    return v5

    .line 66
    :cond_3
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v2, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const/4 v1, -0x1

    .line 79
    if-eq p1, v1, :cond_4

    .line 80
    .line 81
    const-string v1, "pos"

    .line 82
    .line 83
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const/4 v7, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v5, 0x0

    .line 97
    move-object v3, p0

    .line 98
    invoke-virtual/range {v3 .. v8}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    return p1
.end method

.method private loadSavedShuffle()I
    .locals 3

    .line 1
    sget-object v0, Lׅ/v01;->р:Lׅ/yf0;

    .line 2
    .line 3
    iget v1, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-direct {p0, v1}, Lׅ/eh1;->validateShuffle(I)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lׅ/zf0;->у(I)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lׅ/v01;->Н:Lׅ/v01;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return v2
.end method

.method private maybeToRawMode(Landroid/net/Uri;Lׅ/lc1;)I
    .locals 59

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    iget-object v11, v10, Lׅ/lc1;->B:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v1, v10, Lׅ/lc1;->А:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, v10, Lׅ/lc1;->В:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v3, -0x6

    .line 14
    const-string v4, "RestNowPlaying"

    .line 15
    .line 16
    if-nez v11, :cond_0

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "maybeToRawMode uri="

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, " path=null"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_0
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, -0x1

    .line 46
    if-nez v5, :cond_1

    .line 47
    .line 48
    sget-object v5, Lׅ/z30;->P:[Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v5}, Lׅ/ww0;->О(Ljava/lang/String;[Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v5, -0x1

    .line 56
    :goto_0
    if-ne v5, v6, :cond_2

    .line 57
    .line 58
    invoke-static {v11}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    :cond_2
    if-ne v5, v6, :cond_3

    .line 63
    .line 64
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    if-nez v7, :cond_3

    .line 69
    .line 70
    invoke-static {v2}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    :cond_3
    move v12, v5

    .line 75
    if-ne v12, v6, :cond_4

    .line 76
    .line 77
    new-instance v5, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string v6, "maybeToRawMode FAIL uri="

    .line 80
    .line 81
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v6, " no type/mimeType="

    .line 88
    .line 89
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, " readableFilename="

    .line 96
    .line 97
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, " path="

    .line 104
    .line 105
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-static {v4, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    return v3

    .line 119
    :cond_4
    iget-boolean v1, v0, Lׅ/eh1;->mRawFileMode:Z

    .line 120
    .line 121
    const/4 v13, 0x1

    .line 122
    if-nez v1, :cond_5

    .line 123
    .line 124
    invoke-direct {v0}, Lׅ/eh1;->storeNP()V

    .line 125
    .line 126
    .line 127
    iput-boolean v13, v0, Lׅ/eh1;->mRawFileMode:Z

    .line 128
    .line 129
    :cond_5
    iget-object v1, v0, Lׅ/eh1;->mTrackMetaProcessor:Lׅ/p11;

    .line 130
    .line 131
    iget-object v1, v1, Lׅ/p11;->В:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 132
    .line 133
    const/16 v3, 0x1127

    .line 134
    .line 135
    invoke-virtual {v1, v11, v12, v3}, Lcom/maxmpz/audioplayer/scanner/TagReader;->A(Ljava/lang/String;II)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    const/4 v14, 0x0

    .line 140
    if-eqz v3, :cond_6

    .line 141
    .line 142
    iget-object v1, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_6
    move-object v1, v14

    .line 146
    :goto_1
    if-nez v1, :cond_7

    .line 147
    .line 148
    new-instance v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 149
    .line 150
    invoke-direct {v1}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;-><init>()V

    .line 151
    .line 152
    .line 153
    :cond_7
    move-object v15, v1

    .line 154
    invoke-direct {v0, v11, v2, v15, v12}, Lׅ/eh1;->writeRawFileEntryIntoDb(Ljava/lang/String;Ljava/lang/String;Lcom/maxmpz/audioplayer/scanner/TagAndMeta;I)V

    .line 155
    .line 156
    .line 157
    iget-object v1, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 158
    .line 159
    invoke-virtual {v1}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 164
    .line 165
    .line 166
    move-result-object v44

    .line 167
    iget-object v1, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 168
    .line 169
    if-eqz v1, :cond_9

    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-nez v3, :cond_8

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_8
    :goto_2
    move-object/from16 v24, v1

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_9
    :goto_3
    iget-object v1, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 182
    .line 183
    const v3, 0x7f080a51

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    sget-object v3, Lׅ/a20;->a:Lׅ/mt1;

    .line 191
    .line 192
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 193
    .line 194
    if-nez v2, :cond_a

    .line 195
    .line 196
    move-object v2, v11

    .line 197
    :cond_a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-lez v3, :cond_d

    .line 202
    .line 203
    const/4 v1, 0x0

    .line 204
    const/4 v3, 0x6

    .line 205
    const/16 v4, 0x2f

    .line 206
    .line 207
    invoke-static {v2, v4, v1, v3}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-eq v1, v6, :cond_c

    .line 212
    .line 213
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    sub-int/2addr v3, v13

    .line 218
    if-ne v1, v3, :cond_b

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_b
    add-int/2addr v1, v13

    .line 222
    invoke-virtual {v2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    goto :goto_2

    .line 227
    :cond_c
    :goto_4
    move-object v1, v2

    .line 228
    goto :goto_2

    .line 229
    :cond_d
    if-nez v1, :cond_8

    .line 230
    .line 231
    const-string v1, ""

    .line 232
    .line 233
    goto :goto_2

    .line 234
    :goto_5
    invoke-virtual {v15}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->detectedLyrics()Z

    .line 235
    .line 236
    .line 237
    move-result v47

    .line 238
    invoke-direct {v0}, Lׅ/eh1;->closeCatCursor()V

    .line 239
    .line 240
    .line 241
    invoke-direct {v0}, Lׅ/eh1;->getRawFilesFakeCursor()Landroid/database/Cursor;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    iget-object v2, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 246
    .line 247
    invoke-virtual {v2}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    iget-object v2, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 252
    .line 253
    invoke-virtual {v2}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    const/4 v7, 0x0

    .line 258
    const/4 v8, 0x0

    .line 259
    const/4 v6, 0x0

    .line 260
    move-object/from16 v3, v44

    .line 261
    .line 262
    move-object/from16 v2, v44

    .line 263
    .line 264
    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->setFilesLoadedStateAndIncNPSerial(Landroid/database/Cursor;Landroid/net/Uri;Landroid/net/Uri;Lׅ/ie1;Lׅ/ie1;Ljava/lang/String;Ljava/lang/String;Lׅ/dg1;)V

    .line 265
    .line 266
    .line 267
    new-instance v1, Lׅ/m22;

    .line 268
    .line 269
    const/4 v3, 0x1

    .line 270
    iget v13, v0, Lׅ/eh1;->mNPSerialId:I

    .line 271
    .line 272
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 273
    .line 274
    .line 275
    move-result-wide v4

    .line 276
    const-wide/16 v6, 0x3e8

    .line 277
    .line 278
    div-long v17, v4, v6

    .line 279
    .line 280
    iget-object v4, v10, Lׅ/lc1;->В:Ljava/lang/String;

    .line 281
    .line 282
    iget-object v5, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 283
    .line 284
    const v6, 0x7f08085a

    .line 285
    .line 286
    .line 287
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v21

    .line 291
    iget-object v5, v0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 292
    .line 293
    const v6, 0x7f0100ee

    .line 294
    .line 295
    .line 296
    invoke-static {v5, v6}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 297
    .line 298
    .line 299
    move-result v22

    .line 300
    iget-object v5, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 301
    .line 302
    iget-object v6, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 303
    .line 304
    iget-object v7, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 305
    .line 306
    iget v8, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 307
    .line 308
    iget v10, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 309
    .line 310
    iget v15, v15, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 311
    .line 312
    sget-object v16, Lׅ/eh1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 313
    .line 314
    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 315
    .line 316
    .line 317
    move-result v48

    .line 318
    iget-object v3, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 319
    .line 320
    invoke-virtual {v3}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 321
    .line 322
    .line 323
    move-result-object v50

    .line 324
    iget-object v3, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 325
    .line 326
    invoke-virtual {v3}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 327
    .line 328
    .line 329
    move-result-object v51

    .line 330
    iget-object v3, v0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 331
    .line 332
    const/16 v56, 0x0

    .line 333
    .line 334
    const/16 v57, 0x0

    .line 335
    .line 336
    move-object v0, v1

    .line 337
    const-wide/16 v1, -0x2

    .line 338
    .line 339
    move-object/from16 v55, v3

    .line 340
    .line 341
    move-object/from16 v19, v4

    .line 342
    .line 343
    const-wide/16 v3, 0x0

    .line 344
    .line 345
    move-object/from16 v25, v5

    .line 346
    .line 347
    move-object/from16 v26, v6

    .line 348
    .line 349
    const-wide/16 v5, 0x0

    .line 350
    .line 351
    move-object/from16 v27, v7

    .line 352
    .line 353
    move/from16 v29, v8

    .line 354
    .line 355
    const-wide/16 v7, 0x0

    .line 356
    .line 357
    move/from16 v30, v10

    .line 358
    .line 359
    const-wide/16 v9, 0x0

    .line 360
    .line 361
    move-object/from16 v16, v11

    .line 362
    .line 363
    move/from16 v39, v12

    .line 364
    .line 365
    const/16 v20, 0x1

    .line 366
    .line 367
    const-wide/16 v11, 0x0

    .line 368
    .line 369
    move-object/from16 v23, v14

    .line 370
    .line 371
    const/4 v14, 0x1

    .line 372
    move/from16 v32, v15

    .line 373
    .line 374
    const/4 v15, 0x0

    .line 375
    const/16 v28, 0x1

    .line 376
    .line 377
    const v20, 0x1000003d

    .line 378
    .line 379
    .line 380
    move-object/from16 v31, v23

    .line 381
    .line 382
    const/16 v23, 0x0

    .line 383
    .line 384
    const/16 v33, 0x1

    .line 385
    .line 386
    const/16 v28, 0x0

    .line 387
    .line 388
    move-object/from16 v34, v31

    .line 389
    .line 390
    const/16 v31, 0x0

    .line 391
    .line 392
    const/16 v35, 0x1

    .line 393
    .line 394
    const/16 v33, 0x0

    .line 395
    .line 396
    move-object/from16 v36, v34

    .line 397
    .line 398
    const/16 v34, 0x0

    .line 399
    .line 400
    const/16 v37, 0x1

    .line 401
    .line 402
    const/16 v35, 0x0

    .line 403
    .line 404
    move-object/from16 v38, v36

    .line 405
    .line 406
    const/16 v36, 0x0

    .line 407
    .line 408
    const/16 v40, 0x1

    .line 409
    .line 410
    const/16 v37, 0x0

    .line 411
    .line 412
    move-object/from16 v41, v38

    .line 413
    .line 414
    const/16 v38, 0x0

    .line 415
    .line 416
    const/16 v42, 0x1

    .line 417
    .line 418
    const/16 v40, 0x0

    .line 419
    .line 420
    move-object/from16 v43, v41

    .line 421
    .line 422
    const/16 v41, 0x0

    .line 423
    .line 424
    move-object/from16 v45, v43

    .line 425
    .line 426
    const/16 v46, 0x1

    .line 427
    .line 428
    const-wide/16 v42, 0x0

    .line 429
    .line 430
    const/16 v49, 0x1

    .line 431
    .line 432
    const/16 v46, 0x0

    .line 433
    .line 434
    const/16 v52, 0x1

    .line 435
    .line 436
    const/16 v49, 0x0

    .line 437
    .line 438
    const/16 v54, 0x1

    .line 439
    .line 440
    const-wide/16 v52, 0x0

    .line 441
    .line 442
    move-object/from16 v58, v45

    .line 443
    .line 444
    move-object/from16 v45, v44

    .line 445
    .line 446
    move-object/from16 v54, p1

    .line 447
    .line 448
    const/16 v58, 0x1

    .line 449
    .line 450
    invoke-direct/range {v0 .. v57}, Lׅ/m22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/rg1;Lׅ/ie1;JLandroid/net/Uri;Lׅ/rg1;Lׅ/cy0;[B)V

    .line 451
    .line 452
    .line 453
    move-object v1, v0

    .line 454
    move-object/from16 v0, p0

    .line 455
    .line 456
    iput-object v1, v0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 457
    .line 458
    const/4 v1, 0x0

    .line 459
    iput-object v1, v0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 460
    .line 461
    iput-object v1, v0, Lׅ/eh1;->mLastStoredStateTrack:Lׅ/m22;

    .line 462
    .line 463
    return v58
.end method

.method private modesSupportCategoryNavigation(I)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method private moveFilesCursorToId(Landroid/net/Uri;)I
    .locals 11

    .line 1
    invoke-static {p1}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v3

    .line 5
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v10, 0x1

    .line 10
    cmp-long v5, v3, v1

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    const-string v1, "pos"

    .line 15
    .line 16
    invoke-static {p1, v1}, Lׅ/yy1;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    add-int/lit8 v1, p1, -0x1

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x1

    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v6, -0x1

    .line 30
    const/4 v7, -0x1

    .line 31
    invoke-static/range {v0 .. v9}, Lׅ/i2;->f(Landroid/database/Cursor;ILcom/maxmpz/utils/IdsAndPosesMap;JIIIZZ)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/4 v0, -0x1

    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    const/4 p1, -0x5

    .line 39
    return p1

    .line 40
    :cond_0
    iget-object v1, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 41
    .line 42
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 43
    .line 44
    instance-of v2, v1, Lׅ/yf1;

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    check-cast v1, Lׅ/yf1;

    .line 49
    .line 50
    invoke-direct {p0, v0, v1, p1}, Lׅ/eh1;->moveFilesCursorToListMemorizedPosition(Landroid/database/Cursor;Lׅ/yf1;Landroid/net/Uri;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    :cond_2
    :goto_0
    return v10

    .line 64
    :cond_3
    const/4 p1, -0x6

    .line 65
    return p1
.end method

.method private moveFilesCursorToListMemorizedPosition(Landroid/database/Cursor;Lׅ/yf1;Landroid/net/Uri;)Z
    .locals 11

    .line 1
    iget-object p2, p0, Lׅ/eh1;->mListMeta:Lׅ/dg1;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-boolean p3, p2, Lׅ/dg1;->А:Z

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Landroid/database/Cursor;->getColumnCount()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    const/4 v0, 0x1

    .line 14
    add-int/lit8 v2, p3, -0x1

    .line 15
    .line 16
    iget-wide v4, p2, Lׅ/dg1;->В:J

    .line 17
    .line 18
    iget v6, p2, Lׅ/dg1;->B:I

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const/4 v10, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v7, -0x1

    .line 24
    const/4 v8, -0x1

    .line 25
    move-object v1, p1

    .line 26
    invoke-static/range {v1 .. v10}, Lׅ/i2;->f(Landroid/database/Cursor;ILcom/maxmpz/utils/IdsAndPosesMap;JIIIZZ)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 p2, -0x1

    .line 31
    if-eq p1, p2, :cond_0

    .line 32
    .line 33
    return v0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method private moveToFirstNotPlayedQueueEntryOrLast()I
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    check-cast v0, Landroid/database/Cursor;

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x1

    .line 10
    invoke-interface {v0, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, -0x5

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    :try_start_0
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    const-wide/16 v5, 0x0

    .line 26
    .line 27
    cmp-long v7, v2, v5

    .line 28
    .line 29
    if-nez v7, :cond_0

    .line 30
    .line 31
    return v4

    .line 32
    :catch_0
    move-exception v0

    .line 33
    const-string v1, "RestNowPlaying"

    .line 34
    .line 35
    const-string v2, ""

    .line 36
    .line 37
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    .line 40
    return v3

    .line 41
    :cond_1
    invoke-interface {v0}, Landroid/database/Cursor;->moveToLast()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    return v4

    .line 48
    :cond_2
    invoke-interface {v0, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 49
    .line 50
    .line 51
    return v3
.end method

.method private prevCategory(Z)I
    .locals 9

    .line 4
    invoke-virtual {p0}, Lׅ/eh1;->supportsCategoryNavigation()Z

    move-result v0

    const/4 v1, -0x6

    if-nez v0, :cond_0

    return v1

    .line 5
    :cond_0
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    invoke-direct {p0}, Lׅ/eh1;->exitQueueImpl()I

    move-result p1

    return p1

    :cond_1
    const/4 v0, -0x6

    .line 7
    iget-object v1, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    if-nez v1, :cond_2

    return v0

    .line 8
    :cond_2
    invoke-interface {v1}, Landroid/database/Cursor;->getPosition()I

    move-result v2

    .line 9
    invoke-interface {v1}, Landroid/database/Cursor;->moveToPrevious()Z

    move-result v3

    if-nez v3, :cond_4

    .line 10
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    move-result v3

    if-lez v3, :cond_3

    invoke-interface {v1}, Landroid/database/Cursor;->moveToLast()Z

    move-result v3

    if-nez v3, :cond_4

    .line 11
    :cond_3
    invoke-interface {v1, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    const/4 p1, -0x4

    return p1

    .line 12
    :cond_4
    iget-object v2, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    if-nez v2, :cond_5

    .line 13
    const-string p1, "RestNowPlaying"

    const-string v1, "nextCategory !mFilesEntity"

    invoke-static {p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    return v0

    .line 14
    :cond_5
    iget-object v3, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    iget v4, p0, Lׅ/eh1;->mShuffle:I

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    move-result v1

    .line 15
    iget-object v2, v0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    if-eqz p1, :cond_6

    if-lez v1, :cond_6

    if-eqz v2, :cond_6

    .line 16
    invoke-interface {v2}, Landroid/database/Cursor;->moveToLast()Z

    :cond_6
    if-lez v1, :cond_7

    const/4 v1, 0x2

    .line 17
    :cond_7
    invoke-direct {p0, v1}, Lׅ/eh1;->updateCurrentTrack(I)I

    move-result p1

    return p1
.end method

.method private reshuffleEntity(JLׅ/ae1;Landroid/net/Uri;Z)V
    .locals 7

    .line 1
    instance-of v0, p3, Lׅ/og1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p3

    .line 6
    check-cast v1, Lׅ/og1;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 9
    .line 10
    move-wide v4, p1

    .line 11
    move-object v3, p4

    .line 12
    move v6, p5

    .line 13
    invoke-interface/range {v1 .. v6}, Lׅ/og1;->W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/eh1;->mPlayerMsgBus:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    const p2, 0x7f0d0314

    .line 19
    .line 20
    .line 21
    const/4 p4, 0x0

    .line 22
    invoke-interface {p1, p2, p4, p4, p3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private resolveFilesEntity(Landroid/net/Uri;)Lׅ/ie1;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lׅ/ie1;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    instance-of v1, v0, Lׅ/qf1;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Lׅ/qf1;

    .line 16
    .line 17
    invoke-interface {v0}, Lׅ/qf1;->О()Lׅ/rg1;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    instance-of v1, v0, Lׅ/ie1;

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "toUriCore failed to match filesUri="

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, " entity="

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v0, "RestNowPlaying"

    .line 48
    .line 49
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    return-object p1

    .line 54
    :cond_1
    check-cast v0, Lׅ/ie1;

    .line 55
    .line 56
    return-object v0
.end method

.method private resolveTrackFilesUriForCatUriMatch(JJJJJ)Landroid/net/Uri;
    .locals 14

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/qf1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lׅ/qf1;

    .line 11
    .line 12
    iget-object v3, p0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 13
    .line 14
    move-wide v4, p1

    .line 15
    move-wide/from16 v6, p3

    .line 16
    .line 17
    move-wide/from16 v8, p5

    .line 18
    .line 19
    move-wide/from16 v10, p7

    .line 20
    .line 21
    move-wide/from16 v12, p9

    .line 22
    .line 23
    invoke-interface/range {v2 .. v13}, Lׅ/qf1;->q0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    return-object v0
.end method

.method private restoreNP(Z)I
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/eh1;->loadNP(Z)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lׅ/eh1;->closeNowPlaying()V

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    return p1

    .line 15
    :cond_1
    return v0
.end method

.method private restoreNPFromRawFileMode()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 3
    .line 4
    invoke-direct {p0, v0}, Lׅ/eh1;->restoreNP(Z)I

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private setFilesLoadedStateAndIncNPSerial(Landroid/database/Cursor;Landroid/net/Uri;Landroid/net/Uri;Lׅ/ie1;Lׅ/ie1;Ljava/lang/String;Ljava/lang/String;Lׅ/dg1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->closeFilesCursor()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/eh1;->mActualLoadedFilesListUri:Landroid/net/Uri;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/eh1;->mActualLoadedFilesEntity:Lׅ/ie1;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/eh1;->mNextCategoryLabel:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p6, p0, Lׅ/eh1;->mPrevCategoryLabel:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lׅ/eh1;->mListMeta:Lׅ/dg1;

    .line 19
    .line 20
    invoke-direct {p0}, Lׅ/eh1;->incNPSerial()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private setHasPendingQueue(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 7
    .line 8
    sget-object v0, Lׅ/v01;->о:Lׅ/gh;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lׅ/hh;->у(Z)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lׅ/v01;->Н:Lׅ/v01;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Lׅ/m30;->c(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private shouldMoveToQueueAfterList()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lׅ/p20;->R:Lׅ/pt1;

    .line 12
    .line 13
    iget v0, v0, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq v0, v2, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method private shouldMoveToQueueAfterSong()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lׅ/p20;->R:Lׅ/pt1;

    .line 12
    .line 13
    iget v0, v0, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    :cond_0
    return v2

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return v0
.end method

.method private showQueueToast(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f010476

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const p1, 0x7f0809dd

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const p1, 0x7f08025c

    .line 17
    .line 18
    .line 19
    :goto_0
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/16 v3, 0x3e8

    .line 25
    .line 26
    invoke-static {v0, v1, p1, v2, v3}, Lׅ/iz1;->A(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private startQueueIfNeededOnList()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->shouldMoveToQueueAfterList()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x6

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0, v1}, Lׅ/eh1;->startQueueImpl(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    return v1
.end method

.method private startQueueIfNeededOnNext()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->shouldMoveToQueueAfterSong()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x6

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0, v1}, Lׅ/eh1;->startQueueImpl(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0

    .line 13
    :cond_0
    return v1
.end method

.method private startQueueImpl(I)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 3
    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->getQueueUnplayedSongs()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    iget p1, p0, Lׅ/eh1;->mShuffle:I

    .line 13
    .line 14
    sget-object v1, Lׅ/a20;->С:Lׅ/mt1;

    .line 15
    .line 16
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    if-ne p1, v3, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    :cond_2
    :goto_0
    iget-object v1, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 27
    .line 28
    invoke-virtual {v1}, Lׅ/bf1;->getQueue()Lׅ/jh1;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-direct {p0, v1, v3, p1, v0}, Lׅ/eh1;->toUriCore(Landroid/net/Uri;ZIZ)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-lez p1, :cond_3

    .line 41
    .line 42
    invoke-direct {p0}, Lׅ/eh1;->moveToFirstNotPlayedQueueEntryOrLast()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-lez p1, :cond_3

    .line 47
    .line 48
    invoke-direct {p0, v3}, Lׅ/eh1;->showQueueToast(Z)V

    .line 49
    .line 50
    .line 51
    return v2

    .line 52
    :cond_3
    return p1
.end method

.method private storeNP()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    const-string v1, "RestNowPlaying"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "attempt to store raw np, queueMode="

    .line 10
    .line 11
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, " mRawFileMode="

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-boolean v2, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object v0, p0, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 40
    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    const-string v0, "storeNP attempt to store empty np"

    .line 44
    .line 45
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-direct {p0}, Lׅ/eh1;->getCurrentId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-direct {p0}, Lׅ/eh1;->getCurrentPosHint()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    sget-object v4, Lׅ/v01;->p:Lׅ/fn0;

    .line 64
    .line 65
    invoke-virtual {v4, v1, v2}, Lׅ/gn0;->у(J)V

    .line 66
    .line 67
    .line 68
    sget-object v1, Lׅ/v01;->О:Lׅ/yf0;

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Lׅ/zf0;->у(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sget-object v1, Lׅ/v01;->O:Lׅ/yx1;

    .line 78
    .line 79
    invoke-virtual {v1, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    sget-object v4, Lׅ/v01;->H:Lׅ/fn0;

    .line 84
    .line 85
    invoke-virtual {v4, v1, v2}, Lׅ/gn0;->у(J)V

    .line 86
    .line 87
    .line 88
    sget-object v1, Lׅ/v01;->Р:Lׅ/yf0;

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Lׅ/zf0;->у(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sget-object v1, Lׅ/v01;->P:Lׅ/yx1;

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget v0, p0, Lׅ/eh1;->mShuffle:I

    .line 103
    .line 104
    sget-object v1, Lׅ/v01;->р:Lׅ/yf0;

    .line 105
    .line 106
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 107
    .line 108
    .line 109
    :goto_0
    sget-object v0, Lׅ/v01;->Н:Lׅ/v01;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method private toFileUriAndMaybeRawMode(Landroid/net/Uri;Landroid/content/Intent;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/eh1;->mSafCtx:Lׅ/gk1;

    .line 4
    .line 5
    invoke-static {v0, v1, p0, p1, p2}, Lׅ/th;->f(Landroid/content/Context;Lׅ/gk1;Lׅ/mc1;Landroid/net/Uri;Landroid/content/Intent;)Lׅ/lc1;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget v0, p2, Lׅ/lc1;->A:I

    .line 10
    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2}, Lׅ/eh1;->maybeToRawMode(Landroid/net/Uri;Lׅ/lc1;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method private toUriCore(Landroid/net/Uri;ZIZ)I
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    const-string v2, "PSRnpUtils"

    .line 6
    .line 7
    const-string v0, "shf"

    .line 8
    .line 9
    invoke-virtual {v12, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, -0x1

    .line 18
    const-string v5, ""

    .line 19
    .line 20
    const/4 v6, 0x4

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    const/16 v3, 0xa

    .line 24
    .line 25
    :try_start_0
    invoke-static {v0, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    if-ltz v0, :cond_0

    .line 30
    .line 31
    if-gt v0, v6, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 36
    .line 37
    .line 38
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v3, "invalid shuffle for uri="

    .line 41
    .line 42
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    :cond_1
    const/4 v0, -0x1

    .line 56
    :goto_0
    if-ne v0, v4, :cond_2

    .line 57
    .line 58
    iget v0, v1, Lׅ/eh1;->mShuffle:I

    .line 59
    .line 60
    :cond_2
    move/from16 v2, p3

    .line 61
    .line 62
    if-eq v2, v4, :cond_3

    .line 63
    .line 64
    move v0, v2

    .line 65
    :cond_3
    invoke-direct {v1, v0}, Lׅ/eh1;->validateShuffle(I)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget v2, v1, Lׅ/eh1;->mShuffle:I

    .line 70
    .line 71
    const/4 v13, 0x1

    .line 72
    const/4 v7, 0x0

    .line 73
    if-eq v2, v0, :cond_4

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    const/4 v2, 0x0

    .line 78
    :goto_1
    if-eqz v0, :cond_5

    .line 79
    .line 80
    const-string v3, "reshf"

    .line 81
    .line 82
    invoke-virtual {v12, v3, v7}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    move v10, v3

    .line 87
    move/from16 v3, p2

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    const/4 v3, 0x0

    .line 91
    const/4 v10, 0x0

    .line 92
    :goto_2
    invoke-direct/range {p0 .. p1}, Lׅ/eh1;->resolveFilesEntity(Landroid/net/Uri;)Lׅ/ie1;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-nez v4, :cond_6

    .line 97
    .line 98
    const/16 p2, -0x6

    .line 99
    .line 100
    goto/16 :goto_7

    .line 101
    .line 102
    :cond_6
    const/4 v9, 0x2

    .line 103
    if-ne v0, v13, :cond_7

    .line 104
    .line 105
    if-nez p4, :cond_7

    .line 106
    .line 107
    instance-of v11, v4, Lׅ/ng1;

    .line 108
    .line 109
    if-eqz v11, :cond_7

    .line 110
    .line 111
    const/4 v0, 0x2

    .line 112
    :cond_7
    invoke-static {v4, v12, v0}, Lׅ/ww0;->z(Lׅ/ie1;Landroid/net/Uri;I)Landroid/net/Uri;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    invoke-virtual {v4}, Lׅ/je1;->c1()Lׅ/rg1;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    invoke-interface {v14}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 121
    .line 122
    .line 123
    move-result-object v15

    .line 124
    invoke-virtual {v15}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object v15

    .line 128
    invoke-virtual {v4, v11}, Lׅ/je1;->х(Landroid/net/Uri;)J

    .line 129
    .line 130
    .line 131
    move-result-wide v16

    .line 132
    const-wide/16 v20, 0x0

    .line 133
    .line 134
    cmp-long v18, v16, v20

    .line 135
    .line 136
    const/16 p2, -0x6

    .line 137
    .line 138
    if-eqz v18, :cond_8

    .line 139
    .line 140
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-virtual {v15, v8}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 145
    .line 146
    .line 147
    :cond_8
    const/4 v8, 0x3

    .line 148
    const/16 p3, 0x1

    .line 149
    .line 150
    const-string v13, "1"

    .line 151
    .line 152
    if-eq v0, v8, :cond_9

    .line 153
    .line 154
    if-ne v0, v6, :cond_a

    .line 155
    .line 156
    :cond_9
    const-string v6, "shs"

    .line 157
    .line 158
    invoke-virtual {v15, v6, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 159
    .line 160
    .line 161
    :cond_a
    if-ne v0, v9, :cond_b

    .line 162
    .line 163
    sget-object v6, Lׅ/p20;->V:Lׅ/mt1;

    .line 164
    .line 165
    iget-boolean v6, v6, Lׅ/hh;->А:Z

    .line 166
    .line 167
    if-eqz v6, :cond_b

    .line 168
    .line 169
    instance-of v6, v4, Lׅ/te1;

    .line 170
    .line 171
    if-eqz v6, :cond_b

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_b
    const-string v6, "no_empty"

    .line 175
    .line 176
    invoke-virtual {v15, v6, v13}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 177
    .line 178
    .line 179
    :goto_3
    new-instance v6, Lׅ/ii1;

    .line 180
    .line 181
    invoke-virtual {v15}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 182
    .line 183
    .line 184
    move-result-object v13

    .line 185
    invoke-direct {v6, v14, v13}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 186
    .line 187
    .line 188
    move-object v15, v14

    .line 189
    check-cast v15, Lׅ/of1;

    .line 190
    .line 191
    invoke-virtual {v4, v11}, Lׅ/je1;->х(Landroid/net/Uri;)J

    .line 192
    .line 193
    .line 194
    move-result-wide v7

    .line 195
    instance-of v15, v14, Lׅ/qf1;

    .line 196
    .line 197
    if-eqz v15, :cond_e

    .line 198
    .line 199
    move-object v15, v14

    .line 200
    check-cast v15, Lׅ/qf1;

    .line 201
    .line 202
    move/from16 v19, v2

    .line 203
    .line 204
    iget-object v2, v1, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 205
    .line 206
    if-ne v0, v9, :cond_c

    .line 207
    .line 208
    sget-object v9, Lׅ/p20;->V:Lׅ/mt1;

    .line 209
    .line 210
    iget-boolean v9, v9, Lׅ/hh;->А:Z

    .line 211
    .line 212
    if-eqz v9, :cond_c

    .line 213
    .line 214
    const/4 v9, 0x1

    .line 215
    goto :goto_4

    .line 216
    :cond_c
    const/4 v9, 0x0

    .line 217
    :goto_4
    invoke-interface {v15, v2, v7, v8, v9}, Lׅ/qf1;->M(Landroid/database/sqlite/SQLiteDatabase;JZ)J

    .line 218
    .line 219
    .line 220
    move-result-wide v22

    .line 221
    cmp-long v2, v22, v7

    .line 222
    .line 223
    if-eqz v2, :cond_d

    .line 224
    .line 225
    const/4 v2, 0x1

    .line 226
    goto :goto_5

    .line 227
    :cond_d
    const/4 v2, 0x0

    .line 228
    :goto_5
    move-wide/from16 v7, v22

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_e
    move/from16 v19, v2

    .line 232
    .line 233
    const/4 v2, 0x0

    .line 234
    :goto_6
    iget-boolean v9, v1, Lׅ/eh1;->mRawFileMode:Z

    .line 235
    .line 236
    if-eqz v9, :cond_11

    .line 237
    .line 238
    instance-of v9, v4, Lׅ/mh1;

    .line 239
    .line 240
    if-eqz v9, :cond_10

    .line 241
    .line 242
    iget-object v0, v1, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 243
    .line 244
    if-eqz v0, :cond_f

    .line 245
    .line 246
    invoke-virtual {v0}, Lׅ/m22;->p()Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_f

    .line 251
    .line 252
    return p3

    .line 253
    :cond_f
    :goto_7
    return p2

    .line 254
    :cond_10
    const/4 v15, 0x0

    .line 255
    iput-boolean v15, v1, Lׅ/eh1;->mRawFileMode:Z

    .line 256
    .line 257
    :cond_11
    iget-object v9, v1, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 258
    .line 259
    if-eqz v9, :cond_13

    .line 260
    .line 261
    if-eqz v19, :cond_12

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :cond_12
    const/4 v9, 0x0

    .line 265
    goto :goto_9

    .line 266
    :cond_13
    :goto_8
    const/4 v9, 0x1

    .line 267
    :goto_9
    invoke-virtual {v13}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v18

    .line 271
    if-eqz v18, :cond_14

    .line 272
    .line 273
    move-object/from16 v15, v18

    .line 274
    .line 275
    :goto_a
    move/from16 v22, v2

    .line 276
    .line 277
    goto :goto_b

    .line 278
    :cond_14
    move-object v15, v5

    .line 279
    goto :goto_a

    .line 280
    :goto_b
    iget-object v2, v1, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 281
    .line 282
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 283
    .line 284
    invoke-virtual {v2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v3, :cond_15

    .line 293
    .line 294
    if-nez v9, :cond_15

    .line 295
    .line 296
    if-eqz v2, :cond_16

    .line 297
    .line 298
    const/4 v15, 0x1

    .line 299
    if-ne v0, v15, :cond_15

    .line 300
    .line 301
    goto :goto_c

    .line 302
    :cond_15
    move/from16 v23, v0

    .line 303
    .line 304
    goto :goto_d

    .line 305
    :cond_16
    :goto_c
    sget-object v15, Lׅ/p20;->o2:Lׅ/mt1;

    .line 306
    .line 307
    iget-boolean v15, v15, Lׅ/hh;->А:Z

    .line 308
    .line 309
    if-eqz v15, :cond_15

    .line 310
    .line 311
    iget-object v15, v1, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 312
    .line 313
    invoke-interface {v15}, Landroid/database/Cursor;->getCount()I

    .line 314
    .line 315
    .line 316
    move-result v15

    .line 317
    move/from16 v23, v0

    .line 318
    .line 319
    sget v0, Lׅ/ie;->x:I

    .line 320
    .line 321
    if-le v15, v0, :cond_17

    .line 322
    .line 323
    const/4 v3, 0x0

    .line 324
    :cond_17
    :goto_d
    const-string v0, "RestNowPlaying"

    .line 325
    .line 326
    if-nez v9, :cond_1e

    .line 327
    .line 328
    if-eqz v2, :cond_1e

    .line 329
    .line 330
    if-nez v3, :cond_1e

    .line 331
    .line 332
    iget-object v2, v1, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 333
    .line 334
    instance-of v2, v2, Lׅ/lh1;

    .line 335
    .line 336
    if-eqz v2, :cond_18

    .line 337
    .line 338
    move-object/from16 v17, v6

    .line 339
    .line 340
    move-object v2, v11

    .line 341
    move/from16 v11, v22

    .line 342
    .line 343
    move/from16 v9, v23

    .line 344
    .line 345
    const/4 v1, 0x3

    .line 346
    const/4 v15, 0x1

    .line 347
    move-wide/from16 v22, v7

    .line 348
    .line 349
    move v7, v3

    .line 350
    move-object v8, v4

    .line 351
    goto/16 :goto_f

    .line 352
    .line 353
    :cond_18
    iget-object v2, v1, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 354
    .line 355
    if-eqz v2, :cond_1b

    .line 356
    .line 357
    invoke-virtual {v11}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v9

    .line 361
    if-eqz v9, :cond_19

    .line 362
    .line 363
    move-object v5, v9

    .line 364
    :cond_19
    invoke-virtual {v2}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v5

    .line 372
    if-eqz v5, :cond_1b

    .line 373
    .line 374
    invoke-virtual {v11}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v5

    .line 378
    invoke-virtual {v2}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-static {v5, v2}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-nez v2, :cond_1a

    .line 387
    .line 388
    goto :goto_e

    .line 389
    :cond_1a
    move v7, v3

    .line 390
    move/from16 v6, v23

    .line 391
    .line 392
    const/4 v15, 0x1

    .line 393
    goto/16 :goto_16

    .line 394
    .line 395
    :cond_1b
    :goto_e
    iget-object v14, v1, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 396
    .line 397
    if-eqz v14, :cond_1c

    .line 398
    .line 399
    const/16 v19, 0x0

    .line 400
    .line 401
    move-object/from16 v17, v6

    .line 402
    .line 403
    move-wide v15, v7

    .line 404
    move-object/from16 v18, v11

    .line 405
    .line 406
    invoke-static/range {v14 .. v19}, Lׅ/ww0;->m(Landroid/database/Cursor;JLׅ/ii1;Landroid/net/Uri;Z)J

    .line 407
    .line 408
    .line 409
    move-result-wide v5

    .line 410
    move-object/from16 v2, v17

    .line 411
    .line 412
    cmp-long v7, v5, v20

    .line 413
    .line 414
    if-nez v7, :cond_1d

    .line 415
    .line 416
    new-instance v3, Ljava/lang/StringBuilder;

    .line 417
    .line 418
    const-string v4, "toUriCore FAIL 2 to move catCursor catCursor.count="

    .line 419
    .line 420
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-interface {v14}, Landroid/database/Cursor;->getCount()I

    .line 424
    .line 425
    .line 426
    move-result v4

    .line 427
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    const-string v4, " currentCatId="

    .line 431
    .line 432
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    const-string v4, " catListUriMatch="

    .line 439
    .line 440
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 451
    .line 452
    .line 453
    return p2

    .line 454
    :cond_1c
    move-object v2, v6

    .line 455
    move-object/from16 v18, v11

    .line 456
    .line 457
    :cond_1d
    const/4 v9, 0x0

    .line 458
    move/from16 v11, p4

    .line 459
    .line 460
    move-object v5, v2

    .line 461
    move v7, v3

    .line 462
    move-object v3, v4

    .line 463
    move-object v4, v14

    .line 464
    move-object/from16 v2, v18

    .line 465
    .line 466
    move/from16 v8, v22

    .line 467
    .line 468
    move/from16 v6, v23

    .line 469
    .line 470
    invoke-direct/range {v1 .. v11}, Lׅ/eh1;->loadFilesCursorAndSetState(Landroid/net/Uri;Lׅ/ie1;Landroid/database/Cursor;Lׅ/ii1;IZZIZZ)I

    .line 471
    .line 472
    .line 473
    move-result v2

    .line 474
    move-object/from16 v1, p0

    .line 475
    .line 476
    move v15, v2

    .line 477
    goto/16 :goto_16

    .line 478
    .line 479
    :cond_1e
    move-object/from16 v17, v6

    .line 480
    .line 481
    move-object v2, v11

    .line 482
    move/from16 v11, v22

    .line 483
    .line 484
    move/from16 v9, v23

    .line 485
    .line 486
    const/4 v1, 0x3

    .line 487
    move-wide/from16 v22, v7

    .line 488
    .line 489
    move v7, v3

    .line 490
    move-object v8, v4

    .line 491
    const/4 v15, 0x1

    .line 492
    :goto_f
    if-eq v9, v15, :cond_26

    .line 493
    .line 494
    instance-of v3, v14, Lׅ/ie1;

    .line 495
    .line 496
    if-nez v3, :cond_26

    .line 497
    .line 498
    if-eq v9, v1, :cond_20

    .line 499
    .line 500
    const/4 v1, 0x4

    .line 501
    if-ne v9, v1, :cond_1f

    .line 502
    .line 503
    goto :goto_10

    .line 504
    :cond_1f
    const/4 v15, 0x0

    .line 505
    goto :goto_11

    .line 506
    :cond_20
    :goto_10
    const/4 v15, 0x1

    .line 507
    :goto_11
    if-eqz v7, :cond_22

    .line 508
    .line 509
    if-eqz v15, :cond_22

    .line 510
    .line 511
    move-object/from16 v1, p0

    .line 512
    .line 513
    move-object v5, v2

    .line 514
    move v6, v10

    .line 515
    move-object v4, v14

    .line 516
    move-wide/from16 v2, v22

    .line 517
    .line 518
    invoke-direct/range {v1 .. v6}, Lׅ/eh1;->reshuffleEntity(JLׅ/ae1;Landroid/net/Uri;Z)V

    .line 519
    .line 520
    .line 521
    move-wide/from16 v29, v2

    .line 522
    .line 523
    move-object v2, v5

    .line 524
    move-wide/from16 v5, v29

    .line 525
    .line 526
    instance-of v3, v4, Lׅ/se1;

    .line 527
    .line 528
    if-eqz v3, :cond_21

    .line 529
    .line 530
    const-string v3, "shf_no_cur"

    .line 531
    .line 532
    const/4 v15, 0x0

    .line 533
    invoke-virtual {v12, v3, v15}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    if-eqz v3, :cond_21

    .line 538
    .line 539
    const/4 v15, 0x1

    .line 540
    goto :goto_12

    .line 541
    :cond_21
    const/4 v15, 0x0

    .line 542
    :goto_12
    move/from16 v19, v15

    .line 543
    .line 544
    goto :goto_13

    .line 545
    :cond_22
    move-object/from16 v1, p0

    .line 546
    .line 547
    move-wide/from16 v5, v22

    .line 548
    .line 549
    const/16 v19, 0x0

    .line 550
    .line 551
    :goto_13
    iget-object v3, v1, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 552
    .line 553
    const/16 v27, 0x0

    .line 554
    .line 555
    const/16 v28, 0x0

    .line 556
    .line 557
    const/16 v24, 0x0

    .line 558
    .line 559
    const/16 v25, 0x0

    .line 560
    .line 561
    const/16 v26, 0x0

    .line 562
    .line 563
    move-object/from16 v22, v3

    .line 564
    .line 565
    move-object/from16 v23, v13

    .line 566
    .line 567
    invoke-virtual/range {v22 .. v28}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 568
    .line 569
    .line 570
    move-result-object v14

    .line 571
    move-object/from16 v3, v23

    .line 572
    .line 573
    if-nez v14, :cond_23

    .line 574
    .line 575
    new-instance v2, Ljava/lang/StringBuilder;

    .line 576
    .line 577
    const-string v4, "toUriCore got null catCursor uri="

    .line 578
    .line 579
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 590
    .line 591
    .line 592
    return p2

    .line 593
    :cond_23
    invoke-interface {v14}, Landroid/database/Cursor;->getCount()I

    .line 594
    .line 595
    .line 596
    move-result v4

    .line 597
    if-nez v4, :cond_24

    .line 598
    .line 599
    new-instance v2, Ljava/lang/StringBuilder;

    .line 600
    .line 601
    const-string v4, "toUriCore got empty catCursor uri="

    .line 602
    .line 603
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 614
    .line 615
    .line 616
    invoke-interface {v14}, Landroid/database/Cursor;->close()V

    .line 617
    .line 618
    .line 619
    return p2

    .line 620
    :cond_24
    invoke-interface {v14}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 621
    .line 622
    .line 623
    move-result v3

    .line 624
    if-eqz v3, :cond_25

    .line 625
    .line 626
    invoke-interface {v14}, Landroid/database/Cursor;->moveToFirst()Z

    .line 627
    .line 628
    .line 629
    :cond_25
    move-object/from16 v18, v2

    .line 630
    .line 631
    move-wide v15, v5

    .line 632
    invoke-static/range {v14 .. v19}, Lׅ/ww0;->m(Landroid/database/Cursor;JLׅ/ii1;Landroid/net/Uri;Z)J

    .line 633
    .line 634
    .line 635
    move-object/from16 v2, v18

    .line 636
    .line 637
    :goto_14
    move v6, v9

    .line 638
    move-object v4, v14

    .line 639
    goto :goto_15

    .line 640
    :cond_26
    move-object/from16 v1, p0

    .line 641
    .line 642
    instance-of v3, v8, Lׅ/jh1;

    .line 643
    .line 644
    if-eqz v3, :cond_28

    .line 645
    .line 646
    iget-object v3, v1, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 647
    .line 648
    if-eqz v3, :cond_27

    .line 649
    .line 650
    invoke-direct {v1}, Lׅ/eh1;->isQueueMode()Z

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    if-nez v3, :cond_27

    .line 655
    .line 656
    invoke-direct {v1}, Lׅ/eh1;->storeNP()V

    .line 657
    .line 658
    .line 659
    :cond_27
    const/4 v15, 0x0

    .line 660
    invoke-direct {v1, v15}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 661
    .line 662
    .line 663
    :cond_28
    const/4 v14, 0x0

    .line 664
    goto :goto_14

    .line 665
    :goto_15
    const/4 v9, 0x0

    .line 666
    move-object v3, v8

    .line 667
    move v8, v11

    .line 668
    move-object/from16 v5, v17

    .line 669
    .line 670
    move/from16 v11, p4

    .line 671
    .line 672
    invoke-direct/range {v1 .. v11}, Lׅ/eh1;->loadFilesCursorAndSetState(Landroid/net/Uri;Lׅ/ie1;Landroid/database/Cursor;Lׅ/ii1;IZZIZZ)I

    .line 673
    .line 674
    .line 675
    move-result v15

    .line 676
    if-lez v15, :cond_29

    .line 677
    .line 678
    invoke-direct {v1}, Lׅ/eh1;->closeCatCursor()V

    .line 679
    .line 680
    .line 681
    iput-object v4, v1, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 682
    .line 683
    iput-object v5, v1, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 684
    .line 685
    :cond_29
    :goto_16
    invoke-direct {v1}, Lׅ/eh1;->isQueueMode()Z

    .line 686
    .line 687
    .line 688
    move-result v2

    .line 689
    if-lez v15, :cond_2f

    .line 690
    .line 691
    const/4 v3, 0x1

    .line 692
    if-ne v6, v3, :cond_2a

    .line 693
    .line 694
    if-eqz v7, :cond_2a

    .line 695
    .line 696
    if-eqz v2, :cond_2f

    .line 697
    .line 698
    :cond_2a
    invoke-direct/range {p0 .. p1}, Lׅ/eh1;->moveFilesCursorToId(Landroid/net/Uri;)I

    .line 699
    .line 700
    .line 701
    move-result v4

    .line 702
    if-gez v4, :cond_2e

    .line 703
    .line 704
    if-eqz v2, :cond_2b

    .line 705
    .line 706
    invoke-direct {v1}, Lׅ/eh1;->moveToFirstNotPlayedQueueEntryOrLast()I

    .line 707
    .line 708
    .line 709
    move-result v13

    .line 710
    goto :goto_17

    .line 711
    :cond_2b
    if-gez v4, :cond_2c

    .line 712
    .line 713
    new-instance v2, Ljava/lang/StringBuilder;

    .line 714
    .line 715
    const-string v5, "toUriCore FAIL to moveFilesCursorToId uri="

    .line 716
    .line 717
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 721
    .line 722
    .line 723
    const-string v5, " res="

    .line 724
    .line 725
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 726
    .line 727
    .line 728
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 729
    .line 730
    .line 731
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v2

    .line 735
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 736
    .line 737
    .line 738
    :cond_2c
    iget-object v2, v1, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 739
    .line 740
    if-gez v4, :cond_2d

    .line 741
    .line 742
    if-eqz v2, :cond_2d

    .line 743
    .line 744
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 745
    .line 746
    .line 747
    move-result v5

    .line 748
    if-lez v5, :cond_2d

    .line 749
    .line 750
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 751
    .line 752
    .line 753
    move-result v2

    .line 754
    if-eqz v2, :cond_2d

    .line 755
    .line 756
    const/4 v13, 0x1

    .line 757
    goto :goto_17

    .line 758
    :cond_2d
    if-gez v4, :cond_2e

    .line 759
    .line 760
    new-instance v2, Ljava/lang/StringBuilder;

    .line 761
    .line 762
    const-string v3, "toUriCore FAIL to moveFilesCursorToId to first item uri="

    .line 763
    .line 764
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 765
    .line 766
    .line 767
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 768
    .line 769
    .line 770
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 771
    .line 772
    .line 773
    move-result-object v2

    .line 774
    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 775
    .line 776
    .line 777
    :cond_2e
    move v13, v4

    .line 778
    goto :goto_17

    .line 779
    :cond_2f
    move v13, v15

    .line 780
    :goto_17
    if-lez v13, :cond_30

    .line 781
    .line 782
    invoke-direct {v1, v6}, Lׅ/eh1;->commitShuffle(I)V

    .line 783
    .line 784
    .line 785
    :cond_30
    return v13
.end method

.method private updateCurrentTrack(I)I
    .locals 1

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 5
    .line 6
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-direct {p0}, Lׅ/eh1;->getCurrentTrack()Lׅ/m22;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 16
    .line 17
    :cond_1
    :goto_0
    return p1
.end method

.method private validateShuffle(I)I
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-gt p1, v0, :cond_0

    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v1, "invalid shuffle="

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string v0, "RestNowPlaying"

    .line 22
    .line 23
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method private writeRawFileEntryIntoDb(Ljava/lang/String;Ljava/lang/String;Lcom/maxmpz/audioplayer/scanner/TagAndMeta;I)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-static/range {p1 .. p1}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    move-object v3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object/from16 v3, p1

    .line 14
    .line 15
    move-object/from16 v2, p2

    .line 16
    .line 17
    :goto_0
    iget v4, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 18
    .line 19
    const/4 v5, 0x4

    .line 20
    and-int/2addr v4, v5

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x1

    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v4, 0x0

    .line 28
    :goto_1
    iget-object v8, v1, Lׅ/eh1;->mStringBuilder:Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 31
    .line 32
    .line 33
    sget-object v6, Lׅ/z30;->Р:Lׅ/es2;

    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static/range {p4 .. p4}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    iget-object v9, v1, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 43
    .line 44
    invoke-virtual {v9}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    iget-object v10, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 49
    .line 50
    const v11, 0x7f080126

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    iget-object v11, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 58
    .line 59
    const v12, 0x7f080361

    .line 60
    .line 61
    .line 62
    invoke-virtual {v11, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    iget-object v12, v1, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 67
    .line 68
    const v13, 0x7f0809e6

    .line 69
    .line 70
    .line 71
    invoke-virtual {v12, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    if-eqz v6, :cond_2

    .line 76
    .line 77
    iget-object v6, v6, Lׅ/z30;->B:Ljava/lang/String;

    .line 78
    .line 79
    :goto_2
    move-object v13, v6

    .line 80
    goto :goto_3

    .line 81
    :cond_2
    const/4 v6, 0x0

    .line 82
    goto :goto_2

    .line 83
    :goto_3
    iget v14, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 84
    .line 85
    iget v15, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 86
    .line 87
    iget v6, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 88
    .line 89
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    const/16 v17, 0x0

    .line 93
    .line 94
    move/from16 v16, v6

    .line 95
    .line 96
    move-object v9, v10

    .line 97
    move-object v10, v11

    .line 98
    move-object v11, v12

    .line 99
    move/from16 v12, p4

    .line 100
    .line 101
    invoke-static/range {v8 .. v17}, Lׅ/je1;->b1(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    iget-object v8, v1, Lׅ/eh1;->mRawFileSt:Landroid/database/sqlite/SQLiteStatement;

    .line 109
    .line 110
    move-object/from16 v9, p1

    .line 111
    .line 112
    invoke-virtual {v8, v7, v9}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const/4 v7, 0x2

    .line 116
    invoke-virtual {v8, v7, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v2}, Lׅ/vp0;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    const/4 v7, 0x3

    .line 124
    invoke-virtual {v8, v7, v3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v3, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_3

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_3
    iget-object v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 137
    .line 138
    :goto_4
    invoke-virtual {v8, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 142
    .line 143
    const-string v3, ""

    .line 144
    .line 145
    if-nez v2, :cond_4

    .line 146
    .line 147
    move-object v2, v3

    .line 148
    :cond_4
    const/4 v5, 0x5

    .line 149
    invoke-virtual {v8, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 153
    .line 154
    if-nez v2, :cond_5

    .line 155
    .line 156
    move-object v2, v3

    .line 157
    :cond_5
    const/4 v5, 0x6

    .line 158
    invoke-virtual {v8, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 162
    .line 163
    int-to-long v9, v2

    .line 164
    const/4 v2, 0x7

    .line 165
    invoke-virtual {v8, v2, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 166
    .line 167
    .line 168
    move/from16 v12, p4

    .line 169
    .line 170
    int-to-long v9, v12

    .line 171
    const/16 v2, 0x8

    .line 172
    .line 173
    invoke-virtual {v8, v2, v9, v10}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 174
    .line 175
    .line 176
    int-to-long v4, v4

    .line 177
    const/16 v2, 0x9

    .line 178
    .line 179
    invoke-virtual {v8, v2, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 180
    .line 181
    .line 182
    iget v2, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 183
    .line 184
    int-to-long v4, v2

    .line 185
    const/16 v2, 0xa

    .line 186
    .line 187
    invoke-virtual {v8, v2, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 188
    .line 189
    .line 190
    const/16 v2, 0xb

    .line 191
    .line 192
    invoke-virtual {v8, v2, v6}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->detectedLyrics()Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_6

    .line 200
    .line 201
    const-wide/16 v4, 0x1

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_6
    const-wide/16 v4, 0x0

    .line 205
    .line 206
    :goto_5
    const/16 v0, 0xc

    .line 207
    .line 208
    invoke-virtual {v8, v0, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 209
    .line 210
    .line 211
    :try_start_0
    invoke-virtual {v8}, Landroid/database/sqlite/SQLiteStatement;->execute()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :catch_0
    move-exception v0

    .line 216
    const-string v2, "RestNowPlaying"

    .line 217
    .line 218
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 219
    .line 220
    .line 221
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->closeNowPlaying()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public firstCategory()I
    .locals 11

    .line 1
    invoke-virtual {p0}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x6

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v3, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    if-nez v3, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v3, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 25
    .line 26
    .line 27
    return v1

    .line 28
    :cond_2
    iget-object v4, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 29
    .line 30
    if-nez v4, :cond_3

    .line 31
    .line 32
    const-string v0, "RestNowPlaying"

    .line 33
    .line 34
    const-string v2, "nextCategory !mFilesEntity"

    .line 35
    .line 36
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_3
    iget-object v5, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 41
    .line 42
    iget v6, p0, Lׅ/eh1;->mShuffle:I

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v10, 0x0

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    move-object v2, p0

    .line 49
    invoke-direct/range {v2 .. v10}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-direct {p0, v0}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    return v0
.end method

.method public getLibraryPathForExternalStorageUri(Landroid/net/Uri;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mSafCtx:Lׅ/gk1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/eh1;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lׅ/gk1;->P(Landroid/content/Context;Landroid/net/Uri;Z)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public getMetaTrackInfo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNPSerial()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eh1;->mNPSerialId:I

    .line 2
    .line 3
    return v0
.end method

.method public getRepeatMode()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eh1;->mRepeat:I

    .line 2
    .line 3
    return v0
.end method

.method public getShuffleMode()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/eh1;->mShuffle:I

    .line 2
    .line 3
    return v0
.end method

.method public getTrack()Lׅ/m22;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasEntityLoaded(Lׅ/rg1;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public hasSomething()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public lastCategory()I
    .locals 11

    .line 1
    invoke-virtual {p0}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x6

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v3, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    if-nez v3, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-interface {v3}, Landroid/database/Cursor;->moveToLast()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_2

    .line 23
    .line 24
    invoke-interface {v3, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 25
    .line 26
    .line 27
    return v1

    .line 28
    :cond_2
    iget-object v4, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 29
    .line 30
    if-nez v4, :cond_3

    .line 31
    .line 32
    const-string v0, "RestNowPlaying"

    .line 33
    .line 34
    const-string v2, "nextCategory !mFilesEntity"

    .line 35
    .line 36
    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_3
    iget-object v5, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 41
    .line 42
    iget v6, p0, Lׅ/eh1;->mShuffle:I

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v10, 0x0

    .line 46
    const/4 v7, 0x1

    .line 47
    const/4 v8, 0x0

    .line 48
    move-object v2, p0

    .line 49
    invoke-direct/range {v2 .. v10}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-direct {p0, v0}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    return v0
.end method

.method public next(ZZ)I
    .locals 9

    .line 1
    iget v0, p0, Lׅ/eh1;->mRepeat:I

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lׅ/eh1;->restoreNPFromRawFileMode()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x3

    .line 17
    if-ne v0, v2, :cond_1

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lׅ/eh1;->hasSomething()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    const/16 v2, -0xa

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    invoke-direct {p0}, Lׅ/eh1;->startQueueIfNeededOnNext()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ltz v3, :cond_3

    .line 39
    .line 40
    invoke-direct {p0, v3}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_2
    invoke-direct {p0}, Lׅ/eh1;->shouldMoveToQueueAfterSong()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    return v2

    .line 52
    :cond_3
    iget-object v3, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 53
    .line 54
    const/4 v4, -0x1

    .line 55
    if-eqz v3, :cond_18

    .line 56
    .line 57
    invoke-interface {v3}, Landroid/database/Cursor;->isClosed()Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :cond_4
    invoke-interface {v3}, Landroid/database/Cursor;->getPosition()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    const/4 v7, -0x3

    .line 74
    const/4 v8, 0x1

    .line 75
    if-eqz v6, :cond_5

    .line 76
    .line 77
    const/4 v5, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_5
    invoke-interface {v3, v5}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 80
    .line 81
    .line 82
    const/4 v5, -0x3

    .line 83
    :goto_0
    if-gez v5, :cond_15

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    if-eqz v1, :cond_a

    .line 87
    .line 88
    if-eqz p2, :cond_6

    .line 89
    .line 90
    const/16 p1, -0x9

    .line 91
    .line 92
    return p1

    .line 93
    :cond_6
    invoke-direct {p0, v6}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 94
    .line 95
    .line 96
    sget-object p1, Lׅ/p20;->S:Lׅ/pt1;

    .line 97
    .line 98
    iget p1, p1, Lׅ/zf0;->А:I

    .line 99
    .line 100
    if-ne p1, v8, :cond_7

    .line 101
    .line 102
    invoke-direct {p0}, Lׅ/eh1;->exitQueueImpl()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    return p1

    .line 107
    :cond_7
    if-ne v0, v8, :cond_9

    .line 108
    .line 109
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_8

    .line 114
    .line 115
    invoke-direct {p0, v8}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    return p1

    .line 120
    :cond_8
    const-string p1, "RestNowPlaying"

    .line 121
    .line 122
    const-string p2, "next failed to repeat queue"

    .line 123
    .line 124
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 125
    .line 126
    .line 127
    :cond_9
    return v5

    .line 128
    :cond_a
    if-eqz p2, :cond_b

    .line 129
    .line 130
    invoke-direct {p0}, Lׅ/eh1;->shouldMoveToQueueAfterList()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_b

    .line 135
    .line 136
    return v2

    .line 137
    :cond_b
    invoke-direct {p0}, Lׅ/eh1;->startQueueIfNeededOnList()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-lez v1, :cond_c

    .line 142
    .line 143
    invoke-direct {p0, v8}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    return p1

    .line 148
    :cond_c
    if-eq v0, v8, :cond_12

    .line 149
    .line 150
    const/4 v1, 0x2

    .line 151
    if-ne v0, v1, :cond_d

    .line 152
    .line 153
    iget-object v2, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 154
    .line 155
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 156
    .line 157
    instance-of v2, v2, Lׅ/ie1;

    .line 158
    .line 159
    if-eqz v2, :cond_d

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_d
    iget v2, p0, Lׅ/eh1;->mShuffle:I

    .line 163
    .line 164
    if-eq v2, v8, :cond_11

    .line 165
    .line 166
    iget-object v2, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 167
    .line 168
    if-eqz v2, :cond_11

    .line 169
    .line 170
    const/4 v2, 0x5

    .line 171
    if-eq v0, v1, :cond_e

    .line 172
    .line 173
    if-eq v0, v2, :cond_e

    .line 174
    .line 175
    if-nez p1, :cond_11

    .line 176
    .line 177
    :cond_e
    if-nez p2, :cond_10

    .line 178
    .line 179
    if-eq v0, v2, :cond_f

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_f
    const/4 v8, 0x0

    .line 183
    :goto_1
    invoke-virtual {p0, v8}, Lׅ/eh1;->nextCategory(Z)I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    return p1

    .line 188
    :cond_10
    const/16 p1, -0xb

    .line 189
    .line 190
    return p1

    .line 191
    :cond_11
    const/4 v4, -0x3

    .line 192
    goto :goto_3

    .line 193
    :cond_12
    :goto_2
    iget p1, p0, Lׅ/eh1;->mShuffle:I

    .line 194
    .line 195
    invoke-static {p1}, Lׅ/mr;->X(I)Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_14

    .line 200
    .line 201
    if-nez p2, :cond_13

    .line 202
    .line 203
    iget-object p1, p0, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 204
    .line 205
    invoke-direct {p0, p1, v8, v4, v6}, Lׅ/eh1;->toUriCore(Landroid/net/Uri;ZIZ)I

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    goto :goto_3

    .line 210
    :cond_13
    const/4 p1, -0x8

    .line 211
    return p1

    .line 212
    :cond_14
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-eqz p1, :cond_16

    .line 217
    .line 218
    const/4 v4, 0x1

    .line 219
    goto :goto_3

    .line 220
    :cond_15
    move v4, v5

    .line 221
    :cond_16
    :goto_3
    if-eqz p2, :cond_17

    .line 222
    .line 223
    return v4

    .line 224
    :cond_17
    invoke-direct {p0, v4}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    return p1

    .line 229
    :cond_18
    :goto_4
    return v4
.end method

.method public nextCategory(Z)I
    .locals 9

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->restoreNPFromRawFileMode()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lׅ/eh1;->supportsCategoryNavigation()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x6

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-direct {p0}, Lׅ/eh1;->exitQueueImpl()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_2
    invoke-direct {p0}, Lׅ/eh1;->startQueueIfNeededOnList()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-lez v0, :cond_3

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    return p1

    .line 38
    :cond_3
    const/4 v0, -0x6

    .line 39
    iget-object v1, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 40
    .line 41
    if-nez v1, :cond_4

    .line 42
    .line 43
    return v0

    .line 44
    :cond_4
    invoke-interface {v1}, Landroid/database/Cursor;->getPosition()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_6

    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    const/4 v3, 0x1

    .line 61
    if-le p1, v3, :cond_5

    .line 62
    .line 63
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_6

    .line 68
    .line 69
    :cond_5
    invoke-interface {v1, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 70
    .line 71
    .line 72
    const/4 p1, -0x3

    .line 73
    return p1

    .line 74
    :cond_6
    iget-object v2, p0, Lׅ/eh1;->mFilesEntity:Lׅ/ie1;

    .line 75
    .line 76
    if-nez v2, :cond_7

    .line 77
    .line 78
    const-string p1, "RestNowPlaying"

    .line 79
    .line 80
    const-string v1, "nextCategory !mFilesEntity"

    .line 81
    .line 82
    invoke-static {p1, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    return v0

    .line 86
    :cond_7
    iget-object v3, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 87
    .line 88
    iget v4, p0, Lׅ/eh1;->mShuffle:I

    .line 89
    .line 90
    const/4 v7, 0x0

    .line 91
    const/4 v8, 0x0

    .line 92
    const/4 v5, 0x1

    .line 93
    const/4 v6, 0x0

    .line 94
    move-object v0, p0

    .line 95
    invoke-direct/range {v0 .. v8}, Lׅ/eh1;->loadFilesCursorFromCatCursor(Landroid/database/Cursor;Lׅ/ie1;Lׅ/ii1;IZIZZ)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-lez p1, :cond_8

    .line 100
    .line 101
    const/4 p1, 0x2

    .line 102
    :cond_8
    invoke-direct {p0, p1}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    return p1
.end method

.method public onQueueUpdated(Z)I
    .locals 13

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_5

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 10
    .line 11
    const-string v4, ""

    .line 12
    .line 13
    const-string v5, "RestNowPlaying"

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    invoke-static {v5, v4}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_DO_NOTHING:I

    .line 21
    .line 22
    return p1

    .line 23
    :cond_0
    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->requery()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    invoke-interface {v3}, Landroid/database/Cursor;->isClosed()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-lez v0, :cond_4

    .line 40
    .line 41
    invoke-interface {v3}, Landroid/database/Cursor;->isBeforeFirst()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 48
    .line 49
    .line 50
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-direct {p0}, Lׅ/eh1;->incNPSerial()V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    sget-object p1, Lׅ/p20;->R:Lׅ/pt1;

    .line 59
    .line 60
    iget p1, p1, Lׅ/zf0;->А:I

    .line 61
    .line 62
    if-ne p1, v2, :cond_1

    .line 63
    .line 64
    sget-object p1, Lׅ/a20;->c:Lׅ/mt1;

    .line 65
    .line 66
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 67
    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_LOAD_NP:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    iget-object p1, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    iget-wide v6, p1, Lׅ/m22;->B:J

    .line 78
    .line 79
    iget v8, p1, Lׅ/m22;->y:I

    .line 80
    .line 81
    invoke-interface {v3}, Landroid/database/Cursor;->getColumnCount()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    add-int/lit8 v4, p1, -0x1

    .line 86
    .line 87
    const/4 v11, 0x0

    .line 88
    const/4 v12, 0x1

    .line 89
    const/4 v5, 0x0

    .line 90
    const/4 v9, -0x1

    .line 91
    const/4 v10, -0x1

    .line 92
    invoke-static/range {v3 .. v12}, Lׅ/i2;->f(Landroid/database/Cursor;ILcom/maxmpz/utils/IdsAndPosesMap;JIIIZZ)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    const/4 v0, -0x1

    .line 97
    if-ne p1, v0, :cond_3

    .line 98
    .line 99
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-lt v8, p1, :cond_2

    .line 104
    .line 105
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    sub-int/2addr p1, v2

    .line 110
    invoke-interface {v3, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    invoke-interface {v3, v8}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 115
    .line 116
    .line 117
    :cond_3
    :goto_0
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_DO_NOTHING:I

    .line 118
    .line 119
    :goto_1
    invoke-direct {p0, v2}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catchall_0
    move-exception v0

    .line 124
    move-object p1, v0

    .line 125
    invoke-static {v5, v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 126
    .line 127
    .line 128
    :cond_4
    invoke-direct {p0, v1}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 129
    .line 130
    .line 131
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_NEXT:I

    .line 132
    .line 133
    sget-object v0, Lׅ/p20;->S:Lׅ/pt1;

    .line 134
    .line 135
    iget v0, v0, Lׅ/zf0;->А:I

    .line 136
    .line 137
    if-nez v0, :cond_a

    .line 138
    .line 139
    invoke-direct {p0, v2}, Lׅ/eh1;->restoreNP(Z)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-lez v0, :cond_a

    .line 144
    .line 145
    invoke-direct {p0, v1}, Lׅ/eh1;->showQueueToast(Z)V

    .line 146
    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    if-nez p1, :cond_6

    .line 150
    .line 151
    iget-boolean v0, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 152
    .line 153
    if-eqz v0, :cond_8

    .line 154
    .line 155
    :cond_6
    invoke-direct {p0}, Lׅ/eh1;->getQueueUnplayedSongs()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-lez v0, :cond_7

    .line 160
    .line 161
    const/4 v0, 0x1

    .line 162
    goto :goto_2

    .line 163
    :cond_7
    const/4 v0, 0x0

    .line 164
    :goto_2
    invoke-direct {p0, v0}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 165
    .line 166
    .line 167
    :cond_8
    if-eqz p1, :cond_9

    .line 168
    .line 169
    iget-boolean p1, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 170
    .line 171
    if-eqz p1, :cond_9

    .line 172
    .line 173
    sget-object p1, Lׅ/p20;->R:Lׅ/pt1;

    .line 174
    .line 175
    iget p1, p1, Lׅ/zf0;->А:I

    .line 176
    .line 177
    if-ne p1, v2, :cond_9

    .line 178
    .line 179
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_NEXT:I

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_9
    sget p1, Lׅ/eh1;->QUEUE_UPDATED_DO_NOTHING:I

    .line 183
    .line 184
    :cond_a
    :goto_3
    invoke-direct {p0}, Lׅ/eh1;->getQueueStats()[I

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iget-object v3, p0, Lׅ/eh1;->mPlayerMsgBus:Lcom/maxmpz/widget/MsgBus;

    .line 189
    .line 190
    aget v1, v0, v1

    .line 191
    .line 192
    aget v0, v0, v2

    .line 193
    .line 194
    const/4 v2, 0x0

    .line 195
    const v4, 0x7f0d009f

    .line 196
    .line 197
    .line 198
    invoke-interface {v3, v4, v1, v0, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    return p1
.end method

.method public postCreate()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lׅ/eh1;->initSql()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lׅ/eh1;->getQueueStats()[I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    aget v2, v0, v1

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    aget v0, v0, v3

    .line 13
    .line 14
    sget-object v3, Lׅ/v01;->о:Lׅ/gh;

    .line 15
    .line 16
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 17
    .line 18
    iput-boolean v3, p0, Lׅ/eh1;->mHasPendingQueue:Z

    .line 19
    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    if-lt v2, v0, :cond_0

    .line 23
    .line 24
    invoke-direct {p0, v1}, Lׅ/eh1;->setHasPendingQueue(Z)V

    .line 25
    .line 26
    .line 27
    :cond_0
    if-lez v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lׅ/eh1;->mPlayerMsgBus:Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    const v3, 0x7f0d009f

    .line 32
    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-interface {v1, v3, v2, v0, v4}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public prev()I
    .locals 6

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->restoreNPFromRawFileMode()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-interface {v0}, Landroid/database/Cursor;->moveToPrevious()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, -0x4

    .line 23
    const/4 v5, 0x1

    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-interface {v0, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 29
    .line 30
    .line 31
    const/4 v2, -0x4

    .line 32
    :goto_0
    if-ge v2, v5, :cond_8

    .line 33
    .line 34
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-direct {p0}, Lׅ/eh1;->exitQueueImpl()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_3
    iget v3, p0, Lׅ/eh1;->mShuffle:I

    .line 46
    .line 47
    if-ne v3, v5, :cond_4

    .line 48
    .line 49
    return v2

    .line 50
    :cond_4
    iget v2, p0, Lׅ/eh1;->mRepeat:I

    .line 51
    .line 52
    if-ne v2, v5, :cond_6

    .line 53
    .line 54
    if-eqz v3, :cond_5

    .line 55
    .line 56
    :goto_1
    const/4 v1, 0x1

    .line 57
    goto :goto_2

    .line 58
    :cond_5
    invoke-interface {v0}, Landroid/database/Cursor;->moveToLast()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_9

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_6
    if-eq v3, v5, :cond_7

    .line 66
    .line 67
    iget-object v0, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 68
    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    invoke-direct {p0, v5}, Lׅ/eh1;->prevCategory(Z)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    return v0

    .line 76
    :cond_7
    const/4 v1, -0x4

    .line 77
    goto :goto_2

    .line 78
    :cond_8
    move v1, v2

    .line 79
    :cond_9
    :goto_2
    invoke-direct {p0, v1}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    return v0
.end method

.method public prevCategory()I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lׅ/eh1;->restoreNPFromRawFileMode()V

    :cond_0
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lׅ/eh1;->prevCategory(Z)I

    move-result v0

    return v0
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mTrackMetaProcessor:Lׅ/p11;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/p11;->В:Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/eh1;->mTrackMetaProcessor:Lׅ/p11;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/eh1;->mRawFileSt:Landroid/database/sqlite/SQLiteStatement;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget-object v0, p0, Lׅ/eh1;->mQueueUnplayedCountSt:Landroid/database/sqlite/SQLiteStatement;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 25
    .line 26
    .line 27
    :cond_2
    invoke-direct {p0}, Lׅ/eh1;->closeNowPlaying()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public reloadCurrentTrack()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public reloadListMeta()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mFilesUri:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 6
    .line 7
    invoke-direct {p0, v1, v0}, Lׅ/eh1;->loadListMeta(Lׅ/ii1;Landroid/net/Uri;)Lׅ/dg1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lׅ/eh1;->mListMeta:Lׅ/dg1;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lׅ/eh1;->mListMeta:Lׅ/dg1;

    .line 16
    .line 17
    return-void
.end method

.method public resolvePathAndMayBeHandleIt(Ljava/lang/String;Z)I
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1, p1, p2}, Lׅ/je1;->Z0(Ljava/lang/StringBuilder;Ljava/util/ArrayList;Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/eh1;->mContentProvider:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 21
    .line 22
    invoke-virtual {p1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string p1, "folder_files._id"

    .line 31
    .line 32
    const-string p2, "folder_files.folder_id"

    .line 33
    .line 34
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    new-array p1, p1, [Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    move-object v6, p1

    .line 53
    check-cast v6, [Ljava/lang/String;

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    :try_start_0
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-lez p2, :cond_0

    .line 68
    .line 69
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_0

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    const/4 p2, 0x1

    .line 81
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v2

    .line 85
    iget-object p2, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 86
    .line 87
    invoke-virtual {p2}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-static {v2, v3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {p2, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    const-string v2, "files"

    .line 108
    .line 109
    invoke-virtual {p2, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p2, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const/4 v5, 0x0

    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v3, 0x0

    .line 128
    const/4 v4, -0x1

    .line 129
    move-object v1, p0

    .line 130
    invoke-virtual/range {v1 .. v6}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 131
    .line 132
    .line 133
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 134
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 135
    .line 136
    .line 137
    return p2

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    move-object p2, v0

    .line 140
    goto :goto_0

    .line 141
    :cond_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 146
    .line 147
    .line 148
    throw p2

    .line 149
    :cond_1
    :goto_1
    const/4 p1, -0x6

    .line 150
    return p1
.end method

.method public setCurrentTrack(Lׅ/m22;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 3
    .line 4
    iput-object p1, p0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 5
    .line 6
    return-void
.end method

.method public setRepeatMode(I)V
    .locals 2

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x5

    .line 4
    if-le p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Lׅ/eh1;->mRepeat:I

    .line 8
    .line 9
    if-eq p1, v0, :cond_2

    .line 10
    .line 11
    iput p1, p0, Lׅ/eh1;->mRepeat:I

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/eh1;->mPrefetchInfo:Lׅ/p71;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lׅ/eh1;->getNextTrackInfoString(Lׅ/p71;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, Lׅ/p71;->B:Ljava/lang/String;

    .line 23
    .line 24
    iput-object p1, p0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    iput-object p1, p0, Lׅ/eh1;->mMetaTrackInfo:Ljava/lang/String;

    .line 29
    .line 30
    :cond_2
    return-void

    .line 31
    :cond_3
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v1, "setRepeatMode invalid repeat="

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string v0, "RestNowPlaying"

    .line 46
    .line 47
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public setShuffleMode(I)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    if-ltz v1, :cond_7

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    if-le v1, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    iget v2, v0, Lׅ/eh1;->mShuffle:I

    .line 14
    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    goto/16 :goto_1

    .line 18
    .line 19
    :cond_1
    iget-object v7, v0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 20
    .line 21
    const/4 v8, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v7, :cond_4

    .line 24
    .line 25
    if-ne v2, v8, :cond_3

    .line 26
    .line 27
    iget-object v2, v0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 28
    .line 29
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 30
    .line 31
    instance-of v2, v2, Lׅ/qf1;

    .line 32
    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    invoke-direct {v0}, Lׅ/eh1;->isQueueMode()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_3

    .line 40
    .line 41
    iget-object v2, v0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 42
    .line 43
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 44
    .line 45
    move-object v9, v2

    .line 46
    check-cast v9, Lׅ/qf1;

    .line 47
    .line 48
    invoke-interface {v9}, Lׅ/qf1;->О()Lׅ/rg1;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    instance-of v4, v2, Lׅ/qg1;

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    move-object v10, v2

    .line 57
    check-cast v10, Lׅ/qg1;

    .line 58
    .line 59
    iget-object v2, v0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 60
    .line 61
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 62
    .line 63
    invoke-virtual {v2}, Landroid/net/Uri;->getEncodedFragment()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v2}, Lcom/maxmpz/utils/ParseUtils;->х(Ljava/lang/String;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v12

    .line 71
    const-wide/16 v4, 0x0

    .line 72
    .line 73
    cmp-long v2, v12, v4

    .line 74
    .line 75
    if-nez v2, :cond_2

    .line 76
    .line 77
    iget-object v2, v0, Lׅ/eh1;->mCatUriMatch:Lׅ/ii1;

    .line 78
    .line 79
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 80
    .line 81
    instance-of v2, v2, Lׅ/jh1;

    .line 82
    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    :cond_2
    iget-object v11, v0, Lׅ/eh1;->mDb:Landroid/database/sqlite/SQLiteDatabase;

    .line 86
    .line 87
    iget-wide v14, v7, Lׅ/m22;->В:J

    .line 88
    .line 89
    invoke-interface/range {v10 .. v15}, Lׅ/qg1;->x(Landroid/database/sqlite/SQLiteDatabase;JJ)J

    .line 90
    .line 91
    .line 92
    move-result-wide v15

    .line 93
    move-wide v10, v12

    .line 94
    cmp-long v2, v15, v4

    .line 95
    .line 96
    if-eqz v2, :cond_3

    .line 97
    .line 98
    const-wide/16 v12, 0x0

    .line 99
    .line 100
    const/4 v14, -0x1

    .line 101
    invoke-interface/range {v9 .. v14}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    :cond_3
    if-nez v3, :cond_4

    .line 114
    .line 115
    invoke-virtual {v7, v6}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    :cond_4
    if-eqz v3, :cond_5

    .line 120
    .line 121
    const-string v2, "shf"

    .line 122
    .line 123
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v3, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    const/4 v4, 0x1

    .line 136
    const/4 v5, 0x0

    .line 137
    const/4 v2, 0x1

    .line 138
    const/4 v3, -0x1

    .line 139
    invoke-virtual/range {v0 .. v5}, Lׅ/eh1;->toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    invoke-direct/range {p0 .. p1}, Lׅ/eh1;->commitShuffle(I)V

    .line 144
    .line 145
    .line 146
    :goto_0
    iget-object v1, v0, Lׅ/eh1;->mCurrentTrack:Lׅ/m22;

    .line 147
    .line 148
    if-eq v7, v1, :cond_6

    .line 149
    .line 150
    return v8

    .line 151
    :cond_6
    :goto_1
    return v6

    .line 152
    :cond_7
    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v3, "setShuffleMode invalid shuffle="

    .line 155
    .line 156
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    const-string v2, "RestNowPlaying"

    .line 167
    .line 168
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    return v6
.end method

.method public shouldRestorePerTrackPos(Lׅ/m22;)Z
    .locals 3

    .line 1
    iget-object v0, p1, Lׅ/m22;->Z:Lׅ/ie1;

    .line 2
    .line 3
    instance-of v0, v0, Lׅ/td1;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    sget-object v0, Lׅ/p20;->l1:Lׅ/mt1;

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/m22;->Н()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    sget-object v0, Lׅ/p20;->m1:Lׅ/pt1;

    .line 20
    .line 21
    iget v0, v0, Lׅ/zf0;->А:I

    .line 22
    .line 23
    const v2, 0xea60

    .line 24
    .line 25
    .line 26
    mul-int v0, v0, v2

    .line 27
    .line 28
    if-le p1, v0, :cond_1

    .line 29
    .line 30
    return v1

    .line 31
    :cond_1
    iget-object p1, p0, Lׅ/eh1;->mListMeta:Lׅ/dg1;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget-boolean p1, p1, Lׅ/dg1;->A:Z

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/4 p1, 0x0

    .line 41
    return p1
.end method

.method public supportsCategoryNavigation()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mCatCursor:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lׅ/eh1;->mShuffle:I

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lׅ/eh1;->modesSupportCategoryNavigation(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    invoke-direct {p0}, Lׅ/eh1;->isQueueMode()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_2
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public toPos(I)I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/eh1;->mRawFileMode:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lׅ/eh1;->restoreNPFromRawFileMode()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/eh1;->mFilesCursor:Landroid/database/Cursor;

    .line 9
    .line 10
    const/4 v1, -0x6

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    if-ltz p1, :cond_5

    .line 15
    .line 16
    invoke-direct {p0}, Lׅ/eh1;->getTotalCount()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-lt p1, v2, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-le p1, v2, :cond_3

    .line 28
    .line 29
    invoke-direct {p0}, Lׅ/eh1;->startQueueIfNeededOnNext()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ltz v2, :cond_3

    .line 34
    .line 35
    invoke-direct {p0, v2}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_3
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    invoke-interface {v0, v2}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_4
    const/4 p1, 0x1

    .line 55
    invoke-direct {p0, p1}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :cond_5
    :goto_0
    const/4 p1, -0x3

    .line 61
    return p1
.end method

.method public toUri(Landroid/net/Uri;ZIZLandroid/content/Intent;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/eh1;->mRestLibrary:Lׅ/bf1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/bf1;->B:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedAuthority()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/eh1;->toUriCore(Landroid/net/Uri;ZIZ)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, p1}, Lׅ/eh1;->updateCurrentTrack(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_0
    invoke-direct {p0, p1, p5}, Lׅ/eh1;->toFileUriAndMaybeRawMode(Landroid/net/Uri;Landroid/content/Intent;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method
