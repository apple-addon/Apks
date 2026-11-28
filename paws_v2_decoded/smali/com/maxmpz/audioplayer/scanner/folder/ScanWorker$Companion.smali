.class public final Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final synthetic B(I)J
    .locals 2

    .line 1
    sget-object v0, Lׅ/am1;->C:Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->native_fdopendir(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method private final native native_closedir(J)V
.end method

.method private final native native_fdopendir(I)J
.end method

.method private final native native_readdir(JLcom/maxmpz/audioplayer/scanner/folder/Dirent;)I
.end method

.method public static final synthetic А(JLcom/maxmpz/audioplayer/scanner/folder/Dirent;)I
    .locals 1

    .line 1
    sget-object v0, Lׅ/am1;->C:Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->native_readdir(JLcom/maxmpz/audioplayer/scanner/folder/Dirent;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final synthetic В(J)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/am1;->C:Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/maxmpz/audioplayer/scanner/folder/ScanWorker$Companion;->native_closedir(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
