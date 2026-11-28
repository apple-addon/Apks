.class public LRb/u$a;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public p:I

.field public q:Ljava/lang/String;

.field public r:LRb/u$l;


# direct methods
.method public constructor <init>(Ljava/lang/String;LRb/u$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/u$a;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LRb/u$a;->r:LRb/u$l;

    .line 7
    .line 8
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
    iget-object v0, p0, LRb/u$a;->r:LRb/u$l;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LRb/u$l;

    .line 12
    .line 13
    invoke-direct {v0}, LRb/u$l;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LRb/u$a;->r:LRb/u$l;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, LRb/u$a;->r:LRb/u$l;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LRb/u$l;->a(LSb/a;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, LSb/a;->e()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, LRb/u$a;->p:I

    .line 28
    .line 29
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
    iget-object v0, p0, LRb/u$a;->q:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRb/u$a;->q:Ljava/lang/String;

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
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0x1c

    .line 2
    .line 3
    return v0
.end method
