.class public Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;
.super Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/Pointer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "NativeDeallocator"
.end annotation


# instance fields
.field private deallocatorAddress:J

.field private ownerAddress:J


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;JJ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;-><init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer$Deallocator;)V

    .line 3
    .line 4
    .line 5
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 6
    .line 7
    iput-wide p2, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->ownerAddress:J

    .line 8
    .line 9
    iput-wide p4, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocatorAddress:J

    .line 10
    .line 11
    return-void
.end method

.method private native deallocate(JJ)V
.end method


# virtual methods
.method public deallocate()V
    .locals 7

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->ownerAddress:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    iget-wide v4, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocatorAddress:J

    cmp-long v6, v4, v2

    if-eqz v6, :cond_0

    .line 2
    invoke-direct {p0, v0, v1, v4, v5}, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocate(JJ)V

    .line 3
    iput-wide v2, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocatorAddress:J

    iput-wide v2, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->ownerAddress:J

    :cond_0
    return-void
.end method

.method public deallocatorAddress()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocatorAddress:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public ownerAddress()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->ownerAddress:J

    .line 2
    .line 3
    return-wide v0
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
    const-string v1, "[ownerAddress=0x"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->ownerAddress:J

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ",deallocatorAddress=0x"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-wide v1, p0, Lorg/bytedeco/javacpp/Pointer$NativeDeallocator;->deallocatorAddress:J

    .line 37
    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p0, "]"

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method
