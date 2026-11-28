.class public final Lcom/apple/android/music/foothill/impl/c;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public final a()I
    .locals 2

    .line 1
    new-instance p0, Lorg/bytedeco/javacpp/IntPointer;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-direct {p0, v1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lorg/bytedeco/javacpp/IntPointer;

    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v1, v0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FootHillPublic;->Companion:Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;

    .line 21
    .line 22
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/foothill/javanative/FootHillPublic$Companion;->FairPlayGetDeviceSupportInfo(Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, LH1/a;->n(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method
