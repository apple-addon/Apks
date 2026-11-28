.class public final Lcom/apple/android/music/foothill/impl/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/Integer;


# virtual methods
.method public final a(J)LS8/a;
    .locals 7

    .line 1
    new-instance v3, Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    invoke-direct {v3}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v4, Lorg/bytedeco/javacpp/IntPointer;

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    filled-new-array {p0}, [I

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {v4, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 14
    .line 15
    .line 16
    new-instance v5, Lorg/bytedeco/javacpp/BytePointer;

    .line 17
    .line 18
    invoke-direct {v5}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, Lorg/bytedeco/javacpp/IntPointer;

    .line 22
    .line 23
    filled-new-array {p0}, [I

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v6, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 31
    .line 32
    move-wide v1, p1

    .line 33
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIOTPRequest(JLorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, LH1/a;->n(I)V

    .line 38
    .line 39
    .line 40
    new-instance p0, LS8/a;

    .line 41
    .line 42
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    int-to-long p1, p1

    .line 47
    invoke-static {v3, p1, p2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v6}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    int-to-long v1, p2

    .line 56
    invoke-static {v5, v1, v2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-direct {p0, p1, p2}, LS8/a;-><init>([B[B)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v5}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 67
    .line 68
    .line 69
    return-object p0
.end method

.method public final b([B[B)V
    .locals 6

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/a;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 10
    .line 11
    array-length v3, p1

    .line 12
    array-length v5, p2

    .line 13
    move-object v2, p1

    .line 14
    move-object v4, p2

    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIProvisioningEnd(I[BI[BI)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {p0}, LH1/a;->n(I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object p0, LR8/a;->SessionInvalid:LR8/a;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {p0, p1}, LH1/a;->m(LR8/a;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public final c(J)V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIProvisioningErase(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, LH1/a;->n(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/foothill/impl/a;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIProvisioningSessionDestroy(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, LH1/a;->n(I)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/foothill/impl/a;->a:Ljava/lang/Integer;

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final e(J[B)[B
    .locals 8

    .line 1
    new-instance v5, Lorg/bytedeco/javacpp/BytePointer;

    .line 2
    .line 3
    invoke-direct {v5}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v6, Lorg/bytedeco/javacpp/IntPointer;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    filled-new-array {v0}, [I

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v6, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 14
    .line 15
    .line 16
    new-instance v7, Lorg/bytedeco/javacpp/IntPointer;

    .line 17
    .line 18
    filled-new-array {v0}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v7, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 26
    .line 27
    array-length v4, p3

    .line 28
    move-wide v1, p1

    .line 29
    move-object v3, p3

    .line 30
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIProvisioningStart(J[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p1}, LH1/a;->n(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/foothill/impl/a;->a:Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {v6}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    int-to-long p0, p0

    .line 52
    invoke-static {v5, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {v0, v5}, Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;->ADIStorageDispose(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 57
    .line 58
    .line 59
    return-object p0
.end method
