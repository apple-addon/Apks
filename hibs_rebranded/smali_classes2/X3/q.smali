.class public final LX3/q;
.super LG3/o;
.source "SourceFile"

# interfaces
.implements LW3/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/o<",
        "Ljava/lang/Object;",
        ">;",
        "LW3/j;"
    }
.end annotation


# instance fields
.field public final a:LS3/h;

.field public final b:LG3/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS3/h;LG3/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/h;",
            "LG3/o<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LG3/o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/q;->a:LS3/h;

    .line 5
    .line 6
    iput-object p2, p0, LX3/q;->b:LG3/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d(LG3/E;LG3/d;)LG3/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/E;",
            "LG3/d;",
            ")",
            "LG3/o<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/q;->b:LG3/o;

    .line 2
    .line 3
    instance-of v1, v0, LW3/j;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0, p2}, LG3/E;->u0(LG3/o;LG3/d;)LG3/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    iget-object p1, p0, LX3/q;->b:LG3/o;

    .line 12
    .line 13
    if-ne v0, p1, :cond_1

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    new-instance p1, LX3/q;

    .line 17
    .line 18
    iget-object p2, p0, LX3/q;->a:LS3/h;

    .line 19
    .line 20
    invoke-direct {p1, p2, v0}, LX3/q;-><init>(LS3/h;LG3/o;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public e()LS3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LX3/q;->a:LS3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/q;->b:LG3/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public handledType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/q;->b:LG3/o;

    .line 2
    .line 3
    iget-object v1, p0, LX3/q;->a:LS3/h;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3, v1}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/q;->b:LG3/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, LG3/o;->serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
