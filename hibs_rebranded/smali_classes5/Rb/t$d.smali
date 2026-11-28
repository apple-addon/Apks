.class public LRb/t$d;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;

.field public r:I

.field public s:I

.field public t:LRb/t$j;

.field public u:I


# direct methods
.method public constructor <init>(LQb/l$a;IILRb/t$j;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/t$d;->q:LQb/l$a;

    .line 5
    .line 6
    iput p2, p0, LRb/t$d;->r:I

    .line 7
    .line 8
    iput p3, p0, LRb/t$d;->s:I

    .line 9
    .line 10
    iput-object p4, p0, LRb/t$d;->t:LRb/t$j;

    .line 11
    .line 12
    iput p5, p0, LRb/t$d;->u:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public d(LSb/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LRb/t$d;->r:I

    .line 6
    .line 7
    invoke-virtual {p1}, LSb/a;->e()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, LRb/t$d;->t:LRb/t$j;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, LRb/t$j;

    .line 18
    .line 19
    invoke-direct {v0}, LRb/t$j;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LRb/t$d;->t:LRb/t$j;

    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, LRb/t$d;->t:LRb/t$j;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LRb/t$j;->a(LSb/a;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, LRb/t$d;->u:I

    .line 34
    .line 35
    invoke-virtual {p1}, LSb/a;->e()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput p1, p0, LRb/t$d;->p:I

    .line 40
    .line 41
    return-void
.end method

.method public f(LSb/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRb/t$d;->q:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->b(LSb/a;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LRb/t$d;->r:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LRb/t$d;->s:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    return v0
.end method
