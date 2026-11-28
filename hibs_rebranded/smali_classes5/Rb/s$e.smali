.class public LRb/s$e;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public j:I

.field public k:LSb/e;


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
    iput v0, p0, LRb/s$e;->j:I

    .line 10
    .line 11
    invoke-virtual {p1}, LSb/a;->e()I

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LSb/a;->e()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LRb/s$e;->k:LSb/e;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    new-instance v0, LRb/s$a;

    .line 25
    .line 26
    invoke-direct {v0}, LRb/s$a;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LRb/s$e;->k:LSb/e;

    .line 30
    .line 31
    :cond_0
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 32
    .line 33
    iget-object v0, p0, LRb/s$e;->k:LSb/e;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LSb/e;->a(LSb/a;)V

    .line 36
    .line 37
    .line 38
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
    iget v0, p0, LRb/s$e;->j:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, LRb/s$e;->j:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LRb/s$e;->k:LSb/e;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LRb/s$e;->k:LSb/e;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, LSb/e;->b(LSb/a;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
