.class public LRb/r$f;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public p:I

.field public q:Ljava/lang/String;

.field public r:LRb/r$e;

.field public s:I

.field public t:LQb/l$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;LRb/r$e;ILQb/l$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/r$f;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LRb/r$f;->r:LRb/r$e;

    .line 7
    .line 8
    iput p3, p0, LRb/r$f;->s:I

    .line 9
    .line 10
    iput-object p4, p0, LRb/r$f;->t:LQb/l$a;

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
    iget-object v0, p0, LRb/r$f;->t:LQb/l$a;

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
    iput p1, p0, LRb/r$f;->p:I

    .line 11
    .line 12
    return-void
.end method

.method public f(LSb/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRb/r$f;->q:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRb/r$f;->q:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LRb/r$f;->r:LRb/r$e;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LRb/r$e;->b(LSb/a;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, LRb/r$f;->s:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0x2c

    .line 2
    .line 3
    return v0
.end method
