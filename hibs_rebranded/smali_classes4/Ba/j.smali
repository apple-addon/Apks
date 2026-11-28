.class public final LBa/j;
.super LKa/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/j$a;,
        LBa/j$b;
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


# direct methods
.method public constructor <init>(LKa/b;Lra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKa/b<",
            "TT;>;",
            "Lra/o<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LKa/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/j;->a:LKa/b;

    .line 5
    .line 6
    iput-object p2, p0, LBa/j;->b:Lra/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .line 1
    iget-object v0, p0, LBa/j;->a:LKa/b;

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
    .locals 6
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
    new-instance v4, LBa/j$a;

    .line 21
    .line 22
    check-cast v3, Lua/a;

    .line 23
    .line 24
    iget-object v5, p0, LBa/j;->b:Lra/o;

    .line 25
    .line 26
    invoke-direct {v4, v3, v5}, LBa/j$a;-><init>(Lua/a;Lra/o;)V

    .line 27
    .line 28
    .line 29
    aput-object v4, v1, v2

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance v4, LBa/j$b;

    .line 33
    .line 34
    iget-object v5, p0, LBa/j;->b:Lra/o;

    .line 35
    .line 36
    invoke-direct {v4, v3, v5}, LBa/j$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;)V

    .line 37
    .line 38
    .line 39
    aput-object v4, v1, v2

    .line 40
    .line 41
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    iget-object p1, p0, LBa/j;->a:LKa/b;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, LKa/b;->Q([Lorg/reactivestreams/Subscriber;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
