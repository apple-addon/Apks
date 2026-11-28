.class public final LKh/r;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/r$a;,
        LKh/r$b;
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
.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:LOh/b;


# direct methods
.method public constructor <init>(Lzh/i;LOh/b;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, 0xfa

    .line 7
    .line 8
    iput-wide v1, p0, LKh/r;->b:J

    .line 9
    .line 10
    iput-object v0, p0, LKh/r;->c:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iput-object p2, p0, LKh/r;->d:LOh/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v1, LSh/c;

    .line 2
    .line 3
    invoke-direct {v1, p1}, LSh/c;-><init>(Lzh/k;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LKh/r$a;

    .line 7
    .line 8
    iget-object v4, p0, LKh/r;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iget-object v5, p0, LKh/r;->d:LOh/b;

    .line 11
    .line 12
    iget-wide v2, p0, LKh/r;->b:J

    .line 13
    .line 14
    invoke-direct/range {v0 .. v5}, LKh/r$b;-><init>(LSh/c;JLjava/util/concurrent/TimeUnit;LOh/b;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 18
    .line 19
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
