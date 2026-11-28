.class public LRb/r$p;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "p"
.end annotation


# instance fields
.field public j:I

.field public k:I

.field public l:I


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
    invoke-virtual {p1}, LSb/a;->f()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, LRb/r$p;->j:I

    .line 10
    .line 11
    invoke-virtual {p1}, LSb/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, LRb/r$p;->k:I

    .line 16
    .line 17
    invoke-virtual {p1}, LSb/a;->e()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, LRb/r$p;->l:I

    .line 22
    .line 23
    return-void
.end method

.method public b(LSb/a;)V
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
    iget v0, p0, LRb/r$p;->j:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, LRb/r$p;->k:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 13
    .line 14
    .line 15
    iget v0, p0, LRb/r$p;->l:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
