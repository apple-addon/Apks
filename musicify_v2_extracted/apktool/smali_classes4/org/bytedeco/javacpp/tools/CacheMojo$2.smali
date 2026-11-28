.class Lorg/bytedeco/javacpp/tools/CacheMojo$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lorg/bytedeco/javacpp/tools/ClassFilter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/bytedeco/javacpp/tools/CacheMojo;->execute()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field s:[B

.field final synthetic this$0:Lorg/bytedeco/javacpp/tools/CacheMojo;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/tools/CacheMojo;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/CacheMojo$2;->this$0:Lorg/bytedeco/javacpp/tools/CacheMojo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class p1, Lorg/bytedeco/javacpp/annotation/Properties;

    .line 7
    .line 8
    filled-new-array {p1}, [Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lorg/bytedeco/javacpp/tools/Generator;->signature([Ljava/lang/Class;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/CacheMojo$2;->s:[B

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public keep(Ljava/lang/String;[B)Z
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    move v0, p1

    .line 3
    :goto_0
    array-length v1, p2

    .line 4
    if-ge v0, v1, :cond_2

    .line 5
    .line 6
    move v1, p1

    .line 7
    :goto_1
    add-int v2, v0, v1

    .line 8
    .line 9
    array-length v3, p2

    .line 10
    if-ge v2, v3, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/CacheMojo$2;->s:[B

    .line 13
    .line 14
    array-length v4, v3

    .line 15
    if-ge v1, v4, :cond_1

    .line 16
    .line 17
    aget-byte v2, p2, v2

    .line 18
    .line 19
    aget-byte v3, v3, v1

    .line 20
    .line 21
    if-eq v2, v3, :cond_0

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_2
    return p1
.end method
