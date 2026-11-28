.class public abstract Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public A:J

.field public final B:[Ljava/lang/String;

.field public final X:Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 5
    invoke-direct {p0, v1, v1, v1, v0}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;-><init>(ZZZ[Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(ZZZ[Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p4, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->B:[Ljava/lang/String;

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->X:Ljava/lang/Object;

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->native_init(ZZZ[Ljava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

    return-void
.end method

.method private final native native_init(ZZZ[Ljava/lang/String;)J
.end method

.method private final native native_release(J)V
.end method

.method private final native native_scan(JLjava/lang/String;Ljava/lang/Object;Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;)I
.end method

.method private final native native_scan_dir(JLjava/lang/String;ILjava/lang/Object;Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;)I
.end method


# virtual methods
.method public final B(Ljava/lang/String;ILׅ/nl1;Lׅ/am1;)I
    .locals 7

    .line 1
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v3, p1

    .line 5
    move v4, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->native_scan_dir(JLjava/lang/String;ILjava/lang/Object;Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public close()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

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
    invoke-direct {p0, v0, v1}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->native_release(J)V

    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final finalize()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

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
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->X:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p1
.end method

.method public В(Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->A:J

    .line 3
    .line 4
    move-object v5, p0

    .line 5
    move-object v0, p0

    .line 6
    move-object v3, p1

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/maxmpz/audioplayer/scanner/folder/DirScanner;->native_scan(JLjava/lang/String;Ljava/lang/Object;Lcom/maxmpz/audioplayer/scanner/DirScannerAPI$Callbacks;)I

    .line 8
    .line 9
    .line 10
    return-void
.end method
