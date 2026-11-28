.class public final Lcom/auris/audioplayer/scanner/TagReader;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static final P:[Ljava/lang/String;

.field public static final Р:Landroid/graphics/Point;

.field public static final р:[Ljava/lang/String;


# instance fields
.field public final A:Ljava/nio/charset/CharsetDecoder;

.field public final B:Lcom/auris/audioplayer/scanner/TagAndMeta;

.field public H:Ljava/util/HashMap;

.field public final K:Lׅ/sl1;

.field public X:Ljava/nio/CharBuffer;

.field public x:J

.field public final y:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v0, Landroid/graphics/Point;

    .line 2
    .line 3
    const/16 v1, 0x400

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, Landroid/graphics/Point;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auris/audioplayer/scanner/TagReader;->Р:Landroid/graphics/Point;

    .line 9
    .line 10
    const-string v17, "bits_per_sample"

    .line 11
    .line 12
    const-string v18, "__flags"

    .line 13
    .line 14
    const-string v2, "title"

    .line 15
    .line 16
    const-string v3, "duration"

    .line 17
    .line 18
    const-string v4, "summary"

    .line 19
    .line 20
    const-string v5, "flags"

    .line 21
    .line 22
    const-string v6, "artist"

    .line 23
    .line 24
    const-string v7, "album"

    .line 25
    .line 26
    const-string v8, "year"

    .line 27
    .line 28
    const-string v9, "album_artist"

    .line 29
    .line 30
    const-string v10, "composer"

    .line 31
    .line 32
    const-string v11, "genre"

    .line 33
    .line 34
    const-string v12, "track"

    .line 35
    .line 36
    const-string v13, "track_wave"

    .line 37
    .line 38
    const-string v14, "sample-rate"

    .line 39
    .line 40
    const-string v15, "channel-count"

    .line 41
    .line 42
    const-string v16, "bitrate"

    .line 43
    .line 44
    filled-new-array/range {v2 .. v18}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lcom/auris/audioplayer/scanner/TagReader;->P:[Ljava/lang/String;

    .line 49
    .line 50
    array-length v1, v0

    .line 51
    add-int/lit8 v1, v1, 0x2

    .line 52
    .line 53
    const-class v2, [Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v0, v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, [Ljava/lang/String;

    .line 60
    .line 61
    sput-object v1, Lcom/auris/audioplayer/scanner/TagReader;->р:[Ljava/lang/String;

    .line 62
    .line 63
    array-length v2, v0

    .line 64
    const-string v3, "lyrics"

    .line 65
    .line 66
    aput-object v3, v1, v2

    .line 67
    .line 68
    array-length v0, v0

    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    const-string v2, "lyrics_synced"

    .line 72
    .line 73
    aput-object v2, v1, v0

    .line 74
    .line 75
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/sl1;

    invoke-direct {v0}, Lׅ/sl1;-><init>()V

    invoke-direct {p0, p1, v0}, Lcom/auris/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/sl1;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/sl1;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/auris/audioplayer/scanner/TagAndMeta;

    invoke-direct {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;-><init>()V

    iput-object v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 4
    iput-object p1, p0, Lcom/auris/audioplayer/scanner/TagReader;->y:Landroid/content/Context;

    .line 5
    sget-object p1, Lׅ/zk;->В:Ljava/nio/charset/Charset;

    .line 6
    invoke-virtual {p1}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    move-result-object p1

    sget-object v0, Ljava/nio/charset/CodingErrorAction;->REPLACE:Ljava/nio/charset/CodingErrorAction;

    .line 7
    invoke-virtual {p1, v0}, Ljava/nio/charset/CharsetDecoder;->onMalformedInput(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;

    move-result-object p1

    .line 8
    invoke-virtual {p1, v0}, Ljava/nio/charset/CharsetDecoder;->onUnmappableCharacter(Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;

    move-result-object p1

    iput-object p1, p0, Lcom/auris/audioplayer/scanner/TagReader;->A:Ljava/nio/charset/CharsetDecoder;

    const/16 p1, 0x4000

    .line 9
    invoke-static {p1}, Ljava/nio/CharBuffer;->allocate(I)Ljava/nio/CharBuffer;

    move-result-object p1

    iput-object p1, p0, Lcom/auris/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

    .line 10
    invoke-direct {p0}, Lcom/auris/audioplayer/scanner/TagReader;->native_create()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    .line 11
    iput-object p2, p0, Lcom/auris/audioplayer/scanner/TagReader;->K:Lׅ/sl1;

    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Failed native_create"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.content.extra.SIZE"

    .line 7
    .line 8
    sget-object v2, Lcom/auris/audioplayer/scanner/TagReader;->Р:Landroid/graphics/Point;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "image/*"

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1, v0}, Landroid/content/ContentResolver;->openTypedAssetFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/res/AssetFileDescriptor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getParcelFileDescriptor()Landroid/os/ParcelFileDescriptor;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    cmp-long v4, v0, v2

    .line 34
    .line 35
    if-lez v4, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    sget p0, Landroid/system/OsConstants;->SEEK_SET:I

    .line 46
    .line 47
    invoke-static {v0, v1, v2, p0}, Landroid/system/Os;->lseek(Ljava/io/FileDescriptor;JI)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    :cond_0
    return-object p1

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    const-string p1, "TagReader"

    .line 53
    .line 54
    const-string v0, ""

    .line 55
    .line 56
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    :cond_1
    const/4 p0, 0x0

    .line 60
    return-object p0
.end method

.method private native native_create()J
.end method

.method private static native native_get_test_ashmem_fd()I
.end method

.method private native native_release(J)V
.end method

.method private native native_scan_file(JLjava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I
.end method

.method private static native native_set_max_tag(I)V
.end method

.method public static В()Z
    .locals 10

    .line 1
    const-string v0, "canUseFDAshmem FAIL decoded to bad bitmap="

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x17

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const-string v4, "TagReader"

    .line 9
    .line 10
    if-gt v1, v2, :cond_0

    .line 11
    .line 12
    sget-boolean v1, Lׅ/s41;->K:Z

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v0, "canUseFDAshmem FAIL - fiio"

    .line 17
    .line 18
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    return v3

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :try_start_0
    invoke-static {}, Lcom/auris/audioplayer/scanner/TagReader;->native_get_test_ashmem_fd()I

    .line 24
    .line 25
    .line 26
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    if-ltz v2, :cond_5

    .line 28
    .line 29
    const-wide/16 v5, 0x10

    .line 30
    .line 31
    :try_start_1
    invoke-static {v2, v5, v6, v3}, Lcom/auris/audioplayer/jni/NativeUtils;->native_fd_lseek(IJI)J

    .line 32
    .line 33
    .line 34
    move-result-wide v7

    .line 35
    cmp-long v9, v7, v5

    .line 36
    .line 37
    if-nez v9, :cond_4

    .line 38
    .line 39
    const-wide/16 v5, 0x0

    .line 40
    .line 41
    invoke-static {v2, v5, v6, v3}, Lcom/auris/audioplayer/jni/NativeUtils;->native_fd_lseek(IJI)J

    .line 42
    .line 43
    .line 44
    move-result-wide v7

    .line 45
    cmp-long v9, v7, v5

    .line 46
    .line 47
    if-nez v9, :cond_3

    .line 48
    .line 49
    new-instance v5, Ljava/io/FileDescriptor;

    .line 50
    .line 51
    invoke-direct {v5}, Ljava/io/FileDescriptor;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-static {v5, v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 55
    .line 56
    .line 57
    invoke-static {v5}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;)Landroid/graphics/Bitmap;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/4 v6, 0x1

    .line 68
    if-ne v5, v6, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 71
    .line 72
    .line 73
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    if-ne v5, v6, :cond_2

    .line 75
    .line 76
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 77
    .line 78
    .line 79
    if-ltz v2, :cond_1

    .line 80
    .line 81
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 82
    .line 83
    .line 84
    :cond_1
    return v6

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    :try_start_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    const-string v0, "canUseFDAshmem FAIL can\'t seek ashmem fd 2"

    .line 104
    .line 105
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_4
    const-string v0, "canUseFDAshmem FAIL can\'t seek ashmem fd"

    .line 110
    .line 111
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    const-string v0, "canUseFDAshmem FAIL can\'t get ashmem fd"

    .line 116
    .line 117
    invoke-static {v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 118
    .line 119
    .line 120
    :goto_0
    if-eqz v1, :cond_6

    .line 121
    .line 122
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 123
    .line 124
    .line 125
    :cond_6
    if-ltz v2, :cond_8

    .line 126
    .line 127
    :goto_1
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :catchall_1
    move-exception v0

    .line 132
    const/4 v2, -0x1

    .line 133
    :goto_2
    :try_start_3
    const-string v5, ""

    .line 134
    .line 135
    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 136
    .line 137
    .line 138
    if-eqz v1, :cond_7

    .line 139
    .line 140
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 141
    .line 142
    .line 143
    :cond_7
    if-ltz v2, :cond_8

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_8
    :goto_3
    return v3

    .line 147
    :catchall_2
    move-exception v0

    .line 148
    if-eqz v1, :cond_9

    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 151
    .line 152
    .line 153
    :cond_9
    if-ltz v2, :cond_a

    .line 154
    .line 155
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 156
    .line 157
    .line 158
    :cond_a
    throw v0
.end method

.method public static declared-synchronized х(I)V
    .locals 1

    .line 1
    const-class v0, Lcom/auris/audioplayer/scanner/TagReader;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/auris/audioplayer/scanner/TagReader;->native_set_max_tag(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    throw p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;II)I
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v5, p3

    .line 6
    .line 7
    invoke-static {v2}, Lׅ/rl1;->e(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v3, "r"

    .line 12
    .line 13
    iget-object v4, v1, Lcom/auris/audioplayer/scanner/TagReader;->K:Lׅ/sl1;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v6, 0x1

    .line 17
    iget-object v8, v1, Lcom/auris/audioplayer/scanner/TagReader;->y:Landroid/content/Context;

    .line 18
    .line 19
    const-string v9, "TagReader"

    .line 20
    .line 21
    const-string v10, ""

    .line 22
    .line 23
    if-eqz v0, :cond_1d

    .line 24
    .line 25
    iget-object v12, v1, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 26
    .line 27
    const-string v13, "uri="

    .line 28
    .line 29
    const-string v0, "scanProviderFile BAD non-file pfd st_mode=0"

    .line 30
    .line 31
    and-int/lit16 v14, v5, 0x2000

    .line 32
    .line 33
    if-eqz v14, :cond_0

    .line 34
    .line 35
    const/4 v14, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v14, 0x0

    .line 38
    :goto_0
    and-int/lit16 v15, v5, 0x300

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {v12}, Lcom/auris/audioplayer/scanner/TagAndMeta;->reset()V

    .line 41
    .line 42
    .line 43
    move/from16 v11, p2

    .line 44
    .line 45
    iput v11, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 46
    .line 47
    invoke-virtual {v4, v8, v2}, Lׅ/sl1;->у(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object v17

    .line 51
    if-eqz v17, :cond_1c

    .line 52
    .line 53
    if-eqz v14, :cond_1

    .line 54
    .line 55
    sget-object v4, Lcom/auris/audioplayer/scanner/TagReader;->р:[Ljava/lang/String;

    .line 56
    .line 57
    :goto_1
    move-object/from16 v18, v4

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    const/16 v19, 0x0

    .line 62
    .line 63
    goto/16 :goto_18

    .line 64
    .line 65
    :cond_1
    sget-object v4, Lcom/auris/audioplayer/scanner/TagReader;->P:[Ljava/lang/String;

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :goto_2
    invoke-virtual {v8}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 69
    .line 70
    .line 71
    move-result-object v16

    .line 72
    const/16 v20, 0x0

    .line 73
    .line 74
    const/16 v21, 0x0

    .line 75
    .line 76
    const/16 v19, 0x0

    .line 77
    .line 78
    invoke-virtual/range {v16 .. v21}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    move-object/from16 v23, v16

    .line 83
    .line 84
    move-object/from16 v22, v17

    .line 85
    .line 86
    if-eqz v4, :cond_13

    .line 87
    .line 88
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    .line 89
    .line 90
    .line 91
    move-result v16

    .line 92
    if-eqz v16, :cond_e

    .line 93
    .line 94
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v25

    .line 98
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 99
    .line 100
    .line 101
    move-result v27

    .line 102
    invoke-static/range {v25 .. v25}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 103
    .line 104
    .line 105
    move-result v16

    .line 106
    if-eqz v16, :cond_2

    .line 107
    .line 108
    if-nez v27, :cond_2

    .line 109
    .line 110
    :goto_3
    const/16 v18, 0x0

    .line 111
    .line 112
    goto/16 :goto_b

    .line 113
    .line 114
    :cond_2
    const/16 v16, 0x1

    .line 115
    .line 116
    const/4 v6, 0x2

    .line 117
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v17

    .line 121
    const/4 v6, 0x3

    .line 122
    invoke-interface {v4, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    const/4 v7, 0x4

    .line 127
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v20

    .line 131
    const/16 v21, 0x4

    .line 132
    .line 133
    const/4 v7, 0x5

    .line 134
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    const/4 v2, 0x6

    .line 139
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 140
    .line 141
    .line 142
    move-result v35

    .line 143
    const/4 v2, 0x7

    .line 144
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    move-object/from16 v24, v2

    .line 149
    .line 150
    const/16 v2, 0x8

    .line 151
    .line 152
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    move-object/from16 v34, v2

    .line 157
    .line 158
    const/16 v2, 0x9

    .line 159
    .line 160
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v36

    .line 164
    const/16 v37, 0x9

    .line 165
    .line 166
    const/16 v2, 0xa

    .line 167
    .line 168
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    move/from16 v38, v2

    .line 173
    .line 174
    const/16 v2, 0xb

    .line 175
    .line 176
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    if-eqz v2, :cond_5

    .line 181
    .line 182
    move/from16 v39, v6

    .line 183
    .line 184
    array-length v6, v2

    .line 185
    if-nez v6, :cond_3

    .line 186
    .line 187
    const/4 v6, 0x0

    .line 188
    new-array v2, v6, [F

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_3
    array-length v6, v2

    .line 192
    div-int/lit8 v6, v6, 0x4

    .line 193
    .line 194
    new-array v6, v6, [F

    .line 195
    .line 196
    invoke-static {v2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-virtual {v2, v6}, Ljava/nio/FloatBuffer;->get([F)Ljava/nio/FloatBuffer;

    .line 205
    .line 206
    .line 207
    move-object v2, v6

    .line 208
    :goto_4
    iput-object v2, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->wave:[F

    .line 209
    .line 210
    array-length v6, v2

    .line 211
    if-lez v6, :cond_4

    .line 212
    .line 213
    array-length v6, v2

    .line 214
    move-object/from16 v40, v7

    .line 215
    .line 216
    const/16 v7, 0x64

    .line 217
    .line 218
    if-eq v6, v7, :cond_6

    .line 219
    .line 220
    invoke-static {v7, v2}, Lׅ/c22;->х(I[F)[F

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    iput-object v2, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->wave:[F

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_4
    :goto_5
    move-object/from16 v40, v7

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_5
    move/from16 v39, v6

    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_6
    :goto_6
    and-int/lit8 v2, v5, 0x20

    .line 234
    .line 235
    if-eqz v2, :cond_7

    .line 236
    .line 237
    const/16 v2, 0xc

    .line 238
    .line 239
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 240
    .line 241
    .line 242
    move-result v29

    .line 243
    const/16 v2, 0xd

    .line 244
    .line 245
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 246
    .line 247
    .line 248
    move-result v30

    .line 249
    const/16 v2, 0xe

    .line 250
    .line 251
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 252
    .line 253
    .line 254
    move-result v28

    .line 255
    const/16 v2, 0xf

    .line 256
    .line 257
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 258
    .line 259
    .line 260
    move-result v31

    .line 261
    iget-object v2, v1, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 262
    .line 263
    const/16 v32, 0x0

    .line 264
    .line 265
    const/16 v33, 0x0

    .line 266
    .line 267
    move-object/from16 v26, v2

    .line 268
    .line 269
    invoke-virtual/range {v26 .. v33}, Lcom/auris/audioplayer/scanner/TagAndMeta;->setAudioProperties(IIIIIZLjava/lang/String;)V

    .line 270
    .line 271
    .line 272
    const/4 v6, 0x2

    .line 273
    goto :goto_7

    .line 274
    :cond_7
    const/4 v6, 0x0

    .line 275
    :goto_7
    or-int/lit8 v2, v6, 0x1

    .line 276
    .line 277
    const/16 v7, 0x10

    .line 278
    .line 279
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 280
    .line 281
    .line 282
    move-result v7

    .line 283
    move/from16 v18, v2

    .line 284
    .line 285
    and-int/lit16 v2, v5, 0x1000

    .line 286
    .line 287
    if-eqz v2, :cond_9

    .line 288
    .line 289
    and-int/lit8 v2, v7, 0x4

    .line 290
    .line 291
    if-eqz v2, :cond_8

    .line 292
    .line 293
    or-int/lit8 v2, v6, 0x9

    .line 294
    .line 295
    move/from16 v18, v2

    .line 296
    .line 297
    :cond_8
    const/16 v32, 0x0

    .line 298
    .line 299
    goto :goto_9

    .line 300
    :cond_9
    if-eqz v14, :cond_8

    .line 301
    .line 302
    const/16 v2, 0x11

    .line 303
    .line 304
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    const/16 v7, 0x12

    .line 309
    .line 310
    invoke-interface {v4, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 315
    .line 316
    .line 317
    move-result v14

    .line 318
    if-nez v14, :cond_a

    .line 319
    .line 320
    move-object v2, v7

    .line 321
    goto :goto_8

    .line 322
    :cond_a
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 323
    .line 324
    .line 325
    move-result v7

    .line 326
    if-nez v7, :cond_b

    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_b
    const/4 v2, 0x0

    .line 330
    :goto_8
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 331
    .line 332
    .line 333
    move-result v7

    .line 334
    if-nez v7, :cond_c

    .line 335
    .line 336
    or-int/lit8 v6, v6, 0x9

    .line 337
    .line 338
    move-object/from16 v32, v2

    .line 339
    .line 340
    move/from16 v18, v6

    .line 341
    .line 342
    goto :goto_9

    .line 343
    :cond_c
    move-object/from16 v32, v2

    .line 344
    .line 345
    :goto_9
    iget-object v2, v1, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 346
    .line 347
    move-object/from16 v29, v36

    .line 348
    .line 349
    const/16 v36, 0x0

    .line 350
    .line 351
    const/16 v37, 0x0

    .line 352
    .line 353
    const/16 v33, 0x0

    .line 354
    .line 355
    move-object/from16 v30, v17

    .line 356
    .line 357
    move-object/from16 v26, v20

    .line 358
    .line 359
    move-object/from16 v27, v24

    .line 360
    .line 361
    move-object/from16 v31, v34

    .line 362
    .line 363
    move/from16 v34, v38

    .line 364
    .line 365
    move-object/from16 v28, v40

    .line 366
    .line 367
    move-object/from16 v24, v2

    .line 368
    .line 369
    invoke-virtual/range {v24 .. v37}, Lcom/auris/audioplayer/scanner/TagAndMeta;->setTags(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II[I[Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    and-int/lit8 v2, v39, 0x1

    .line 373
    .line 374
    if-eqz v2, :cond_d

    .line 375
    .line 376
    const/4 v6, 0x1

    .line 377
    goto :goto_a

    .line 378
    :cond_d
    const/4 v6, 0x0

    .line 379
    :goto_a
    move v7, v6

    .line 380
    const/4 v6, 0x0

    .line 381
    goto :goto_b

    .line 382
    :cond_e
    const/4 v6, 0x0

    .line 383
    const/4 v7, 0x0

    .line 384
    goto/16 :goto_3

    .line 385
    .line 386
    :goto_b
    if-eqz v7, :cond_f

    .line 387
    .line 388
    const/16 v2, 0x100

    .line 389
    .line 390
    if-eq v15, v2, :cond_11

    .line 391
    .line 392
    const/16 v2, 0x200

    .line 393
    .line 394
    if-eq v15, v2, :cond_10

    .line 395
    .line 396
    const/16 v2, 0x300

    .line 397
    .line 398
    if-eq v15, v2, :cond_10

    .line 399
    .line 400
    :cond_f
    move-object/from16 v7, v22

    .line 401
    .line 402
    goto :goto_c

    .line 403
    :cond_10
    move-object/from16 v7, v22

    .line 404
    .line 405
    move-object/from16 v2, v23

    .line 406
    .line 407
    invoke-static {v2, v7}, Lcom/auris/audioplayer/scanner/TagReader;->B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;

    .line 408
    .line 409
    .line 410
    move-result-object v2

    .line 411
    if-eqz v2, :cond_12

    .line 412
    .line 413
    or-int/lit8 v14, v18, 0x4

    .line 414
    .line 415
    invoke-virtual {v2}, Landroid/os/ParcelFileDescriptor;->detachFd()I

    .line 416
    .line 417
    .line 418
    move-result v15

    .line 419
    iput v15, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->B:I

    .line 420
    .line 421
    invoke-virtual {v2}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 422
    .line 423
    .line 424
    goto :goto_d

    .line 425
    :cond_11
    move-object/from16 v7, v22

    .line 426
    .line 427
    or-int/lit8 v2, v18, 0x4

    .line 428
    .line 429
    move v14, v2

    .line 430
    goto :goto_d

    .line 431
    :cond_12
    :goto_c
    move/from16 v14, v18

    .line 432
    .line 433
    :goto_d
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 434
    .line 435
    .line 436
    goto :goto_e

    .line 437
    :cond_13
    move-object/from16 v7, v22

    .line 438
    .line 439
    const/16 v16, 0x1

    .line 440
    .line 441
    const/4 v6, 0x1

    .line 442
    const/4 v14, 0x0

    .line 443
    :goto_e
    if-eqz v6, :cond_16

    .line 444
    .line 445
    const/4 v2, 0x0

    .line 446
    invoke-static {v8, v7, v3, v2}, Lׅ/rl1;->i(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 447
    .line 448
    .line 449
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 450
    if-eqz v3, :cond_16

    .line 451
    .line 452
    :try_start_1
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 453
    .line 454
    .line 455
    move-result v2

    .line 456
    invoke-static {v2}, Lcom/auris/audioplayer/jni/NativeUtils;->native_fd_st_mode(I)I

    .line 457
    .line 458
    .line 459
    move-result v2

    .line 460
    invoke-static {v2}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 461
    .line 462
    .line 463
    move-result v4

    .line 464
    if-nez v4, :cond_15

    .line 465
    .line 466
    invoke-static {v2}, Landroid/system/OsConstants;->S_ISLNK(I)Z

    .line 467
    .line 468
    .line 469
    move-result v4

    .line 470
    if-eqz v4, :cond_14

    .line 471
    .line 472
    goto :goto_f

    .line 473
    :cond_14
    new-instance v4, Ljava/lang/StringBuilder;

    .line 474
    .line 475
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-static {v2}, Ljava/lang/Integer;->toOctalString(I)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    const-string v0, " uri="

    .line 486
    .line 487
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v0

    .line 497
    invoke-static {v9, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 498
    .line 499
    .line 500
    const/16 v0, -0x2710

    .line 501
    .line 502
    const/16 v14, -0x2710

    .line 503
    .line 504
    goto :goto_10

    .line 505
    :catchall_1
    move-exception v0

    .line 506
    goto :goto_11

    .line 507
    :cond_15
    :goto_f
    const/4 v6, 0x0

    .line 508
    move-object/from16 v2, p1

    .line 509
    .line 510
    move v4, v11

    .line 511
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/scanner/TagReader;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIZ)I

    .line 512
    .line 513
    .line 514
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 515
    move v14, v0

    .line 516
    :goto_10
    :try_start_2
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 517
    .line 518
    .line 519
    goto :goto_12

    .line 520
    :goto_11
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 521
    .line 522
    .line 523
    throw v0

    .line 524
    :cond_16
    :goto_12
    invoke-virtual {v7}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    iget-object v0, v1, Lcom/auris/audioplayer/scanner/TagReader;->H:Ljava/util/HashMap;

    .line 529
    .line 530
    if-nez v0, :cond_17

    .line 531
    .line 532
    new-instance v0, Ljava/util/HashMap;

    .line 533
    .line 534
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 535
    .line 536
    .line 537
    iput-object v0, v1, Lcom/auris/audioplayer/scanner/TagReader;->H:Ljava/util/HashMap;

    .line 538
    .line 539
    :goto_13
    move-object v3, v0

    .line 540
    goto :goto_14

    .line 541
    :cond_17
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    check-cast v3, Ljava/lang/String;

    .line 546
    .line 547
    iput-object v3, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 548
    .line 549
    goto :goto_13

    .line 550
    :goto_14
    iget-object v0, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 551
    .line 552
    if-nez v0, :cond_1a

    .line 553
    .line 554
    iput-object v10, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 555
    .line 556
    :try_start_3
    invoke-virtual {v8}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    const/4 v6, 0x0

    .line 561
    invoke-virtual {v0, v2, v6}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 562
    .line 563
    .line 564
    move-result-object v4

    .line 565
    if-eqz v4, :cond_19

    .line 566
    .line 567
    iget-object v5, v4, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 568
    .line 569
    if-eqz v5, :cond_19

    .line 570
    .line 571
    invoke-virtual {v4, v0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    if-eqz v0, :cond_18

    .line 576
    .line 577
    goto :goto_15

    .line 578
    :cond_18
    move-object v0, v10

    .line 579
    :goto_15
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    iput-object v0, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 584
    .line 585
    goto :goto_16

    .line 586
    :catchall_2
    move-exception v0

    .line 587
    :try_start_4
    new-instance v4, Ljava/lang/StringBuilder;

    .line 588
    .line 589
    invoke-direct {v4, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v4

    .line 599
    invoke-static {v9, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 600
    .line 601
    .line 602
    :cond_19
    :goto_16
    iget-object v0, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 603
    .line 604
    invoke-virtual {v3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    :cond_1a
    if-ltz v14, :cond_1b

    .line 608
    .line 609
    iput v14, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 610
    .line 611
    goto :goto_17

    .line 612
    :cond_1b
    const/4 v6, 0x0

    .line 613
    iput v6, v12, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 614
    .line 615
    :goto_17
    move v7, v14

    .line 616
    goto :goto_19

    .line 617
    :cond_1c
    const/16 v19, 0x0

    .line 618
    .line 619
    return v19

    .line 620
    :goto_18
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 621
    .line 622
    .line 623
    const/4 v7, 0x0

    .line 624
    :goto_19
    return v7

    .line 625
    :cond_1d
    const/4 v5, 0x0

    .line 626
    const/16 v16, 0x1

    .line 627
    .line 628
    const/16 v19, 0x0

    .line 629
    .line 630
    :try_start_5
    invoke-virtual {v4, v8, v2, v3, v5}, Lׅ/sl1;->Р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 631
    .line 632
    .line 633
    move-result-object v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 634
    if-eqz v3, :cond_1e

    .line 635
    .line 636
    const/4 v7, 0x1

    .line 637
    goto :goto_1a

    .line 638
    :cond_1e
    const/4 v7, 0x0

    .line 639
    :goto_1a
    const/4 v6, 0x1

    .line 640
    move/from16 v4, p2

    .line 641
    .line 642
    move/from16 v5, p3

    .line 643
    .line 644
    :try_start_6
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/scanner/TagReader;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIZ)I

    .line 645
    .line 646
    .line 647
    move-result v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 648
    if-eqz v7, :cond_1f

    .line 649
    .line 650
    :try_start_7
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0

    .line 651
    .line 652
    .line 653
    return v2

    .line 654
    :catch_0
    move-exception v0

    .line 655
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 656
    .line 657
    .line 658
    :cond_1f
    return v2

    .line 659
    :catchall_3
    move-exception v0

    .line 660
    move-object v11, v3

    .line 661
    :goto_1b
    move-object v1, v0

    .line 662
    goto :goto_1c

    .line 663
    :catchall_4
    move-exception v0

    .line 664
    move-object v11, v5

    .line 665
    const/4 v7, 0x0

    .line 666
    goto :goto_1b

    .line 667
    :goto_1c
    if-eqz v7, :cond_20

    .line 668
    .line 669
    :try_start_8
    invoke-virtual {v11}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1

    .line 670
    .line 671
    .line 672
    goto :goto_1d

    .line 673
    :catch_1
    move-exception v0

    .line 674
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 675
    .line 676
    .line 677
    :cond_20
    :goto_1d
    throw v1
.end method

.method public final close()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auris/audioplayer/scanner/TagAndMeta;->close()V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v4, v0, v2

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    invoke-direct {p0, v0, v1}, Lcom/auris/audioplayer/scanner/TagReader;->native_release(J)V

    .line 15
    .line 16
    .line 17
    iput-wide v2, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->K:Lׅ/sl1;

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/sl1;->close()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public decodeChars4(Ljava/nio/ByteBuffer;I)[C
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->A:Ljava/nio/charset/CharsetDecoder;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/auris/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, p2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    if-le p2, v3, :cond_2

    .line 18
    .line 19
    mul-int/lit8 v1, p2, 0x2

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    :goto_0
    const/16 v5, 0x20

    .line 23
    .line 24
    if-ge v3, v5, :cond_1

    .line 25
    .line 26
    shl-int v5, v4, v3

    .line 27
    .line 28
    add-int/lit8 v5, v5, -0xc

    .line 29
    .line 30
    if-gt v1, v5, :cond_0

    .line 31
    .line 32
    move v1, v5

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    div-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    invoke-static {v1}, Ljava/nio/CharBuffer;->allocate(I)Ljava/nio/CharBuffer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/auris/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :cond_2
    :goto_2
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-le p2, v3, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 55
    .line 56
    .line 57
    :cond_3
    invoke-virtual {v1}, Ljava/nio/CharBuffer;->clear()Ljava/nio/Buffer;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1, v1, v4}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;Ljava/nio/CharBuffer;Z)Ljava/nio/charset/CoderResult;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object p2, Ljava/nio/charset/CoderResult;->OVERFLOW:Ljava/nio/charset/CoderResult;

    .line 68
    .line 69
    if-eq p1, p2, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/nio/charset/CharsetDecoder;->flush(Ljava/nio/CharBuffer;)Ljava/nio/charset/CoderResult;

    .line 72
    .line 73
    .line 74
    :cond_4
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-ge p1, p2, :cond_5

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/nio/CharBuffer;->append(C)Ljava/nio/CharBuffer;

    .line 85
    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_5
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    sub-int/2addr p1, v4

    .line 93
    invoke-virtual {v1, p1, v2}, Ljava/nio/CharBuffer;->put(IC)Ljava/nio/CharBuffer;

    .line 94
    .line 95
    .line 96
    :goto_3
    invoke-virtual {v1}, Ljava/nio/CharBuffer;->array()[C

    .line 97
    .line 98
    .line 99
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    return-object p1

    .line 101
    :goto_4
    const-string p2, "TagReader"

    .line 102
    .line 103
    const-string v0, ""

    .line 104
    .line 105
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    return-object p1
.end method

.method public decodeChars4Str(Ljava/nio/ByteBuffer;IZ)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auris/audioplayer/scanner/TagReader;->decodeChars4(Ljava/nio/ByteBuffer;I)[C

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0, p2}, Ljava/lang/String;->copyValueOf([CII)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :cond_0
    return-object p1
.end method

.method public final finalize()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auris/audioplayer/scanner/TagReader;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIZ)I
    .locals 12

    .line 1
    move/from16 v0, p4

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    sget-object v3, Lׅ/hz1;->B:Lׅ/hz1;

    .line 7
    .line 8
    iget v3, v3, Lׅ/hz1;->В:I

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v3, v4, :cond_0

    .line 12
    .line 13
    and-int/lit16 v3, v0, 0x300

    .line 14
    .line 15
    const/16 v4, 0x300

    .line 16
    .line 17
    if-ne v3, v4, :cond_0

    .line 18
    .line 19
    and-int/lit16 v0, v0, -0x301

    .line 20
    .line 21
    or-int/lit16 v0, v0, 0x200

    .line 22
    .line 23
    :cond_0
    move v9, v0

    .line 24
    invoke-virtual {v1}, Lcom/auris/audioplayer/scanner/TagAndMeta;->reset()V

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x1f

    .line 28
    .line 29
    const/4 v3, -0x1

    .line 30
    if-eqz p5, :cond_2

    .line 31
    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :cond_1
    const/4 v4, -0x1

    .line 44
    :goto_0
    invoke-static {p1, v4, p3}, Lcom/auris/audioplayer/scanner/FFMpegTagReader;->native_scan_file_type(Ljava/lang/String;II)I

    .line 45
    .line 46
    .line 47
    move-result v4
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    if-eq p3, v4, :cond_2

    .line 49
    .line 50
    if-le v4, v3, :cond_2

    .line 51
    .line 52
    if-gt v4, v0, :cond_2

    .line 53
    .line 54
    move v8, v4

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move v8, p3

    .line 57
    :goto_1
    const/16 p3, 0xa

    .line 58
    .line 59
    if-eq v8, p3, :cond_7

    .line 60
    .line 61
    const/16 p3, 0x11

    .line 62
    .line 63
    if-eq v8, p3, :cond_5

    .line 64
    .line 65
    packed-switch v8, :pswitch_data_0

    .line 66
    .line 67
    .line 68
    :try_start_1
    iget-wide v4, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 69
    .line 70
    if-eqz p2, :cond_3

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    move v7, v3

    .line 77
    goto :goto_2

    .line 78
    :catch_1
    move-exception v0

    .line 79
    move-object p1, v0

    .line 80
    move p3, v8

    .line 81
    goto/16 :goto_8

    .line 82
    .line 83
    :cond_3
    const/4 v7, -0x1

    .line 84
    :goto_2
    iget-object v10, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 85
    .line 86
    move-object v3, p0

    .line 87
    move-object v6, p1

    .line 88
    invoke-direct/range {v3 .. v10}, Lcom/auris/audioplayer/scanner/TagReader;->native_scan_file(JLjava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    goto :goto_7

    .line 93
    :pswitch_0
    iget-wide v4, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 94
    .line 95
    if-eqz p2, :cond_4

    .line 96
    .line 97
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    move v7, v3

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    const/4 v7, -0x1

    .line 104
    :goto_3
    iget-object v10, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 105
    .line 106
    move-object v3, p0

    .line 107
    move-object v6, p1

    .line 108
    invoke-static/range {v3 .. v10}, Lcom/auris/audioplayer/scanner/ModTagReader;->native_scan_file(Lcom/auris/audioplayer/scanner/TagReader;JLjava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    goto :goto_7

    .line 113
    :cond_5
    if-eqz p2, :cond_6

    .line 114
    .line 115
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    :cond_6
    invoke-static {p1, v3, v8, v9, v1}, Lcom/auris/audioplayer/scanner/FFMpegTagReader;->native_scan_file(Ljava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    goto :goto_7

    .line 124
    :cond_7
    and-int/lit8 v4, v9, 0x20

    .line 125
    .line 126
    if-eqz v4, :cond_9

    .line 127
    .line 128
    if-eqz p2, :cond_8

    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    goto :goto_4

    .line 135
    :cond_8
    const/4 v4, -0x1

    .line 136
    :goto_4
    const/16 v5, 0x20

    .line 137
    .line 138
    invoke-static {p1, v4, v8, v5, v1}, Lcom/auris/audioplayer/scanner/FFMpegTagReader;->native_scan_file(Ljava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    move v11, v4

    .line 143
    goto :goto_5

    .line 144
    :cond_9
    const/4 v11, 0x0

    .line 145
    :goto_5
    and-int/lit8 v9, v9, -0x21

    .line 146
    .line 147
    if-eqz v9, :cond_b

    .line 148
    .line 149
    iget-wide v4, p0, Lcom/auris/audioplayer/scanner/TagReader;->x:J

    .line 150
    .line 151
    if-eqz p2, :cond_a

    .line 152
    .line 153
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    move v7, v3

    .line 158
    goto :goto_6

    .line 159
    :cond_a
    const/4 v7, -0x1

    .line 160
    :goto_6
    iget-object v10, p0, Lcom/auris/audioplayer/scanner/TagReader;->B:Lcom/auris/audioplayer/scanner/TagAndMeta;

    .line 161
    .line 162
    move-object v3, p0

    .line 163
    move-object v6, p1

    .line 164
    invoke-direct/range {v3 .. v10}, Lcom/auris/audioplayer/scanner/TagReader;->native_scan_file(JLjava/lang/String;IIILcom/auris/audioplayer/scanner/TagAndMeta;)I

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    or-int/2addr p1, v11

    .line 169
    goto :goto_7

    .line 170
    :cond_b
    move p1, v11

    .line 171
    :goto_7
    if-gt v8, v0, :cond_c

    .line 172
    .line 173
    iput v8, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 174
    .line 175
    iput p1, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 176
    .line 177
    return p1

    .line 178
    :cond_c
    new-instance p1, Ljava/lang/AssertionError;

    .line 179
    .line 180
    invoke-direct {p1, v8}, Ljava/lang/AssertionError;-><init>(I)V

    .line 181
    .line 182
    .line 183
    throw p1
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 184
    :goto_8
    const-string p2, "TagReader"

    .line 185
    .line 186
    const-string v0, ""

    .line 187
    .line 188
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    iput p3, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 192
    .line 193
    iput v2, v1, Lcom/auris/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 194
    .line 195
    return v2

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
