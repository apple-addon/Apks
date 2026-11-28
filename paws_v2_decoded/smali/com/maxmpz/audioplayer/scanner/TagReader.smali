.class public final Lcom/maxmpz/audioplayer/scanner/TagReader;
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

.field public final B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

.field public H:Ljava/util/HashMap;

.field public final K:Lׅ/gk1;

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
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/TagReader;->Р:Landroid/graphics/Point;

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
    sput-object v0, Lcom/maxmpz/audioplayer/scanner/TagReader;->P:[Ljava/lang/String;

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
    sput-object v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->р:[Ljava/lang/String;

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
    new-instance v0, Lׅ/gk1;

    invoke-direct {v0}, Lׅ/gk1;-><init>()V

    invoke-direct {p0, p1, v0}, Lcom/maxmpz/audioplayer/scanner/TagReader;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/gk1;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    invoke-direct {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;-><init>()V

    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 4
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->y:Landroid/content/Context;

    .line 5
    sget-object p1, Lׅ/sk;->В:Ljava/nio/charset/Charset;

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

    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->A:Ljava/nio/charset/CharsetDecoder;

    const/16 p1, 0x4000

    .line 9
    invoke-static {p1}, Ljava/nio/CharBuffer;->allocate(I)Ljava/nio/CharBuffer;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

    .line 10
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_create()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    .line 11
    iput-object p2, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->K:Lׅ/gk1;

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
    sget-object v2, Lcom/maxmpz/audioplayer/scanner/TagReader;->Р:Landroid/graphics/Point;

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

.method private native native_scan_file(JLjava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I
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
    sget-boolean v1, Lׅ/p31;->Н:Z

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
    invoke-static {}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_get_test_ashmem_fd()I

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
    invoke-static {v2, v5, v6, v3}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_fd_lseek(IJI)J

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
    invoke-static {v2, v5, v6, v3}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_fd_lseek(IJI)J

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
    invoke-static {v5, v2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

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
    invoke-static {v2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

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
    invoke-static {v2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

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
    invoke-static {v2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 156
    .line 157
    .line 158
    :cond_a
    throw v0
.end method

.method public static declared-synchronized Х(I)V
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/scanner/TagReader;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_set_max_tag(I)V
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
    .locals 11

    .line 1
    const/4 v1, 0x0

    .line 2
    const/4 v2, 0x0

    .line 3
    :try_start_0
    invoke-static {p1}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/scanner/TagReader;->х(Ljava/lang/String;II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    move-object p1, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->K:Lׅ/gk1;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->y:Landroid/content/Context;

    .line 20
    .line 21
    const-string v4, "r"

    .line 22
    .line 23
    invoke-virtual {v0, v3, p1, v4, v2}, Lׅ/gk1;->р(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 24
    .line 25
    .line 26
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    if-eqz v7, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    :cond_1
    const/4 v10, 0x1

    .line 31
    move-object v5, p0

    .line 32
    move-object v6, p1

    .line 33
    move v8, p2

    .line 34
    move v9, p3

    .line 35
    :try_start_1
    invoke-virtual/range {v5 .. v10}, Lcom/maxmpz/audioplayer/scanner/TagReader;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIZ)I

    .line 36
    .line 37
    .line 38
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-static {v7}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return p1

    .line 45
    :catchall_1
    move-exception v0

    .line 46
    move-object p1, v0

    .line 47
    move-object v2, v7

    .line 48
    :goto_0
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-static {v2}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    throw p1
.end method

.method public final close()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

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
    invoke-direct {p0, v0, v1}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_release(J)V

    .line 15
    .line 16
    .line 17
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->K:Lׅ/gk1;

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/gk1;->close()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public decodeChars4(Ljava/nio/ByteBuffer;I)[C
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->A:Ljava/nio/charset/CharsetDecoder;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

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
    mul-int/lit8 p2, p2, 0x2

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    :goto_0
    const/16 v3, 0x20

    .line 23
    .line 24
    if-ge v1, v3, :cond_1

    .line 25
    .line 26
    shl-int v3, v4, v1

    .line 27
    .line 28
    add-int/lit8 v3, v3, -0xc

    .line 29
    .line 30
    if-gt p2, v3, :cond_0

    .line 31
    .line 32
    move p2, v3

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    :goto_1
    div-int/lit8 p2, p2, 0x2

    .line 38
    .line 39
    invoke-static {p2}, Ljava/nio/CharBuffer;->allocate(I)Ljava/nio/CharBuffer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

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
    invoke-virtual {v1}, Ljava/nio/CharBuffer;->clear()Ljava/nio/Buffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1, v1, v4}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;Ljava/nio/CharBuffer;Z)Ljava/nio/charset/CoderResult;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object p2, Ljava/nio/charset/CoderResult;->OVERFLOW:Ljava/nio/charset/CoderResult;

    .line 59
    .line 60
    if-eq p1, p2, :cond_3

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/nio/charset/CharsetDecoder;->flush(Ljava/nio/CharBuffer;)Ljava/nio/charset/CoderResult;

    .line 63
    .line 64
    .line 65
    :cond_3
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-virtual {v1}, Ljava/nio/Buffer;->capacity()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-ge p1, p2, :cond_4

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/nio/CharBuffer;->append(C)Ljava/nio/CharBuffer;

    .line 76
    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    sub-int/2addr p1, v4

    .line 84
    invoke-virtual {v1, p1, v2}, Ljava/nio/CharBuffer;->put(IC)Ljava/nio/CharBuffer;

    .line 85
    .line 86
    .line 87
    :goto_3
    invoke-virtual {v1}, Ljava/nio/CharBuffer;->array()[C

    .line 88
    .line 89
    .line 90
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    return-object p1

    .line 92
    :goto_4
    const-string p2, "TagReader"

    .line 93
    .line 94
    const-string v0, ""

    .line 95
    .line 96
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 97
    .line 98
    .line 99
    const/4 p1, 0x0

    .line 100
    return-object p1
.end method

.method public decodeChars4Str(Ljava/nio/ByteBuffer;IZ)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/scanner/TagReader;->decodeChars4(Ljava/nio/ByteBuffer;I)[C

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object p2, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->X:Ljava/nio/CharBuffer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    add-int/lit8 p2, p2, -0x1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {p1, v0, p2}, Ljava/lang/String;->copyValueOf([CII)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_1
    return-object p1
.end method

.method public final finalize()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagReader;->close()V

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
    .locals 11

    .line 1
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    sget-object v3, Lׅ/hz1;->B:Lׅ/hz1;

    .line 5
    .line 6
    iget v3, v3, Lׅ/hz1;->В:I

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v3, v4, :cond_0

    .line 10
    .line 11
    and-int/lit16 v3, p4, 0x300

    .line 12
    .line 13
    const/16 v4, 0x300

    .line 14
    .line 15
    if-ne v3, v4, :cond_0

    .line 16
    .line 17
    and-int/lit16 v0, p4, -0x301

    .line 18
    .line 19
    or-int/lit16 v0, v0, 0x200

    .line 20
    .line 21
    move v9, v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v9, p4

    .line 24
    :goto_0
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->reset()V

    .line 25
    .line 26
    .line 27
    const/4 v0, -0x1

    .line 28
    if-eqz p5, :cond_2

    .line 29
    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    goto :goto_1

    .line 37
    :catch_0
    move-exception v0

    .line 38
    move-object p1, v0

    .line 39
    goto/16 :goto_9

    .line 40
    .line 41
    :cond_1
    const/4 v3, -0x1

    .line 42
    :goto_1
    invoke-static {p1, v3, p3}, Lcom/maxmpz/audioplayer/scanner/FFMpegTagReader;->native_scan_file_type(Ljava/lang/String;II)I

    .line 43
    .line 44
    .line 45
    move-result v3
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    if-eq p3, v3, :cond_2

    .line 47
    .line 48
    if-le v3, v0, :cond_2

    .line 49
    .line 50
    const/16 v4, 0x1f

    .line 51
    .line 52
    if-gt v3, v4, :cond_2

    .line 53
    .line 54
    move v8, v3

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    move v8, p3

    .line 57
    :goto_2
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
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

    .line 69
    .line 70
    if-eqz p2, :cond_3

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    move v7, v0

    .line 77
    goto :goto_3

    .line 78
    :catch_1
    move-exception v0

    .line 79
    move-object p1, v0

    .line 80
    move p3, v8

    .line 81
    goto/16 :goto_9

    .line 82
    .line 83
    :cond_3
    const/4 v7, -0x1

    .line 84
    :goto_3
    iget-object v10, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 85
    .line 86
    move-object v3, p0

    .line 87
    move-object v6, p1

    .line 88
    invoke-direct/range {v3 .. v10}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_scan_file(JLjava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    goto :goto_8

    .line 93
    :pswitch_0
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

    .line 94
    .line 95
    if-eqz p2, :cond_4

    .line 96
    .line 97
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    move v7, v0

    .line 102
    goto :goto_4

    .line 103
    :cond_4
    const/4 v7, -0x1

    .line 104
    :goto_4
    iget-object v10, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 105
    .line 106
    move-object v3, p0

    .line 107
    move-object v6, p1

    .line 108
    invoke-static/range {v3 .. v10}, Lcom/maxmpz/audioplayer/scanner/ModTagReader;->native_scan_file(Lcom/maxmpz/audioplayer/scanner/TagReader;JLjava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    goto :goto_8

    .line 113
    :cond_5
    if-eqz p2, :cond_6

    .line 114
    .line 115
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    :cond_6
    invoke-static {p1, v0, v8, v9, v1}, Lcom/maxmpz/audioplayer/scanner/FFMpegTagReader;->native_scan_file(Ljava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    goto :goto_8

    .line 124
    :cond_7
    and-int/lit8 p3, v9, 0x20

    .line 125
    .line 126
    if-eqz p3, :cond_9

    .line 127
    .line 128
    if-eqz p2, :cond_8

    .line 129
    .line 130
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 131
    .line 132
    .line 133
    move-result p3

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    const/4 p3, -0x1

    .line 136
    :goto_5
    const/16 v4, 0x20

    .line 137
    .line 138
    invoke-static {p1, p3, v8, v4, v1}, Lcom/maxmpz/audioplayer/scanner/FFMpegTagReader;->native_scan_file(Ljava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 139
    .line 140
    .line 141
    move-result p3

    .line 142
    goto :goto_6

    .line 143
    :cond_9
    const/4 p3, 0x0

    .line 144
    :goto_6
    and-int/lit8 v9, v9, -0x21

    .line 145
    .line 146
    if-eqz v9, :cond_b

    .line 147
    .line 148
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->x:J

    .line 149
    .line 150
    if-eqz p2, :cond_a

    .line 151
    .line 152
    invoke-virtual {p2}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    move v7, v0

    .line 157
    goto :goto_7

    .line 158
    :cond_a
    const/4 v7, -0x1

    .line 159
    :goto_7
    iget-object v10, p0, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 160
    .line 161
    move-object v3, p0

    .line 162
    move-object v6, p1

    .line 163
    invoke-direct/range {v3 .. v10}, Lcom/maxmpz/audioplayer/scanner/TagReader;->native_scan_file(JLjava/lang/String;IIILcom/maxmpz/audioplayer/scanner/TagAndMeta;)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    or-int/2addr p1, p3

    .line 168
    goto :goto_8

    .line 169
    :cond_b
    move p1, p3

    .line 170
    :goto_8
    iput v8, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 171
    .line 172
    iput p1, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 173
    .line 174
    return p1

    .line 175
    :goto_9
    const-string p2, "TagReader"

    .line 176
    .line 177
    const-string v0, ""

    .line 178
    .line 179
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 180
    .line 181
    .line 182
    iput p3, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 183
    .line 184
    iput v2, v1, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 185
    .line 186
    return v2

    .line 187
    :pswitch_data_0
    .packed-switch 0x19
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final х(Ljava/lang/String;II)I
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v5, p3

    .line 4
    .line 5
    const-string v7, ""

    .line 6
    .line 7
    const-string v8, "TagReader"

    .line 8
    .line 9
    iget-object v0, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->y:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v9, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 12
    .line 13
    const-string v10, "uri="

    .line 14
    .line 15
    const-string v2, "scanProviderFile BAD non-file pfd st_mode=0"

    .line 16
    .line 17
    and-int/lit16 v3, v5, 0x2000

    .line 18
    .line 19
    const/4 v11, 0x0

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x0

    .line 25
    :goto_0
    and-int/lit16 v6, v5, 0x300

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {v9}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->reset()V

    .line 28
    .line 29
    .line 30
    move/from16 v12, p2

    .line 31
    .line 32
    iput v12, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 33
    .line 34
    iget-object v13, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->K:Lׅ/gk1;

    .line 35
    .line 36
    move-object/from16 v14, p1

    .line 37
    .line 38
    invoke-virtual {v13, v0, v14}, Lׅ/gk1;->K(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v16

    .line 42
    if-eqz v16, :cond_1b

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    sget-object v13, Lcom/maxmpz/audioplayer/scanner/TagReader;->р:[Ljava/lang/String;

    .line 47
    .line 48
    :goto_1
    move-object/from16 v17, v13

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    const/16 v20, 0x0

    .line 53
    .line 54
    goto/16 :goto_18

    .line 55
    .line 56
    :cond_1
    sget-object v13, Lcom/maxmpz/audioplayer/scanner/TagReader;->P:[Ljava/lang/String;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :goto_2
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 60
    .line 61
    .line 62
    move-result-object v15

    .line 63
    const/16 v19, 0x0

    .line 64
    .line 65
    const/16 v20, 0x0

    .line 66
    .line 67
    const/16 v18, 0x0

    .line 68
    .line 69
    invoke-virtual/range {v15 .. v20}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 70
    .line 71
    .line 72
    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    move-object/from16 v21, v15

    .line 74
    .line 75
    move-object/from16 v15, v16

    .line 76
    .line 77
    if-eqz v13, :cond_12

    .line 78
    .line 79
    :try_start_1
    invoke-interface {v13}, Landroid/database/Cursor;->moveToFirst()Z

    .line 80
    .line 81
    .line 82
    move-result v17

    .line 83
    if-eqz v17, :cond_e

    .line 84
    .line 85
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v23

    .line 89
    const/4 v4, 0x1

    .line 90
    invoke-interface {v13, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v25

    .line 94
    invoke-static/range {v23 .. v23}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_2

    .line 99
    .line 100
    if-nez v25, :cond_2

    .line 101
    .line 102
    const/4 v4, 0x1

    .line 103
    :goto_3
    const/16 v19, 0x0

    .line 104
    .line 105
    goto/16 :goto_b

    .line 106
    .line 107
    :cond_2
    const/4 v4, 0x2

    .line 108
    invoke-interface {v13, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v18

    .line 112
    const/4 v4, 0x3

    .line 113
    invoke-interface {v13, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    const/4 v11, 0x4

    .line 118
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v22

    .line 122
    const/16 v32, 0x4

    .line 123
    .line 124
    const/4 v11, 0x5

    .line 125
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    move/from16 v33, v3

    .line 130
    .line 131
    const/4 v3, 0x6

    .line 132
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    move/from16 v34, v3

    .line 137
    .line 138
    const/4 v3, 0x7

    .line 139
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    move-object/from16 v35, v3

    .line 144
    .line 145
    const/16 v3, 0x8

    .line 146
    .line 147
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    move-object/from16 v36, v3

    .line 152
    .line 153
    const/16 v3, 0x9

    .line 154
    .line 155
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v37

    .line 159
    const/16 v38, 0x9

    .line 160
    .line 161
    const/16 v3, 0xa

    .line 162
    .line 163
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    move/from16 v39, v3

    .line 168
    .line 169
    const/16 v3, 0xb

    .line 170
    .line 171
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    if-eqz v3, :cond_5

    .line 176
    .line 177
    move/from16 v40, v4

    .line 178
    .line 179
    array-length v4, v3

    .line 180
    if-nez v4, :cond_3

    .line 181
    .line 182
    const/4 v4, 0x0

    .line 183
    new-array v3, v4, [F

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_3
    array-length v4, v3

    .line 187
    div-int/lit8 v4, v4, 0x4

    .line 188
    .line 189
    new-array v4, v4, [F

    .line 190
    .line 191
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v3, v4}, Ljava/nio/FloatBuffer;->get([F)Ljava/nio/FloatBuffer;

    .line 200
    .line 201
    .line 202
    move-object v3, v4

    .line 203
    :goto_4
    iput-object v3, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->wave:[F

    .line 204
    .line 205
    array-length v4, v3

    .line 206
    if-lez v4, :cond_4

    .line 207
    .line 208
    array-length v4, v3

    .line 209
    move-object/from16 v41, v11

    .line 210
    .line 211
    const/16 v11, 0x64

    .line 212
    .line 213
    if-eq v4, v11, :cond_6

    .line 214
    .line 215
    invoke-static {v11, v3}, Lׅ/oz1;->X(I[F)[F

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    iput-object v3, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->wave:[F

    .line 220
    .line 221
    goto :goto_6

    .line 222
    :catchall_1
    move-exception v0

    .line 223
    goto/16 :goto_e

    .line 224
    .line 225
    :cond_4
    :goto_5
    move-object/from16 v41, v11

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_5
    move/from16 v40, v4

    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_6
    :goto_6
    and-int/lit8 v3, v5, 0x20

    .line 232
    .line 233
    if-eqz v3, :cond_7

    .line 234
    .line 235
    const/16 v3, 0xc

    .line 236
    .line 237
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 238
    .line 239
    .line 240
    move-result v27

    .line 241
    const/16 v3, 0xd

    .line 242
    .line 243
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 244
    .line 245
    .line 246
    move-result v28

    .line 247
    const/16 v3, 0xe

    .line 248
    .line 249
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 250
    .line 251
    .line 252
    move-result v26

    .line 253
    const/16 v3, 0xf

    .line 254
    .line 255
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 256
    .line 257
    .line 258
    move-result v29

    .line 259
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 260
    .line 261
    const/16 v30, 0x0

    .line 262
    .line 263
    const/16 v31, 0x0

    .line 264
    .line 265
    move-object/from16 v24, v3

    .line 266
    .line 267
    invoke-virtual/range {v24 .. v31}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->setAudioProperties(IIIIIZLjava/lang/String;)V

    .line 268
    .line 269
    .line 270
    const/4 v4, 0x2

    .line 271
    goto :goto_7

    .line 272
    :cond_7
    const/4 v4, 0x0

    .line 273
    :goto_7
    or-int/lit8 v3, v4, 0x1

    .line 274
    .line 275
    const/16 v11, 0x10

    .line 276
    .line 277
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 278
    .line 279
    .line 280
    move-result v11

    .line 281
    move/from16 v19, v3

    .line 282
    .line 283
    and-int/lit16 v3, v5, 0x1000

    .line 284
    .line 285
    if-eqz v3, :cond_9

    .line 286
    .line 287
    and-int/lit8 v3, v11, 0x4

    .line 288
    .line 289
    if-eqz v3, :cond_8

    .line 290
    .line 291
    or-int/lit8 v3, v4, 0x9

    .line 292
    .line 293
    move/from16 v19, v3

    .line 294
    .line 295
    :cond_8
    const/16 v30, 0x0

    .line 296
    .line 297
    goto :goto_9

    .line 298
    :cond_9
    if-eqz v33, :cond_8

    .line 299
    .line 300
    const/16 v3, 0x11

    .line 301
    .line 302
    invoke-interface {v13, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    const/16 v11, 0x12

    .line 307
    .line 308
    invoke-interface {v13, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    invoke-static {v11}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 313
    .line 314
    .line 315
    move-result v24

    .line 316
    if-nez v24, :cond_a

    .line 317
    .line 318
    move-object v3, v11

    .line 319
    goto :goto_8

    .line 320
    :cond_a
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 321
    .line 322
    .line 323
    move-result v11

    .line 324
    if-nez v11, :cond_b

    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_b
    const/4 v3, 0x0

    .line 328
    :goto_8
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 329
    .line 330
    .line 331
    move-result v11

    .line 332
    if-nez v11, :cond_c

    .line 333
    .line 334
    or-int/lit8 v4, v4, 0x9

    .line 335
    .line 336
    move-object/from16 v30, v3

    .line 337
    .line 338
    move/from16 v19, v4

    .line 339
    .line 340
    goto :goto_9

    .line 341
    :cond_c
    move-object/from16 v30, v3

    .line 342
    .line 343
    :goto_9
    iget-object v3, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->B:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 344
    .line 345
    move/from16 v33, v34

    .line 346
    .line 347
    const/16 v34, 0x0

    .line 348
    .line 349
    move-object/from16 v25, v35

    .line 350
    .line 351
    const/16 v35, 0x0

    .line 352
    .line 353
    const/16 v31, 0x0

    .line 354
    .line 355
    move-object/from16 v28, v18

    .line 356
    .line 357
    move-object/from16 v24, v22

    .line 358
    .line 359
    move-object/from16 v29, v36

    .line 360
    .line 361
    move-object/from16 v27, v37

    .line 362
    .line 363
    move/from16 v32, v39

    .line 364
    .line 365
    move-object/from16 v26, v41

    .line 366
    .line 367
    move-object/from16 v22, v3

    .line 368
    .line 369
    invoke-virtual/range {v22 .. v35}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->setTags(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II[I[Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    const/16 v16, 0x1

    .line 373
    .line 374
    and-int/lit8 v3, v40, 0x1

    .line 375
    .line 376
    if-eqz v3, :cond_d

    .line 377
    .line 378
    const/4 v4, 0x1

    .line 379
    goto :goto_a

    .line 380
    :cond_d
    const/4 v4, 0x0

    .line 381
    :goto_a
    move v11, v4

    .line 382
    const/4 v4, 0x0

    .line 383
    goto :goto_b

    .line 384
    :cond_e
    const/4 v4, 0x0

    .line 385
    const/4 v11, 0x0

    .line 386
    goto/16 :goto_3

    .line 387
    .line 388
    :goto_b
    if-eqz v11, :cond_11

    .line 389
    .line 390
    const/16 v3, 0x100

    .line 391
    .line 392
    if-eq v6, v3, :cond_10

    .line 393
    .line 394
    const/16 v3, 0x200

    .line 395
    .line 396
    if-eq v6, v3, :cond_f

    .line 397
    .line 398
    const/16 v3, 0x300

    .line 399
    .line 400
    if-eq v6, v3, :cond_f

    .line 401
    .line 402
    goto :goto_c

    .line 403
    :cond_f
    move-object/from16 v3, v21

    .line 404
    .line 405
    invoke-static {v3, v15}, Lcom/maxmpz/audioplayer/scanner/TagReader;->B(Landroid/content/ContentResolver;Landroid/net/Uri;)Landroid/os/ParcelFileDescriptor;

    .line 406
    .line 407
    .line 408
    move-result-object v3

    .line 409
    if-eqz v3, :cond_11

    .line 410
    .line 411
    or-int/lit8 v6, v19, 0x4

    .line 412
    .line 413
    invoke-virtual {v3}, Landroid/os/ParcelFileDescriptor;->detachFd()I

    .line 414
    .line 415
    .line 416
    move-result v11

    .line 417
    iput v11, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 418
    .line 419
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 420
    .line 421
    .line 422
    move v3, v6

    .line 423
    goto :goto_d

    .line 424
    :cond_10
    or-int/lit8 v3, v19, 0x4

    .line 425
    .line 426
    goto :goto_d

    .line 427
    :cond_11
    :goto_c
    move/from16 v3, v19

    .line 428
    .line 429
    :goto_d
    :try_start_2
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 430
    .line 431
    .line 432
    goto :goto_f

    .line 433
    :goto_e
    invoke-interface {v13}, Landroid/database/Cursor;->close()V

    .line 434
    .line 435
    .line 436
    throw v0

    .line 437
    :cond_12
    const/16 v16, 0x1

    .line 438
    .line 439
    const/4 v3, 0x0

    .line 440
    const/4 v4, 0x1

    .line 441
    :goto_f
    if-eqz v4, :cond_15

    .line 442
    .line 443
    const-string v4, "r"

    .line 444
    .line 445
    const/4 v6, 0x0

    .line 446
    invoke-static {v0, v15, v4, v6}, Lׅ/fk1;->a(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    .line 447
    .line 448
    .line 449
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 450
    if-eqz v4, :cond_15

    .line 451
    .line 452
    :try_start_3
    invoke-virtual {v4}, Landroid/os/ParcelFileDescriptor;->getFd()I

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    invoke-static {v3}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_fd_st_mode(I)I

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    invoke-static {v3}, Landroid/system/OsConstants;->S_ISREG(I)Z

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    if-nez v6, :cond_14

    .line 465
    .line 466
    invoke-static {v3}, Landroid/system/OsConstants;->S_ISLNK(I)Z

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    if-eqz v6, :cond_13

    .line 471
    .line 472
    goto :goto_10

    .line 473
    :cond_13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 474
    .line 475
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-static {v3}, Ljava/lang/Integer;->toOctalString(I)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    const-string v2, " uri="

    .line 486
    .line 487
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    invoke-static {v8, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 498
    .line 499
    .line 500
    const/16 v2, -0x2710

    .line 501
    .line 502
    move-object v3, v4

    .line 503
    goto :goto_11

    .line 504
    :catchall_2
    move-exception v0

    .line 505
    move-object v3, v4

    .line 506
    goto :goto_12

    .line 507
    :cond_14
    :goto_10
    const/4 v6, 0x0

    .line 508
    move-object v3, v4

    .line 509
    move v4, v12

    .line 510
    move-object v2, v14

    .line 511
    :try_start_4
    invoke-virtual/range {v1 .. v6}, Lcom/maxmpz/audioplayer/scanner/TagReader;->А(Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIZ)I

    .line 512
    .line 513
    .line 514
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 515
    :goto_11
    :try_start_5
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 516
    .line 517
    .line 518
    move v3, v2

    .line 519
    goto :goto_13

    .line 520
    :catchall_3
    move-exception v0

    .line 521
    :goto_12
    invoke-static {v3}, Lcom/maxmpz/utils/Utils;->В(Ljava/io/Closeable;)V

    .line 522
    .line 523
    .line 524
    throw v0

    .line 525
    :cond_15
    :goto_13
    invoke-virtual {v15}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    iget-object v4, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->H:Ljava/util/HashMap;

    .line 530
    .line 531
    if-nez v4, :cond_16

    .line 532
    .line 533
    new-instance v4, Ljava/util/HashMap;

    .line 534
    .line 535
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 536
    .line 537
    .line 538
    iput-object v4, v1, Lcom/maxmpz/audioplayer/scanner/TagReader;->H:Ljava/util/HashMap;

    .line 539
    .line 540
    goto :goto_14

    .line 541
    :cond_16
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v5

    .line 545
    check-cast v5, Ljava/lang/String;

    .line 546
    .line 547
    iput-object v5, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 548
    .line 549
    :goto_14
    iget-object v5, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 550
    .line 551
    if-nez v5, :cond_19

    .line 552
    .line 553
    iput-object v7, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 554
    .line 555
    if-eqz v2, :cond_19

    .line 556
    .line 557
    :try_start_6
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    const/4 v5, 0x0

    .line 562
    invoke-virtual {v0, v2, v5}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 563
    .line 564
    .line 565
    move-result-object v6

    .line 566
    if-eqz v6, :cond_18

    .line 567
    .line 568
    iget-object v5, v6, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 569
    .line 570
    if-eqz v5, :cond_18

    .line 571
    .line 572
    invoke-virtual {v6, v0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    if-eqz v0, :cond_17

    .line 577
    .line 578
    goto :goto_15

    .line 579
    :cond_17
    move-object v0, v7

    .line 580
    :goto_15
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    iput-object v0, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 585
    .line 586
    goto :goto_16

    .line 587
    :catchall_4
    move-exception v0

    .line 588
    :try_start_7
    new-instance v5, Ljava/lang/StringBuilder;

    .line 589
    .line 590
    invoke-direct {v5, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v5

    .line 600
    invoke-static {v8, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 601
    .line 602
    .line 603
    :cond_18
    :goto_16
    iget-object v0, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 604
    .line 605
    invoke-virtual {v4, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    :cond_19
    if-ltz v3, :cond_1a

    .line 609
    .line 610
    iput v3, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 611
    .line 612
    goto :goto_17

    .line 613
    :cond_1a
    const/4 v4, 0x0

    .line 614
    iput v4, v9, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 615
    .line 616
    :goto_17
    return v3

    .line 617
    :cond_1b
    const/16 v20, 0x0

    .line 618
    .line 619
    return v20

    .line 620
    :goto_18
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 621
    .line 622
    .line 623
    return v20
.end method
