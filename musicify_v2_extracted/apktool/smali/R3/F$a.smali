.class public final LR3/F$a;
.super LZ3/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/F$a$a;
    }
.end annotation


# instance fields
.field public final b:LR3/I;

.field public final c:LZ3/l;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LR3/F$a$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LR3/I;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LZ3/x;-><init>(LR3/I;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/F$a;->b:LR3/I;

    .line 5
    .line 6
    new-instance p1, LZ3/l;

    .line 7
    .line 8
    invoke-direct {p1}, LZ3/l;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LR3/F$a;->c:LZ3/l;

    .line 12
    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    sget-object v0, LR3/F$a$a;->PASS_THROUGH:LR3/F$a$a;

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LR3/F$a;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(Lz3/m;IZ)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LR3/F$a;->h()LZ3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3}, LZ3/M;->a(Lz3/m;IZ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final b(ILC3/K;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LR3/F$a;->h()LZ3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, LZ3/M;->b(ILC3/K;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c(Lz3/m;IZ)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LR3/F$a;->h()LZ3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3}, LZ3/M;->c(Lz3/m;IZ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final d(LC3/K;II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LR3/F$a;->h()LZ3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3}, LZ3/M;->d(LC3/K;II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final e(JIIILZ3/M$a;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LR3/F$a;->h()LZ3/M;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-wide v1, p1

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-interface/range {v0 .. v6}, LZ3/M;->e(JIIILZ3/M$a;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LR3/F$a;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object p3, LR3/F$a$a;->DISCARD_AFTER_NEXT_SAMPLE_METADATA:LR3/F$a$a;

    .line 20
    .line 21
    if-ne p2, p3, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    iget-object p0, p0, LR3/F$a;->b:LR3/I;

    .line 25
    .line 26
    invoke-virtual {p0, p2}, LR3/I;->y(Z)V

    .line 27
    .line 28
    .line 29
    sget-object p0, LR3/F$a$a;->DISCARDING:LR3/F$a$a;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final h()LZ3/M;
    .locals 2

    .line 1
    iget-object v0, p0, LR3/F$a;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LR3/F$a$a;->DISCARDING:LR3/F$a$a;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LR3/F$a;->c:LZ3/l;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, LR3/F$a;->b:LR3/I;

    .line 15
    .line 16
    return-object p0
.end method
