.class public final LKh/u;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/u$b;,
        LKh/u$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:LOh/f;


# direct methods
.method public constructor <init>(Lzh/i;LOh/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKh/u;->b:LOh/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/u$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LKh/u$a;-><init>(Lzh/k;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LKh/u$b;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, LKh/u$b;-><init>(LKh/u;LKh/u$a;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LKh/u;->b:LOh/f;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lzh/l;->c(Ljava/lang/Runnable;)LAh/b;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {v0, p0}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method
