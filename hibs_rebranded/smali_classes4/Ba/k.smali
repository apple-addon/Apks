.class public final LBa/k;
.super LKa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/k$b;,
        LBa/k$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LKa/b<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:LKa/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKa/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+TR;>;"
        }
    .end annotation
.end field

.field public final c:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKa/b;Lra/o;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "TT;>;",
            "Lra/o<",
            "-TT;+TR;>;",
            "Lra/c<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Throwable;",
            "LKa/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKa/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/k;->a:LKa/b;

    .line 5
    .line 6
    iput-object p2, p0, LBa/k;->b:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, LBa/k;->c:Lra/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .line 1
    iget-object v0, p0, LBa/k;->a:LKa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LKa/b;->F()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q([Lorg/reactivestreams/Subscriber;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LKa/b;->U([Lorg/reactivestreams/Subscriber;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    array-length v0, p1

    .line 9
    new-array v1, v0, [Lorg/reactivestreams/Subscriber;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_2

    .line 13
    .line 14
    aget-object v3, p1, v2

    .line 15
    .line 16
    instance-of v4, v3, Lua/a;

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    new-instance v4, LBa/k$b;

    .line 21
    .line 22
    check-cast v3, Lua/a;

    .line 23
    .line 24
    iget-object v5, p0, LBa/k;->b:Lra/o;

    .line 25
    .line 26
    iget-object v6, p0, LBa/k;->c:Lra/c;

    .line 27
    .line 28
    invoke-direct {v4, v3, v5, v6}, LBa/k$b;-><init>(Lua/a;Lra/o;Lra/c;)V

    .line 29
    .line 30
    .line 31
    aput-object v4, v1, v2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    new-instance v4, LBa/k$c;

    .line 35
    .line 36
    iget-object v5, p0, LBa/k;->b:Lra/o;

    .line 37
    .line 38
    iget-object v6, p0, LBa/k;->c:Lra/c;

    .line 39
    .line 40
    invoke-direct {v4, v3, v5, v6}, LBa/k$c;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Lra/c;)V

    .line 41
    .line 42
    .line 43
    aput-object v4, v1, v2

    .line 44
    .line 45
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p1, p0, LBa/k;->a:LKa/b;

    .line 49
    .line 50
    invoke-virtual {p1, v1}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method
