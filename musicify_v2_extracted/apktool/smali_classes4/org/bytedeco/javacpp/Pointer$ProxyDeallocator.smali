.class Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;
.super Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/Pointer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ProxyDeallocator"
.end annotation


# instance fields
.field buffer:Ljava/nio/Buffer;

.field pointer:Lorg/bytedeco/javacpp/Pointer;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;Ljava/nio/Buffer;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;-><init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer$Deallocator;)V

    .line 2
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 3
    iput-object p2, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->buffer:Ljava/nio/Buffer;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer;)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;-><init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer$Deallocator;)V

    .line 5
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 6
    iput-object p2, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    return-void
.end method


# virtual methods
.method public count()I
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->referenceCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, -0x1

    .line 11
    return p0
.end method

.method public deallocate()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->buffer:Ljava/nio/Buffer;

    .line 3
    .line 4
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public release()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->releaseReference()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public retain()V
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->retainReference()Lorg/bytedeco/javacpp/Pointer;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "[buffer="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->buffer:Ljava/nio/Buffer;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ",pointer="

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$ProxyDeallocator;->pointer:Lorg/bytedeco/javacpp/Pointer;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p0, "]"

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
