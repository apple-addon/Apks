.class public Lorg/bytedeco/javacpp/PointerScope;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;

.field static final scopeStack:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/util/Deque<",
            "Lorg/bytedeco/javacpp/PointerScope;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field extend:Z

.field forClasses:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;"
        }
    .end annotation
.end field

.field pointerStack:Ljava/util/Deque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Deque<",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/PointerScope;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    new-instance v0, Lorg/bytedeco/javacpp/PointerScope$1;

    .line 10
    .line 11
    invoke-direct {v0}, Lorg/bytedeco/javacpp/PointerScope$1;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lorg/bytedeco/javacpp/PointerScope;->scopeStack:Ljava/lang/ThreadLocal;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/PointerScope;-><init>([Ljava/lang/Class;)V

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/Class;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->forClasses:[Ljava/lang/Class;

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/PointerScope;->extend:Z

    .line 6
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Opening "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 8
    :cond_0
    iput-object p1, p0, Lorg/bytedeco/javacpp/PointerScope;->forClasses:[Ljava/lang/Class;

    .line 9
    sget-object p1, Lorg/bytedeco/javacpp/PointerScope;->scopeStack:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Deque;

    invoke-interface {p1, p0}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    return-void
.end method

.method public static getInnerScope()Lorg/bytedeco/javacpp/PointerScope;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->scopeStack:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Deque;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lorg/bytedeco/javacpp/PointerScope;

    .line 14
    .line 15
    return-object v0
.end method

.method public static getScopeIterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lorg/bytedeco/javacpp/PointerScope;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->scopeStack:Ljava/lang/ThreadLocal;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Deque;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method


# virtual methods
.method public attach(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerScope;
    .locals 4

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "Attaching "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, " to "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->forClasses:[Ljava/lang/Class;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    array-length v1, v0

    .line 39
    if-lez v1, :cond_3

    .line 40
    .line 41
    array-length v1, v0

    .line 42
    const/4 v2, 0x0

    .line 43
    :goto_0
    if-ge v2, v1, :cond_2

    .line 44
    .line 45
    aget-object v3, v0, v2

    .line 46
    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v3, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p1, " is not an instance of a class in forClasses: "

    .line 70
    .line 71
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Lorg/bytedeco/javacpp/PointerScope;->forClasses:[Ljava/lang/Class;

    .line 75
    .line 76
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_3
    :goto_1
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 92
    .line 93
    invoke-interface {v0, p1}, Ljava/util/Deque;->push(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->retainReference()Lorg/bytedeco/javacpp/Pointer;

    .line 97
    .line 98
    .line 99
    return-object p0
.end method

.method public close()V
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "Closing "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-boolean v0, p0, Lorg/bytedeco/javacpp/PointerScope;->extend:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/PointerScope;->extend:Z

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-lez v0, :cond_2

    .line 41
    .line 42
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lorg/bytedeco/javacpp/Pointer;

    .line 49
    .line 50
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->releaseReference()Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    :goto_1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->scopeStack:Ljava/lang/ThreadLocal;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/util/Deque;

    .line 61
    .line 62
    invoke-interface {v0, p0}, Ljava/util/Deque;->remove(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public deallocate()V
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "Deallocating "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    :goto_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Deque;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-lez v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lorg/bytedeco/javacpp/Pointer;

    .line 41
    .line 42
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public detach(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/PointerScope;
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "Detaching "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, " from "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/PointerScope;->pointerStack:Ljava/util/Deque;

    .line 35
    .line 36
    invoke-interface {v0, p1}, Ljava/util/Deque;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->releaseReference()Z

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public extend()Lorg/bytedeco/javacpp/PointerScope;
    .locals 3

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/PointerScope;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "Extending "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/PointerScope;->extend:Z

    .line 28
    .line 29
    return-object p0
.end method

.method public forClasses()[Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/PointerScope;->forClasses:[Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method
