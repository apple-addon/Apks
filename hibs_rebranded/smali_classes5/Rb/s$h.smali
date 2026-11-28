.class public LRb/s$h;
.super LSb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation


# instance fields
.field public j:I

.field public k:Ljava/lang/String;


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
    iput v0, p0, LRb/s$h;->j:I

    .line 10
    .line 11
    invoke-virtual {p1}, LSb/a;->e()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 18
    .line 19
    invoke-virtual {p1}, LSb/a;->h()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LRb/s$h;->k:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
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
    iget v0, p0, LRb/s$h;->j:I

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LSb/a;->k(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRb/s$h;->k:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p1, v0, v1}, LSb/a;->l(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LRb/s$h;->k:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, LSb/a;->g:LSb/a;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, LSb/a;->o(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
