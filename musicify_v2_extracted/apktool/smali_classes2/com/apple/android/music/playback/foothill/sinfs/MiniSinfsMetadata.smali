.class public final Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0086\u0008\u0018\u00002\u00020\u0001B%\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\'\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;",
        "",
        "version",
        "",
        "size",
        "fetchUrl",
        "",
        "<init>",
        "(IILjava/lang/String;)V",
        "getVersion",
        "()I",
        "getSize",
        "getFetchUrl",
        "()Ljava/lang/String;",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "toString",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final fetchUrl:Ljava/lang/String;

.field private final size:I

.field private final version:I


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;-><init>(IILjava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(IILjava/lang/String;)V
    .locals 1

    const-string v0, "fetchUrl"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    iput p2, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    iput-object p3, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, -0x1

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    const/4 p2, 0x0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 3
    new-instance p3, Ljava/lang/String;

    invoke-direct {p3}, Ljava/lang/String;-><init>()V

    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;-><init>(IILjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;IILjava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->copy(IILjava/lang/String;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 2
    .line 3
    return p0
.end method

.method public final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(IILjava/lang/String;)Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;
    .locals 0

    .line 1
    const-string p0, "fetchUrl"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;-><init>(IILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 21
    .line 22
    iget v3, p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    return v0
.end method

.method public final getFetchUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 2
    .line 3
    return p0
.end method

.method public final getVersion()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->version:I

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->size:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;->fetchUrl:Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "MiniSinfsMetadata(version="

    .line 8
    .line 9
    const-string v3, ", size="

    .line 10
    .line 11
    const-string v4, ", fetchUrl="

    .line 12
    .line 13
    invoke-static {v2, v0, v3, v1, v4}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, ")"

    .line 18
    .line 19
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
