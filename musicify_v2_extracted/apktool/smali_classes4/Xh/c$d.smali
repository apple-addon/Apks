.class public final LXh/c$d;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements LXh/c$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LXh/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Ljava/lang/Object;",
        ">;",
        "LXh/c$b<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0xf5f291fe2c1030bL


# instance fields
.field public final a:I

.field public b:I

.field public volatile c:LXh/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LXh/c$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:LXh/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LXh/c$a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public volatile e:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, LXh/c$d;->a:I

    .line 6
    .line 7
    new-instance v0, LXh/c$a;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, LXh/c$a;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LXh/c$d;->d:LXh/c$a;

    .line 14
    .line 15
    iput-object v0, p0, LXh/c$d;->c:LXh/c$a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LXh/c$c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXh/c$c<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p1, LXh/c$c;->a:Lzh/k;

    .line 9
    .line 10
    iget-object v1, p1, LXh/c$c;->c:Ljava/io/Serializable;

    .line 11
    .line 12
    check-cast v1, LXh/c$a;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, LXh/c$d;->c:LXh/c$a;

    .line 18
    .line 19
    :cond_1
    move v3, v2

    .line 20
    :cond_2
    :goto_0
    iget-boolean v4, p1, LXh/c$c;->d:Z

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v4, :cond_3

    .line 24
    .line 25
    iput-object v5, p1, LXh/c$c;->c:Ljava/io/Serializable;

    .line 26
    .line 27
    return-void

    .line 28
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, LXh/c$a;

    .line 33
    .line 34
    if-nez v4, :cond_5

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_4

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_4
    iput-object v1, p1, LXh/c$c;->c:Ljava/io/Serializable;

    .line 44
    .line 45
    neg-int v3, v3

    .line 46
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    :goto_1
    return-void

    .line 53
    :cond_5
    iget-object v1, v4, LXh/c$a;->a:Ljava/lang/Object;

    .line 54
    .line 55
    iget-boolean v6, p0, LXh/c$d;->e:Z

    .line 56
    .line 57
    if-eqz v6, :cond_7

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    if-nez v6, :cond_7

    .line 64
    .line 65
    sget-object p0, LRh/g;->COMPLETE:LRh/g;

    .line 66
    .line 67
    if-ne v1, p0, :cond_6

    .line 68
    .line 69
    invoke-interface {v0}, Lzh/k;->b()V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_6
    check-cast v1, LRh/g$b;

    .line 74
    .line 75
    iget-object p0, v1, LRh/g$b;->a:Ljava/lang/Throwable;

    .line 76
    .line 77
    invoke-interface {v0, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :goto_2
    iput-object v5, p1, LXh/c$c;->c:Ljava/io/Serializable;

    .line 81
    .line 82
    iput-boolean v2, p1, LXh/c$c;->d:Z

    .line 83
    .line 84
    return-void

    .line 85
    :cond_7
    invoke-interface {v0, v1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v1, v4

    .line 89
    goto :goto_0
.end method

.method public final add(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LXh/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LXh/c$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LXh/c$d;->d:LXh/c$a;

    .line 7
    .line 8
    iput-object v0, p0, LXh/c$d;->d:LXh/c$a;

    .line 9
    .line 10
    iget v1, p0, LXh/c$d;->b:I

    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iput v1, p0, LXh/c$d;->b:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget p1, p0, LXh/c$d;->b:I

    .line 20
    .line 21
    iget v0, p0, LXh/c$d;->a:I

    .line 22
    .line 23
    if-le p1, v0, :cond_0

    .line 24
    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 26
    .line 27
    iput p1, p0, LXh/c$d;->b:I

    .line 28
    .line 29
    iget-object p1, p0, LXh/c$d;->c:LXh/c$a;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, LXh/c$a;

    .line 36
    .line 37
    iput-object p1, p0, LXh/c$d;->c:LXh/c$a;

    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final b(Ljava/io/Serializable;)V
    .locals 3

    .line 1
    new-instance v0, LXh/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LXh/c$a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LXh/c$d;->d:LXh/c$a;

    .line 7
    .line 8
    iput-object v0, p0, LXh/c$d;->d:LXh/c$a;

    .line 9
    .line 10
    iget v1, p0, LXh/c$d;->b:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    add-int/2addr v1, v2

    .line 14
    iput v1, p0, LXh/c$d;->b:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, LXh/c$d;->c:LXh/c$a;

    .line 20
    .line 21
    iget-object v0, p1, LXh/c$a;->a:Ljava/lang/Object;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance v0, LXh/c$a;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, LXh/c$a;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LXh/c$d;->c:LXh/c$a;

    .line 39
    .line 40
    :cond_0
    iput-boolean v2, p0, LXh/c$d;->e:Z

    .line 41
    .line 42
    return-void
.end method
