.class public LRb/r$h;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;

.field public r:S

.field public s:LSb/e;


# direct methods
.method public constructor <init>(LQb/l$a;SLSb/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/r$h;->q:LQb/l$a;

    .line 5
    .line 6
    iput-short p2, p0, LRb/r$h;->r:S

    .line 7
    .line 8
    iput-object p3, p0, LRb/r$h;->s:LSb/e;

    .line 9
    .line 10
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
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LSb/a;->f()I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRb/r$h;->s:LSb/e;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LSb/e;->a(LSb/a;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, LSb/a;->e()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, LRb/r$h;->p:I

    .line 20
    .line 21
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
    iget-object v0, p0, LRb/r$h;->q:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->b(LSb/a;)V

    .line 4
    .line 5
    .line 6
    iget-short v0, p0, LRb/r$h;->r:S

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    return v0
.end method
