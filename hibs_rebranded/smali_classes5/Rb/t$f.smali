.class public LRb/t$f;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;

.field public r:I

.field public s:I

.field public t:LQb/l$a;


# direct methods
.method public constructor <init>(LQb/l$a;IILQb/l$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/t$f;->q:LQb/l$a;

    .line 5
    .line 6
    iput p2, p0, LRb/t$f;->r:I

    .line 7
    .line 8
    iput p3, p0, LRb/t$f;->s:I

    .line 9
    .line 10
    iput-object p4, p0, LRb/t$f;->t:LQb/l$a;

    .line 11
    .line 12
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
    iget-object v0, p0, LRb/t$f;->t:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->a(LSb/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LSb/a;->e()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LRb/t$f;->p:I

    .line 11
    .line 12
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
    iget-object v0, p0, LRb/t$f;->q:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->b(LSb/a;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LRb/t$f;->r:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LRb/t$f;->s:I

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
    const/16 v0, 0x1b

    .line 2
    .line 3
    return v0
.end method
