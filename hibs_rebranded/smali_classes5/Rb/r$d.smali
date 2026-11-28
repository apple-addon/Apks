.class public LRb/r$d;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;

.field public r:LRb/r$k;

.field public s:LRb/r$j;

.field public t:LRb/r$m;

.field public u:S

.field public v:I


# direct methods
.method public constructor <init>(LQb/l$a;LRb/r$k;LRb/r$j;LRb/r$m;SI)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/r$d;->q:LQb/l$a;

    .line 5
    .line 6
    iput-object p2, p0, LRb/r$d;->r:LRb/r$k;

    .line 7
    .line 8
    iput-object p3, p0, LRb/r$d;->s:LRb/r$j;

    .line 9
    .line 10
    iput-object p4, p0, LRb/r$d;->t:LRb/r$m;

    .line 11
    .line 12
    iput-short p5, p0, LRb/r$d;->u:S

    .line 13
    .line 14
    iput p6, p0, LRb/r$d;->v:I

    .line 15
    .line 16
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
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LRb/r$d;->s:LRb/r$j;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LRb/r$j;

    .line 12
    .line 13
    invoke-direct {v0}, LRb/r$j;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LRb/r$d;->s:LRb/r$j;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LRb/r$d;->s:LRb/r$j;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LRb/r$j;->a(LSb/a;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, p0, LRb/r$d;->t:LRb/r$m;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LRb/r$m;->a(LSb/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, LSb/a;->e()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, LRb/r$d;->v:I

    .line 33
    .line 34
    invoke-virtual {p1}, LSb/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p0, LRb/r$d;->p:I

    .line 39
    .line 40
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
    iget-object v0, p0, LRb/r$d;->q:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->b(LSb/a;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRb/r$d;->r:LRb/r$k;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LRb/r$k;->b(LSb/a;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LRb/r$d;->t:LRb/r$m;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LRb/r$m;->b(LSb/a;)V

    .line 14
    .line 15
    .line 16
    iget-short v0, p0, LRb/r$d;->u:S

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, LRb/r$d;->v:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 24
    .line 25
    .line 26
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
