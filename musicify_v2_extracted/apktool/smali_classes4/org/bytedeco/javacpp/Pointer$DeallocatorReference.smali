.class Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;
.super Ljava/lang/ref/PhantomReference;
.source "MusicApp"

# interfaces
.implements Lorg/bytedeco/javacpp/Pointer$Deallocator;
.implements Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/Pointer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DeallocatorReference"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/PhantomReference<",
        "Lorg/bytedeco/javacpp/Pointer;",
        ">;",
        "Lorg/bytedeco/javacpp/Pointer$Deallocator;",
        "Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;"
    }
.end annotation


# static fields
.field static volatile head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

.field static volatile totalBytes:J

.field static volatile totalCount:J


# instance fields
.field bytes:J

.field count:Ljava/util/concurrent/atomic/AtomicInteger;

.field deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

.field volatile next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

.field volatile prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;Lorg/bytedeco/javacpp/Pointer$Deallocator;)V
    .locals 4

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$000()Ljava/lang/ref/ReferenceQueue;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1, v0}, Ljava/lang/ref/PhantomReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 6
    .line 7
    .line 8
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 9
    .line 10
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 11
    .line 12
    iput-object p2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 13
    .line 14
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    cmp-long p2, v0, v2

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$000()Ljava/lang/ref/ReferenceQueue;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-wide v0, p1, Lorg/bytedeco/javacpp/Pointer;->capacity:J

    .line 29
    .line 30
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->sizeof()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    int-to-long p1, p1

    .line 35
    mul-long v2, v0, p1

    .line 36
    .line 37
    :cond_0
    iput-wide v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    .line 38
    .line 39
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->count:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final add()V
    .locals 5

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sput-object p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 10
    .line 11
    iput-object v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 12
    .line 13
    iput-object v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iput-object v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 19
    .line 20
    sget-object v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 21
    .line 22
    iput-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 23
    .line 24
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 25
    .line 26
    sput-object p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 27
    .line 28
    iput-object p0, v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 29
    .line 30
    :goto_0
    sget-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 31
    .line 32
    iget-wide v3, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    .line 33
    .line 34
    add-long/2addr v1, v3

    .line 35
    sput-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 36
    .line 37
    sget-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalCount:J

    .line 38
    .line 39
    const-wide/16 v3, 0x1

    .line 40
    .line 41
    add-long/2addr v1, v3

    .line 42
    sput-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalCount:J

    .line 43
    .line 44
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p0
.end method

.method public clear()V
    .locals 3

    .line 1
    invoke-super {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$100()Lorg/bytedeco/javacpp/tools/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$100()Lorg/bytedeco/javacpp/tools/Logger;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "Collecting "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocate()V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public count()I
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->count:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, -0x1

    .line 13
    return p0
.end method

.method public deallocate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/bytedeco/javacpp/Pointer$Deallocator;->deallocate()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public release()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->count:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_1

    .line 12
    .line 13
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$100()Lorg/bytedeco/javacpp/tools/Logger;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lorg/bytedeco/javacpp/Pointer;->access$100()Lorg/bytedeco/javacpp/tools/Logger;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v2, "Releasing "

    .line 30
    .line 31
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocate()V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public final remove()V
    .locals 5

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 6
    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const-class v0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 18
    .line 19
    sput-object v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->head:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 25
    .line 26
    iget-object v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 27
    .line 28
    iput-object v2, v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 29
    .line 30
    :goto_0
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 35
    .line 36
    iget-object v2, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 37
    .line 38
    iput-object v2, v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 39
    .line 40
    :cond_2
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->next:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 41
    .line 42
    iput-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->prev:Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;

    .line 43
    .line 44
    sget-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 45
    .line 46
    iget-wide v3, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->bytes:J

    .line 47
    .line 48
    sub-long/2addr v1, v3

    .line 49
    sput-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalBytes:J

    .line 50
    .line 51
    sget-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalCount:J

    .line 52
    .line 53
    const-wide/16 v3, 0x1

    .line 54
    .line 55
    sub-long/2addr v1, v3

    .line 56
    sput-wide v1, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->totalCount:J

    .line 57
    .line 58
    monitor-exit v0

    .line 59
    return-void

    .line 60
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p0
.end method

.method public retain()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->count:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 8
    .line 9
    .line 10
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
    const-string v1, "[deallocator="

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->deallocator:Lorg/bytedeco/javacpp/Pointer$Deallocator;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ",count="

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lorg/bytedeco/javacpp/Pointer$DeallocatorReference;->count:Ljava/util/concurrent/atomic/AtomicInteger;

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
