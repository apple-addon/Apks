.class public final LKh/z$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/k<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LKh/z$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKh/z$a<",
            "TT;TR;>;"
        }
    .end annotation
.end field

.field public final b:LTh/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile c:Z

.field public d:Ljava/lang/Throwable;

.field public final e:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAh/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKh/z$a;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKh/z$a<",
            "TT;TR;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LKh/z$b;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    iput-object p1, p0, LKh/z$b;->a:LKh/z$a;

    .line 12
    .line 13
    new-instance p1, LTh/i;

    .line 14
    .line 15
    invoke-direct {p1, p2}, LTh/i;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LKh/z$b;->b:LTh/i;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LKh/z$b;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {p0, p1}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LKh/z$b;->c:Z

    .line 3
    .line 4
    iget-object p0, p0, LKh/z$b;->a:LKh/z$a;

    .line 5
    .line 6
    invoke-virtual {p0}, LKh/z$a;->b()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKh/z$b;->b:LTh/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LTh/i;->offer(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/z$b;->a:LKh/z$a;

    .line 7
    .line 8
    invoke-virtual {p0}, LKh/z$a;->b()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LKh/z$b;->d:Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, LKh/z$b;->c:Z

    .line 5
    .line 6
    iget-object p0, p0, LKh/z$b;->a:LKh/z$a;

    .line 7
    .line 8
    invoke-virtual {p0}, LKh/z$a;->b()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
