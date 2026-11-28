.class public final LMh/r$c;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMh/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "LAh/b;",
        ">;",
        "Lzh/o<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x2e204f2d0e121106L


# instance fields
.field public final a:LMh/r$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMh/r$b<",
            "TT;*>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method public constructor <init>(LMh/r$b;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LMh/r$b<",
            "TT;*>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMh/r$c;->a:LMh/r$b;

    .line 5
    .line 6
    iput p2, p0, LMh/r$c;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LMh/r$c;->a:LMh/r$b;

    .line 2
    .line 3
    iget p0, p0, LMh/r$c;->b:I

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1}, LMh/r$b;->a(ILjava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LMh/r$c;->a:LMh/r$b;

    .line 2
    .line 3
    iget-object v1, v0, LMh/r$b;->a:Lzh/o;

    .line 4
    .line 5
    iget-object v2, v0, LMh/r$b;->d:[Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget p0, p0, LMh/r$c;->b:I

    .line 10
    .line 11
    aput-object p1, v2, p0

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    :try_start_0
    iget-object p1, v0, LMh/r$b;->b:LDh/g;

    .line 21
    .line 22
    invoke-interface {p1, v2}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v2, "The zipper returned a null value"

    .line 27
    .line 28
    invoke-static {p1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    iput-object p0, v0, LMh/r$b;->d:[Ljava/lang/Object;

    .line 32
    .line 33
    invoke-interface {v1, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-static {p1}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    iput-object p0, v0, LMh/r$b;->d:[Ljava/lang/Object;

    .line 42
    .line 43
    invoke-interface {v1, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method
