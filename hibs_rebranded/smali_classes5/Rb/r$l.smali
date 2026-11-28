.class public LRb/r$l;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "l"
.end annotation


# instance fields
.field public j:LQb/l$b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, LSb/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LRb/r$l;->j:LQb/l$b;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LQb/l$b;

    .line 16
    .line 17
    invoke-direct {v0}, LQb/l$b;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LRb/r$l;->j:LQb/l$b;

    .line 21
    .line 22
    :cond_0
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 23
    .line 24
    iget-object v0, p0, LRb/r$l;->j:LQb/l$b;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, LQb/l$b;->a(LSb/a;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public b(LSb/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, LSb/a;->b(I)I

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, LRb/r$l;->j:LQb/l$b;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LRb/r$l;->j:LQb/l$b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LQb/l$b;->b(LSb/a;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
