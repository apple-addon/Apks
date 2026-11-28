.class public abstract LS3/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$d;


# instance fields
.field public final a:J

.field public final b:LF3/n;

.field public final c:I

.field public final d:Lz3/r;

.field public final e:I

.field public final f:Ljava/lang/Object;

.field public final g:J

.field public final h:J

.field public final i:LF3/A;


# direct methods
.method public constructor <init>(LF3/f;LF3/n;ILz3/r;ILjava/lang/Object;JJ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF3/A;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LF3/A;-><init>(LF3/f;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LS3/b;->i:LF3/A;

    .line 10
    .line 11
    iput-object p2, p0, LS3/b;->b:LF3/n;

    .line 12
    .line 13
    iput p3, p0, LS3/b;->c:I

    .line 14
    .line 15
    iput-object p4, p0, LS3/b;->d:Lz3/r;

    .line 16
    .line 17
    iput p5, p0, LS3/b;->e:I

    .line 18
    .line 19
    iput-object p6, p0, LS3/b;->f:Ljava/lang/Object;

    .line 20
    .line 21
    iput-wide p7, p0, LS3/b;->g:J

    .line 22
    .line 23
    iput-wide p9, p0, LS3/b;->h:J

    .line 24
    .line 25
    sget-object p1, LR3/q;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 28
    .line 29
    .line 30
    move-result-wide p1

    .line 31
    iput-wide p1, p0, LS3/b;->a:J

    .line 32
    .line 33
    return-void
.end method
