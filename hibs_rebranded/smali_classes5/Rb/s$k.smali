.class public LRb/s$k;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "k"
.end annotation


# instance fields
.field public p:I

.field public q:Ljava/lang/String;

.field public r:I

.field public s:I

.field public t:LRb/s$e;

.field public u:LSb/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;IILRb/s$e;LSb/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/s$k;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, LRb/s$k;->r:I

    .line 7
    .line 8
    iput p3, p0, LRb/s$k;->s:I

    .line 9
    .line 10
    iput-object p4, p0, LRb/s$k;->t:LRb/s$e;

    .line 11
    .line 12
    iput-object p5, p0, LRb/s$k;->u:LSb/d;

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
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LRb/s$k;->t:LRb/s$e;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LRb/s$e;

    .line 12
    .line 13
    invoke-direct {v0}, LRb/s$e;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LRb/s$k;->t:LRb/s$e;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LRb/s$k;->t:LRb/s$e;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LRb/s$e;->a(LSb/a;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, LRb/s$k;->u:LSb/d;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, LSb/d;->a(LSb/a;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-virtual {p1}, LSb/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p0, LRb/s$k;->p:I

    .line 39
    .line 40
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
    iget-object v0, p0, LRb/s$k;->q:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LRb/s$k;->r:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LRb/s$k;->s:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LRb/s$k;->t:LRb/s$e;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LRb/s$k;->t:LRb/s$e;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LRb/s$e;->b(LSb/a;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, LRb/s$k;->u:LSb/d;

    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LRb/s$k;->u:LSb/d;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, p1}, LSb/d;->b(LSb/a;)V

    .line 39
    .line 40
    .line 41
    :cond_1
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
