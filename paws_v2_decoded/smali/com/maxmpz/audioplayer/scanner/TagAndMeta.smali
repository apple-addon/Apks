.class public Lcom/maxmpz/audioplayer/scanner/TagAndMeta;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;
.implements Ljava/lang/Cloneable;


# static fields
.field public static final HAS_AA:I = 0x4

.field public static final HAS_LYRICS:I = 0x8

.field public static final HAS_PROPERTIES:I = 0x2

.field public static final HAS_TAG:I = 0x1

.field public static final NOT_SCANNED:I


# instance fields
.field public A:I

.field public B:I

.field public X:Ljava/util/LinkedHashMap;

.field public album:Ljava/lang/String;

.field public albumArt:[B

.field public albumArtist:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public bitrate:I

.field public bitsPerSample:I

.field public channels:I

.field public codec:Ljava/lang/String;

.field public comment:Ljava/lang/String;

.field public composer:Ljava/lang/String;

.field public cueSheet:Ljava/lang/String;

.field public durationMS:I

.field public genre:Ljava/lang/String;

.field public hasVideo:Z

.field public lyrics:Ljava/lang/String;

.field public provider:Ljava/lang/String;

.field public sampleRate:I

.field public scanRes:I

.field public scannedFileType:I

.field public syncLyricsLines:[Ljava/lang/String;

.field public syncLyricsTimestamps:[I

.field public title:Ljava/lang/String;

.field public track:I

.field public wave:[F

.field public year:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public addExtraLong(Ljava/lang/String;J)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {v0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public addExtraString(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public clone()Lcom/maxmpz/audioplayer/scanner/TagAndMeta;
    .locals 2

    .line 2
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/LinkedHashMap;

    iput-object v1, v0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->clone()Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    move-result-object v0

    return-object v0
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->В()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public copyAndReset()Lcom/maxmpz/audioplayer/scanner/TagAndMeta;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->clone()Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    const/4 v1, -0x1

    .line 6
    iput v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->reset()V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Ljava/lang/AssertionError;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    throw v1
.end method

.method public debugGetAAFD()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    return v0
.end method

.method public detachAAFD()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    iput v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 5
    .line 6
    return v0
.end method

.method public detectedLyrics()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final finalize()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->close()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getAABitmapAndClean(Lׅ/vg;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    :try_start_0
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lׅ/s21;->s(ILׅ/vg;)Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-static {v0, p1}, Lׅ/wg;->X([BLׅ/vg;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->В()V

    .line 23
    .line 24
    .line 25
    return-object p1

    .line 26
    :goto_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->В()V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public getAAOpts([I)Landroid/graphics/BitmapFactory$Options;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    array-length v5, v0

    .line 11
    if-lez v5, :cond_0

    .line 12
    .line 13
    sget-object v5, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    new-instance v5, Landroid/graphics/BitmapFactory$Options;

    .line 16
    .line 17
    invoke-direct {v5}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-boolean v2, v5, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 21
    .line 22
    iput v3, v5, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 23
    .line 24
    iput v3, v5, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 25
    .line 26
    iput-object v4, v5, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 27
    .line 28
    :try_start_0
    array-length v2, v0

    .line 29
    invoke-static {v0, v3, v2, v5}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    const-string v2, "BitmapUtils"

    .line 35
    .line 36
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    :goto_0
    if-eqz p1, :cond_1

    .line 40
    .line 41
    array-length v0, p1

    .line 42
    if-lez v0, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 45
    .line 46
    array-length v0, v0

    .line 47
    aput v0, p1, v3

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_0
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 51
    .line 52
    if-lez v0, :cond_2

    .line 53
    .line 54
    new-instance v5, Landroid/graphics/BitmapFactory$Options;

    .line 55
    .line 56
    invoke-direct {v5}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v6, Ljava/io/FileDescriptor;

    .line 60
    .line 61
    invoke-direct {v6}, Ljava/io/FileDescriptor;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-static {v6, v0}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 65
    .line 66
    .line 67
    iput-boolean v2, v5, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 68
    .line 69
    iput v3, v5, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 70
    .line 71
    iput v3, v5, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 72
    .line 73
    iput-object v4, v5, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v0, -0x1

    .line 76
    :try_start_1
    invoke-static {v6, v4, v5}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 77
    .line 78
    .line 79
    :goto_1
    invoke-static {v6, v0}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :catchall_1
    move-exception v2

    .line 84
    :try_start_2
    const-string v4, "BitmapUtilsFD"

    .line 85
    .line 86
    invoke-static {v4, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :goto_2
    if-eqz p1, :cond_1

    .line 91
    .line 92
    array-length v0, p1

    .line 93
    if-lez v0, :cond_1

    .line 94
    .line 95
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->A:I

    .line 96
    .line 97
    aput v0, p1, v3

    .line 98
    .line 99
    :cond_1
    :goto_3
    return-object v5

    .line 100
    :catchall_2
    move-exception p1

    .line 101
    invoke-static {v6, v0}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_set_fd(Ljava/io/FileDescriptor;I)Z

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_2
    return-object v4
.end method

.method public getAASize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->A:I

    .line 2
    .line 3
    return v0
.end method

.method public getDisc()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 2
    .line 3
    div-int/lit16 v0, v0, 0x3e8

    .line 4
    .line 5
    return v0
.end method

.method public getExtras()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNormalizedYear()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I

    .line 2
    .line 3
    const/16 v1, 0x63

    .line 4
    .line 5
    if-le v0, v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/16 v1, 0x14

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    add-int/lit16 v0, v0, 0x76c

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    if-lez v0, :cond_2

    .line 16
    .line 17
    add-int/lit16 v0, v0, 0x7d0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_2
    const/16 v0, 0x2710

    .line 21
    .line 22
    return v0
.end method

.method public getTrack()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 2
    .line 3
    rem-int/lit16 v0, v0, 0x3e8

    .line 4
    .line 5
    return v0
.end method

.method public getUnsyncLyrics()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    if-lez v1, :cond_1

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    array-length v2, v0

    .line 14
    if-lez v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    aget-object v2, v0, v2

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    :goto_0
    array-length v3, v0

    .line 24
    if-ge v2, v3, :cond_0

    .line 25
    .line 26
    const-string v3, "\n"

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    aget-object v3, v0, v2

    .line 32
    .line 33
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0

    .line 44
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 45
    .line 46
    return-object v0
.end method

.method public hasAA()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    if-gtz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 16
    return v0
.end method

.method public hasLyrics()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    array-length v0, v0

    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 20
    return v0
.end method

.method public reset()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    iput v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->cueSheet:Ljava/lang/String;

    .line 25
    .line 26
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I

    .line 27
    .line 28
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 29
    .line 30
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 31
    .line 32
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 33
    .line 34
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 35
    .line 36
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 37
    .line 38
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->channels:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->В()V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasVideo:Z

    .line 46
    .line 47
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->provider:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->wave:[F

    .line 50
    .line 51
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsTimestamps:[I

    .line 52
    .line 53
    iput-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 54
    .line 55
    iget-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public setAlbumArt(I[BI)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 4
    .line 5
    iput p3, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->A:I

    .line 6
    .line 7
    return-void
.end method

.method public setAudioProperties(IIIIIZLjava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 2
    .line 3
    iput p2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 4
    .line 5
    iput p3, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 6
    .line 7
    iput p4, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->channels:I

    .line 8
    .line 9
    iput p5, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 10
    .line 11
    iput-boolean p6, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasVideo:Z

    .line 12
    .line 13
    iput-object p7, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->codec:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public setTags(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II[I[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->album:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p9, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->cueSheet:Ljava/lang/String;

    .line 18
    .line 19
    iput p10, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 20
    .line 21
    iput p11, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I

    .line 22
    .line 23
    iput-object p12, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsTimestamps:[I

    .line 24
    .line 25
    iput-object p13, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->syncLyricsLines:[Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " scanRes=0x"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scanRes:I

    .line 19
    .line 20
    const-string v2, " scannedFileType="

    .line 21
    .line 22
    invoke-static {v1, v2, v0}, Lׅ/cz0;->р(ILjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 23
    .line 24
    .line 25
    iget v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->scannedFileType:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " title="

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->title:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, " artist="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->artist:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, " albumArtist="

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArtist:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, " genre="

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, " durationMS="

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->durationMS:I

    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, " bitrate="

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitrate:I

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, " sampleRate="

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->sampleRate:I

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, " bitsPerSample="

    .line 101
    .line 102
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->bitsPerSample:I

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, " channels="

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->channels:I

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v2, " year="

    .line 121
    .line 122
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->year:I

    .line 126
    .line 127
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v2, " track="

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget v2, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->track:I

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->genre:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v1, " composer="

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->composer:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v1, " comment="

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->comment:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v1, " lyrics="

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->lyrics:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v1, " cueSheet="

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->cueSheet:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v1, " albumArt="

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v1, " albumArtFD="

    .line 199
    .line 200
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 204
    .line 205
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v1, " albumArtSize="

    .line 209
    .line 210
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->A:I

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string v1, " hasVideo="

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->hasVideo:Z

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v1, " extras="

    .line 229
    .line 230
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    iget-object v1, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->X:Ljava/util/LinkedHashMap;

    .line 234
    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    return-object v0
.end method

.method public final В()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_close_fd(I)I

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->B:I

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->A:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/TagAndMeta;->albumArt:[B

    .line 16
    .line 17
    return-void
.end method
