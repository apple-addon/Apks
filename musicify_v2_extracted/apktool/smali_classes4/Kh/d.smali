.class public final LKh/d;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/d$a;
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
.method public constructor <init>(LKh/n;LOh/b;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, 0xa

    .line 7
    .line 8
    iput-wide v1, p0, LKh/d;->b:J

    .line 9
    .line 10
    iput-object v0, p0, LKh/d;->c:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iput-object p2, p0, LKh/d;->d:LOh/b;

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
    iget-object p1, p0, LKh/d;->d:LOh/b;

    .line 7
    .line 8
    invoke-virtual {p1}, LOh/b;->b()Lzh/l$b;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    new-instance v0, LKh/d$a;

    .line 13
    .line 14
    iget-object v4, p0, LKh/d;->c:Ljava/util/concurrent/TimeUnit;

    .line 15
    .line 16
    iget-wide v2, p0, LKh/d;->b:J

    .line 17
    .line 18
    invoke-direct/range {v0 .. v5}, LKh/d$a;-><init>(Lzh/k;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 22
    .line 23
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
