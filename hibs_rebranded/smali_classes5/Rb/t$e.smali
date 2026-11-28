.class public LRb/t$e;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;

.field public r:LRb/r$k;


# direct methods
.method public constructor <init>(LQb/l$a;LRb/r$k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/t$e;->q:LQb/l$a;

    .line 5
    .line 6
    iput-object p2, p0, LRb/t$e;->r:LRb/r$k;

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
    iget-object v0, p0, LRb/t$e;->r:LRb/r$k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LRb/r$k;->a(LSb/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LSb/a;->e()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, LRb/t$e;->p:I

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
    iget-object v0, p0, LRb/t$e;->q:LQb/l$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQb/l$a;->b(LSb/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    return v0
.end method
