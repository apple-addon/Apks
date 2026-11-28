.class public LRb/u$b;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public p:I

.field public q:Ljava/lang/String;

.field public r:I

.field public s:LSb/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;ILSb/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/u$b;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, LRb/u$b;->r:I

    .line 7
    .line 8
    iput-object p3, p0, LRb/u$b;->s:LSb/e;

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
    invoke-virtual {p1}, LSb/a;->e()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LRb/u$b;->s:LSb/e;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LRb/u$c;

    .line 15
    .line 16
    invoke-direct {v0}, LRb/u$c;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LRb/u$b;->s:LSb/e;

    .line 20
    .line 21
    :cond_0
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 22
    .line 23
    iget-object v0, p0, LRb/u$b;->s:LSb/e;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LSb/e;->a(LSb/a;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, LRb/u$b;->p:I

    .line 33
    .line 34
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
    iget-object v0, p0, LRb/u$b;->q:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRb/u$b;->q:Ljava/lang/String;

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
    iget v0, p0, LRb/u$b;->r:I

    .line 15
    .line 16
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0x15

    .line 2
    .line 3
    return v0
.end method
