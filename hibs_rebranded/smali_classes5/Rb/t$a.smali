.class public LRb/t$a;
.super LQb/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LRb/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public p:I

.field public q:LQb/l$a;


# direct methods
.method public constructor <init>(LQb/l$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQb/g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/t$a;->q:LQb/l$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(LSb/a;)V
    .locals 0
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
    move-result p1

    .line 5
    iput p1, p0, LRb/t$a;->p:I

    .line 6
    .line 7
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
    iget-object v0, p0, LRb/t$a;->q:LQb/l$a;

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
    const/4 v0, 0x1

    .line 2
    return v0
.end method
