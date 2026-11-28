.class public final Lcom/apple/android/music/foothill/impl/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lg7/d;

.field public final b:Lee/j;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lg7/d;Lee/j;)V
    .locals 0

    .line 1
    const-string p1, "connector"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "fpdiConnector"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/foothill/impl/b;->a:Lg7/d;

    .line 15
    .line 16
    iput-object p3, p0, Lcom/apple/android/music/foothill/impl/b;->b:Lee/j;

    .line 17
    .line 18
    const-class p1, Lcom/apple/android/music/foothill/impl/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[B)[B
    .locals 6

    .line 1
    const-string p0, "session"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v4, Lorg/bytedeco/javacpp/BytePointer;

    .line 7
    .line 8
    invoke-direct {v4}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v5, Lorg/bytedeco/javacpp/IntPointer;

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    filled-new-array {p0}, [I

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v5, p0}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 22
    .line 23
    array-length v3, p2

    .line 24
    move-object v1, p1

    .line 25
    move-object v2, p2

    .line 26
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDISign(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    invoke-static {p0}, LH1/a;->n(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    int-to-long p0, p0

    .line 38
    invoke-static {v4, p0, p1}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, v4}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIDataDestroy(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 43
    .line 44
    .line 45
    return-object p0
.end method
