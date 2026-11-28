.class public final LKh/c;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/c$a;,
        LKh/c$b;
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
.method public constructor <init>(Lzh/i;JLjava/util/concurrent/TimeUnit;LOh/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LKh/c;->b:J

    .line 5
    .line 6
    iput-object p4, p0, LKh/c;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, LKh/c;->d:LOh/b;

    .line 9
    .line 10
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
    new-instance v0, LKh/c$b;

    .line 2
    .line 3
    new-instance v1, LSh/c;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LSh/c;-><init>(Lzh/k;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LKh/c;->d:LOh/b;

    .line 9
    .line 10
    invoke-virtual {p1}, LOh/b;->b()Lzh/l$b;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget-wide v2, p0, LKh/c;->b:J

    .line 15
    .line 16
    iget-object v4, p0, LKh/c;->c:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-direct/range {v0 .. v5}, LKh/c$b;-><init>(LSh/c;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V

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
